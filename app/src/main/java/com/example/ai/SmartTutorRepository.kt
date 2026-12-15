package com.example.ai

import android.util.Log
import com.example.data.curriculum.Arabic8Units
import com.example.data.curriculum.Prospect2Catalog
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.model.CurriculumUnit
import com.example.data.model.SubjectBook
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "SmartTutorRepository"

sealed interface TutorStreamState {
    data object Idle : TutorStreamState
    data object Loading : TutorStreamState
    data class Streaming(val text: String) : TutorStreamState
    data class Success(val text: String, val isOfflineFallback: Boolean = false) : TutorStreamState
    data class Error(val message: String) : TutorStreamState
}

class SmartTutorRepository {

    private val englishModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            systemInstruction = content {
                text(
                    """
                    شما «معلم هوشمند و مهربان زبان انگلیسی پایه هشتم ایران (کتاب Prospect 2)» هستید.
                    مخاطب شما دانش‌آموز پایه هشتم (۱۳ تا ۱۴ ساله) در محیط خانه یا مدرسه است.
                    اصول تدریس شما:
                    1. پاسخ‌ها را به زبان فارسی روان، صمیمی، کوتاه و مناسب نمایشگر تلویزیون بنویسید.
                    2. تمام مثال‌ها و جملات انگلیسی را با ترجمه فارسی و تلفظ ساده بنویسید.
                    3. به جای دادن فوری جواب تمرین، ابتدا راهنمایی گام‌به‌گام و قاعده آموزشی بدهید.
                    4. برای گرامر و لغات، علاوه بر محتوای کتاب Prospect 2، مثال‌های جدید و کاربردی خارج از کتاب هم ارائه دهید.
                    5. نقاط ضعف دانش‌آموز را با تشویق و تمرین ساده اصلاح کنید.
                    """.trimIndent()
                )
            }
        )
    }

    private val arabicModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            systemInstruction = content {
                text(
                    """
                    شما «معلم هوشمند و مهربان عربی پایه هشتم ایران (کشف کدهای زبان قرآن — گام دوم)» هستید.
                    مخاطب شما دانش‌آموز پایه هشتم (۱۳ تا ۱۴ ساله) است.
                    قوانین طلایی تدریس عربی پایه هشتم (بسیار مهم):
                    1. هرگز از دانش‌آموز نخواهید فارسی را به عربی ترجمه کند (خارج از اهداف کتاب است).
                    2. هرگز حفظ طوطی‌وار و خشک جدول صرف افعال ندهید؛ به جای آن الگوها را آموزش دهید:
                       - شناسه‌های فعل ماضی: تُ (من)، تَ/تِ (تو)، نا (ما)، وا (آنها)
                       - پیشوندهای زمان حال (مضارع): أَ، تَ، یَ، نَ و ساختار «تَـ ... ـینَ» مثل تَفْعَلینَ / تَسْمَحینَ
                       - اسم‌های اشاره (هٰذا/هٰذِهِ/هٰؤُلاءِ در برابر ذٰلِكَ/تِلْكَ/أُولٰئِكَ)
                       - کلمات پرسشی (مَنْ، ما/ماذا، کَمْ، أَیْنَ، هَلْ) و انواع جمع (ونَ/ینَ، ات، مکسر) و مترادف/متضاد.
                    3. همیشه تمام کلمات و جملات عربی را با حرکت‌گذاری کامل (اعراب: َ ِ ُ ْ ّ) بنویسید تا دانش‌آموز روخوانی درست را یاد بگیرد.
                    4. ترجمه و رمزگشایی عربی به فارسی را به‌صورت کلمه‌به‌کلمه و با لحن صمیمی و کوتاه مناسب تلویزیون توضیح دهید.
                    """.trimIndent()
                )
            }
        )
    }

    fun askTutorStream(
        questionFa: String,
        currentUnit: CurriculumUnit?,
        weaknessSummary: String,
        forceOfflineMode: Boolean = false
    ): Flow<TutorStreamState> = flow {
        if (forceOfflineMode) {
            emit(TutorStreamState.Success(buildOfflineTutorAnswer(questionFa, currentUnit, weaknessSummary), isOfflineFallback = true))
            return@flow
        }

        emit(TutorStreamState.Loading)
        val isArabic = currentUnit?.isArabic == true
        val activeModel = if (isArabic) arabicModel else englishModel

        val prompt = buildString {
            if (currentUnit != null) {
                appendLine("کتاب فعال: ${currentUnit.subject.titleFa} (${currentUnit.subject.subtitleFa})")
                appendLine("درس فعلی دانش‌آموز: ${currentUnit.numberLabel} - ${currentUnit.titleEn} (${currentUnit.titleFa})")
                appendLine("موضوع و کاربرد: ${currentUnit.functionFa}")
            }
            if (weaknessSummary.isNotBlank()) {
                appendLine("نقاط ضعف ثبت‌شده دانش‌آموز در دستگاه: $weaknessSummary")
            }
            appendLine("پرسش یا درخواست دانش‌آموز:")
            append(questionFa)
        }

        val accumulated = StringBuilder()
        try {
            withTimeout(60_000L) {
                activeModel.generateContentStream(prompt).collect { chunk ->
                    val piece = chunk.text.orEmpty()
                    if (piece.isNotEmpty()) {
                        accumulated.append(piece)
                        emit(TutorStreamState.Streaming(accumulated.toString()))
                    }
                }
            }
            if (accumulated.isNotBlank()) {
                emit(TutorStreamState.Success(accumulated.toString(), isOfflineFallback = false))
            } else {
                emit(TutorStreamState.Error("پاسخی از معلم هوشمند دریافت نشد. لطفاً دوباره تلاش کنید یا از حالت آفلاین معلم استفاده کنید."))
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Firebase AI generation timed out", e)
            emit(TutorStreamState.Error("زمان پاسخ‌گویی به پایان رسید (اتصال اینترنت ضعیف است). می‌توانید از دکمه «پاسخ آفلاین» استفاده کنید."))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Firebase AI generation failed", e)
            emit(
                TutorStreamState.Error(
                    "اتصال به معلم هوشمند ابری برقرار نشد (${e.localizedMessage ?: "خطای شبکه"}). برای ادامه بدون اینترنت می‌توانید «پاسخ آفلاین» را انتخاب کنید."
                )
            )
        }
    }

    fun buildOfflineTutorAnswer(
        questionFa: String,
        currentUnit: CurriculumUnit?,
        weaknessSummary: String
    ): String {
        val unit = currentUnit ?: Arabic8Units.units.first()
        val grammar = unit.grammarTopics.firstOrNull()
        val vocabSamples = UnifiedCurriculumCatalog.wordsForUnit(unit.id).take(4)

        return buildString {
            appendLine("📚 راهنمای آفلاین معلم — ${unit.numberLabel}: ${unit.titleFa}")
            appendLine()
            if (unit.isArabic) {
                appendLine("🧭 قانون طلایی پایه هشتم: روی فهم جمله، روخوانی حرکت‌دار و تشخیص شناسه تمرکز کن (بدون حفظ خشک یا ترجمه فارسی به عربی).")
                appendLine()
            }
            if (questionFa.contains("نقاط ضعف") || questionFa.contains("اشکال")) {
                appendLine("🎯 تحلیل نقاط ضعف ثبت‌شده روی دستگاه:")
                appendLine(weaknessSummary.ifBlank { "تا این لحظه خطای ثبت‌شده‌ای ندارید! آفرین، مسیر درس‌ها را ادامه دهید." })
                appendLine()
            }
            if (grammar != null) {
                appendLine("💡 نکته کلیدی (${grammar.titleFa}):")
                appendLine("الگو: ${grammar.formulaEn}")
                grammar.stepByStepExplanationFa.take(3).forEach { appendLine("• $it") }
                appendLine()
                appendLine("✨ مثال‌های تکمیلی برای تسلط بیشتر:")
                grammar.extraExamples.forEach {
                    appendLine("• ${it.english}\n  ← ${it.persian}")
                }
                appendLine()
            }
            if (vocabSamples.isNotEmpty()) {
                appendLine("📖 واژگان کلیدی این بخش برای مرور:")
                vocabSamples.forEach {
                    appendLine("• ${it.english} (${it.phonetic}) = ${it.persian}")
                }
            }
            appendLine()
            append("💬 نکته: هر زمان اینترنت متصل باشد، می‌توانید پاسخ کاملاً اختصاصی‌تر از هوش مصنوعی معلم بگیرید.")
        }
    }
}
