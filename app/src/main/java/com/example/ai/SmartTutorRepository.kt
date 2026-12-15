package com.example.ai

import com.example.data.curriculum.Arabic8Units
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.model.CurriculumUnit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

sealed interface TutorStreamState {
    data object Idle : TutorStreamState
    data object Loading : TutorStreamState
    data class Streaming(val text: String) : TutorStreamState
    data class Success(val text: String, val isOfflineFallback: Boolean = true) : TutorStreamState
    data class Error(val message: String) : TutorStreamState
}

/**
 * 100% Offline Rule-Based & Curriculum-Aware Smart Tutor Engine.
 * Works completely without internet access for both Arabic 8th Grade and Prospect 2 English 8th Grade.
 */
class SmartTutorRepository {

    fun askTutorStream(
        questionFa: String,
        currentUnit: CurriculumUnit?,
        weaknessSummary: String,
        @Suppress("UNUSED_PARAMETER") forceOfflineMode: Boolean = true
    ): Flow<TutorStreamState> = flow {
        val answer = buildOfflineTutorAnswer(
            questionFa = questionFa,
            currentUnit = currentUnit,
            weaknessSummary = weaknessSummary
        )
        emit(TutorStreamState.Success(answer, isOfflineFallback = true))
    }

    fun buildOfflineTutorAnswer(
        questionFa: String,
        currentUnit: CurriculumUnit?,
        weaknessSummary: String
    ): String {
        val unit = currentUnit ?: Arabic8Units.units.first()
        val q = questionFa.trim()
        val qLower = q.lowercase()
        val unitWords = UnifiedCurriculumCatalog.wordsForUnit(unit.id)

        if (q.contains("نقاط ضعف") || q.contains("اشکال") || q.contains("جبرانی")) {
            return buildWeaknessPlan(unit, weaknessSummary, unitWords.take(4))
        }

        if (unit.isArabic) {
            return buildArabicOfflineAnswer(q, unit, unitWords)
        }
        return buildEnglishOfflineAnswer(q, qLower, unit, unitWords)
    }

    private fun buildWeaknessPlan(
        unit: CurriculumUnit,
        weaknessSummary: String,
        samples: List<com.example.data.model.VocabWord>
    ): String = buildString {
        appendLine("🎯 تحلیل نقاط ضعف و برنامه مرور آفلاین — ${unit.numberLabel}: ${unit.titleFa}")
        appendLine()
        appendLine(
            weaknessSummary.ifBlank {
                "تا این لحظه خطای ثبت‌شده‌ای روی این کتاب ندارید! ادامه دهید و بخش واژگان و آزمون درس را مرور کنید."
            }
        )
        appendLine()
        val grammar = unit.grammarTopics.firstOrNull()
        if (grammar != null) {
            appendLine("💡 قاعده مهم این درس برای مرور سریع (${grammar.titleFa}):")
            appendLine("• الگو: ${grammar.formulaEn}")
            grammar.stepByStepExplanationFa.take(2).forEach { appendLine("• $it") }
            appendLine()
        }
        if (samples.isNotEmpty()) {
            appendLine("📖 واژگان پیشنهادی برای تثبیت:")
            samples.forEach { w ->
                appendLine("• ${w.english} ← ${w.persian}")
            }
        }
    }

    private fun buildArabicOfflineAnswer(
        q: String,
        unit: CurriculumUnit,
        unitWords: List<com.example.data.model.VocabWord>
    ): String = buildString {
        appendLine("📚 پاسخ معلم آفلاین عربی — ${unit.numberLabel}: ${unit.titleFa}")
        appendLine()

        when {
            q.contains("هٰذا") || q.contains("هذا") || q.contains("ذٰلِكَ") || q.contains("ذلك") || q.contains("اشاره") || q.contains("رادار") -> {
                appendLine("🧭 رادار اسم‌های اشاره (به‌جای حفظ کردن، به فاصله و جنسیت دقت کن):")
                appendLine("• نزدیک مذکر: هٰذا (این — برای یک مذکر، مثل هٰذا کِتابٌ)")
                appendLine("• نزدیک مؤنث: هٰذِهِ (این — برای یک مؤنث یا جمع غیرانسان، مثل هٰذِهِ شَجَرَةٌ)")
                appendLine("• نزدیک جمع انسان: هٰؤُلاءِ (این‌ها — مثل هٰؤُلاءِ طُلّابٌ)")
                appendLine("• دور مذکر: ذٰلِكَ (آن — مثل ذٰلِكَ جَبَلٌ)")
                appendLine("• دور مؤنث: تِلْكَ (آن — مثل تِلْكَ مَدْرَسَةٌ)")
                appendLine("• دور جمع انسان: أُولٰئِكَ (آن‌ها — مثل أُولٰئِكَ مُعَلِّمونَ)")
            }

            q.contains("ماضی") || q.contains("مضارع") || q.contains("فعل") || q.contains("شناسه") || q.contains("زمان") -> {
                appendLine("⏱ رمزگشایی زمان فعل (ماضی و مضارع بدون حفظ جدول):")
                appendLine("۱) فعل ماضی (گذشته) از روی پسوند آخر شناخته می‌شود:")
                appendLine("   • فَـعَـلَ (او انجام داد) | فَـعَـلْـتُ (من) | فَـعَـلْـتَ / فَـعَـلْـتِ (تو) | فَـعَـلْـنا (ما) | فَـعَـلـوا (آنها)")
                appendLine("۲) فعل مضارع (حال / آینده نزدیک) با پیشوند «أَ، تَ، یَ، نَ» شروع می‌شود:")
                appendLine("   • أَکْتُبُ (می‌نویسم) | تَکْتُبُ (می‌نویسی) | یَکْتُبُ (می‌نویسد) | نَکْتُبُ (می‌نویسیم)")
                appendLine("   • برای مخاطب مؤنث: تَـ ... ـینَ مثل «تَسْمَحینَ» (اجازه می‌دهی؟)")
            }

            q.contains("جمع") || q.contains("مکسر") || q.contains("مثنی") || q.contains("مفرد") -> {
                appendLine("🔢 تشخیص جمع‌ها و مثنی در عربی:")
                appendLine("• مثنی (دوتا): با «ـانِ» یا «ـَیْنِ» پایان می‌یابد ← طالِبانِ (دو دانش‌آموز)")
                appendLine("• جمع مذکر سالم: با «ـونَ» یا «ـینَ» ← مُعَلِّمونَ (معلم‌ها)")
                appendLine("• جمع مؤنث سالم: با «ـات» ← طالِبات (دانش‌آموزان دختر)")
                appendLine("• جمع مکسر (شکسته): شکل کلمه تغییر می‌کند ← شَجَرَة ← أَشْجار | کِتاب ← کُتُب")
            }

            q.contains("أَكْتُبُ") || q.contains("رمزگشایی") || q.contains("کلمه‌به‌کلمه") || q.contains("معنی") -> {
                appendLine("🔍 رمزگشایی کلمه‌به‌کلمه:")
                appendLine("• أَنا = من")
                appendLine("• أَکْتُبُ = می‌نویسم (فعل مضارع اول شخص با پیشوند أَ)")
                appendLine("• بِـ + الْـقَلَمِ = با خودکار / با قلم (بِـ یعنی «با / به وسیله‌ی»)")
                appendLine("• الْأَسْوَدِ = سیاه / مشکی")
                appendLine("← ترجمه کامل و روان: «من با قلمِ سیاه می‌نویسم.»")
            }

            q.contains("روخوانی") || q.contains("۳ جمله") || q.contains("جمله ساده") || q.contains("اعراب") -> {
                appendLine("📖 ۳ جمله حرکت‌دار برای تمرین روخوانی و درک معنی:")
                appendLine("۱) الْـعِـلْـمُ خَـیْـرٌ مِـنَ الْـمـالِ. ← دانش از ثروت بهتر است.")
                appendLine("۲) هٰـذِهِ الـشَّـجَـرَةُ مُـثْـمِـرَةٌ فِـي الْـبُـسْـتـانِ. ← این درختِ پربار در باغ است.")
                appendLine("۳) أَنـا وَ أُخْـتـي نَـقْـرَأُ الْـکِـتـابَ بِـدِقَّـةٍ. ← من و خواهرم کتاب را با دقت می‌خوانیم.")
            }

            else -> {
                val grammar = unit.grammarTopics.firstOrNull()
                if (grammar != null) {
                    appendLine("💡 آموزش گام‌به‌گام (${grammar.titleFa}):")
                    appendLine("الگو: ${grammar.formulaEn}")
                    grammar.stepByStepExplanationFa.forEach { appendLine("• $it") }
                    appendLine()
                    appendLine("✨ مثال‌های بیشتر با حرکت و ترجمه:")
                    (grammar.bookExamples + grammar.extraExamples).take(4).forEach {
                        appendLine("• ${it.english}\n  ← ${it.persian}")
                    }
                }
            }
        }

        val matchingVocab = unitWords.filter { w ->
            q.contains(w.persian) || q.contains(w.english)
        }
        val toShow = if (matchingVocab.isNotEmpty()) matchingVocab else unitWords.take(4)
        if (toShow.isNotEmpty()) {
            appendLine()
            appendLine("📝 واژگان مرتبط با ${unit.numberLabel}:")
            toShow.forEach { w ->
                appendLine("• ${w.english} (${w.phonetic}) = ${w.persian}")
            }
        }
    }

    private fun buildEnglishOfflineAnswer(
        q: String,
        qLower: String,
        unit: CurriculumUnit,
        unitWords: List<com.example.data.model.VocabWord>
    ): String = buildString {
        appendLine("📘 پاسخ معلم آفلاین Prospect 2 — ${unit.numberLabel}: ${unit.titleFa}")
        appendLine()

        when {
            qLower.contains("iran") || q.contains("ملیت") || q.contains("کشور") -> {
                appendLine("🌍 تفاوت کشور (from + کشور) و ملیت:")
                appendLine("• بعد از کلمه «from» همیشه نام کشور می‌آید:")
                appendLine("  I am from Iran. (من اهل ایران هستم.)")
                appendLine("• بدون «from» از صفت ملیت استفاده می‌کنیم:")
                appendLine("  I am Iranian. (من ایرانی هستم.)")
                appendLine("• مثال بیشتر: He is from Japan. / He is Japanese.")
            }

            qLower.contains("oo") || q.contains("تلفظ") || q.contains("آوا") -> {
                appendLine("🔊 قاعده تلفظ حروف ترکیبی «oo» در درس‌های پراسپکت ۲:")
                appendLine("• صدای /uː/ (کشیده): afternoon, spoon, school, food, zoo")
                appendLine("• صدای /ʊ/ (کوتاه): football, book, look, good, cook")
                appendLine("نکته: برای تثبیت، در بخش «تلفظ و خواندن» دکمه پخش آهسته (0.75x) را امتحان کنید.")
            }

            qLower.contains("can") || qLower.contains("good at") || q.contains("توانایی") -> {
                appendLine("⭐ تفاوت ساختار can و good at برای بیان توانایی:")
                appendLine("• بعد از can فعل ساده می‌آید: She can cook well. (او می‌تواند خوب آشپزی کند.)")
                appendLine("• بعد از good at اسم یا فعل + ing می‌آید: She is good at cooking. (او در آشپزی مهارت دارد.)")
                appendLine("• حالت سؤالی: Can you swim? / Are you good at swimming?")
            }

            qLower.contains("should") || q.contains("پزشکی") || q.contains("بیماری") || q.contains("توصیه") -> {
                appendLine("🩺 ساختار توصیه و سلامتی (درس ۵):")
                appendLine("• برای پرسیدن حال بیمار: What's the matter? / What's wrong?")
                appendLine("• برای توصیه: You should rest. (باید استراحت کنی.) / Why don't you see a doctor?")
                appendLine("• مثال: I have a sore throat. ← You should drink warm water.")
            }

            else -> {
                val grammar = unit.grammarTopics.firstOrNull()
                if (grammar != null) {
                    appendLine("💡 آموزش ساده گرامر (${grammar.titleFa}):")
                    appendLine("فرمول: ${grammar.formulaEn}")
                    grammar.stepByStepExplanationFa.forEach { appendLine("• $it") }
                    appendLine()
                    appendLine("✨ مثال‌های کتاب و خارج از کتاب:")
                    (grammar.bookExamples + grammar.extraExamples).take(4).forEach {
                        appendLine("• ${it.english}\n  ← ${it.persian}")
                    }
                    val firstCheck = grammar.miniChecks.firstOrNull()
                    if (firstCheck != null) {
                        appendLine()
                        appendLine("💡 نکته امتحانی: ${firstCheck.explanationRightFa}")
                    }
                } else if (unit.conversations.isNotEmpty()) {
                    appendLine("💬 عبارات کلیدی این بخش:")
                    unit.conversations.first().lines.take(4).forEach { line ->
                        appendLine("• ${line.english}\n  ← ${line.persian}")
                    }
                } else if (unit.keyExpressions.isNotEmpty()) {
                    appendLine("💬 عبارات کلیدی این بخش:")
                    unit.keyExpressions.take(4).forEach { pair ->
                        appendLine("• ${pair.english}\n  ← ${pair.persian}")
                    }
                }
            }
        }

        if (unitWords.isNotEmpty()) {
            appendLine()
            appendLine("📖 واژگان منتخب ${unit.numberLabel}:")
            unitWords.take(4).forEach { w ->
                appendLine("• ${w.english} (${w.phonetic}) = ${w.persian}")
            }
        }
    }
}
