package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.Arabic8VocabData
import com.example.data.curriculum.NounCategory
import com.example.data.model.ArabicInteractiveModule
import com.example.ui.theme.*

/**
 * Interactive visual learning labs mirroring all infographic metaphors in the 8th-grade Arabic booklet.
 */
@Composable
fun ArabicVisualLabCard(
    module: ArabicInteractiveModule,
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    when (module) {
        ArabicInteractiveModule.NONE -> Unit
        ArabicInteractiveModule.INTRO_RULES_WISDOM -> IntroRulesAndWisdomLab(onSpeakArabic, modifier)
        ArabicInteractiveModule.QUESTION_RADAR -> QuestionAndRadarLab(onSpeakArabic, modifier)
        ArabicInteractiveModule.NOUN_SORTER_SCALE -> NounSorterAndBalanceLab(onSpeakArabic, modifier)
        ArabicInteractiveModule.PAST_TIME_MACHINE -> PastTimeMachineLab(onSpeakArabic, modifier)
        ArabicInteractiveModule.PRESENT_ANATOMY_MATRIX -> PresentAnatomyMatrixLab(onSpeakArabic, modifier)
        ArabicInteractiveModule.JOBS_DECODER_WISDOM -> JobsDecoderAndWisdomLab(onSpeakArabic, modifier)
    }
}

@Composable
private fun IntroRulesAndWisdomLab(
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeaderBadge(
                title = "پنج دلیل اهمیت عربی و قوانین بازی پایه هشتم",
                subtitle = "مرور تصویری صفحات ۲، ۳ و ۱۵ — با کلیک روی کارت‌های عربی، تلفظ آنها پخش می‌شود",
                accentColor = ArabicIntroAccent
            )

            val reasons = listOf(
                "۱. زبان قرآن و اسلام" to "«اللُّغَةُ الْعَرَبِيَّةُ لُغَةُ الْإِسْلامِ» — کلید فهم معارف دینی",
                "۲. پیوند عمیق با فارسی" to "هزاران واژه مشترک برای تقویت گنجینه واژگان فارسی",
                "۳. تاریخ علم و دانش" to "زبان متون علمی دانشمندان بزرگ ایرانی و اسلامی",
                "۴. ارتباطات جهانی" to "ششمین زبان رسمی سازمان ملل متحد و دنیای امروز"
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                reasons.forEach { (title, desc) ->
                    Surface(shape = RoundedCornerShape(12.dp), color = ElevatedCardSurface, modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(title, style = MaterialTheme.typography.titleMedium, color = ArabicIntroAccent)
                            Text(desc, style = MaterialTheme.typography.bodyMedium, color = TextSecondaryMuted)
                        }
                    }
                }
            }

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isCompact = maxWidth < 520.dp
                if (isCompact) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = EmeraldMintContainer.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("✓ بایدهای پایه هشتم", style = MaterialTheme.typography.titleMedium, color = EmeraldMintTertiary)
                                Text("• فهمیدن عمیق متن و پیام جملات", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                                Text("• روخوانی درست و تلفظ حرکت‌دار", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                                Text("• تشخیص الگوها و معنای شناسه افعال", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = CoralErrorContainer.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("✗ نبایدهای پایه هشتم", style = MaterialTheme.typography.titleMedium, color = CoralError)
                                Text("• ترجمه فارسی به عربی (خارج از اهداف کتاب)", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                                Text("• حفظ کردن طوطی‌وار و خشک صرف افعال", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                            }
                        }
                    }
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = EmeraldMintContainer.copy(alpha = 0.6f),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("✓ بایدهای پایه هشتم", style = MaterialTheme.typography.titleMedium, color = EmeraldMintTertiary)
                                Text("• فهمیدن عمیق متن و پیام جملات", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                                Text("• روخوانی درست و تلفظ حرکت‌دار", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                                Text("• تشخیص الگوها و معنای شناسه افعال", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = CoralErrorContainer.copy(alpha = 0.6f),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("✗ نبایدهای پایه هشتم", style = MaterialTheme.typography.titleMedium, color = CoralError)
                                Text("• ترجمه فارسی به عربی (خارج از اهداف کتاب)", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                                Text("• حفظ کردن طوطی‌وار و خشک صرف افعال", style = MaterialTheme.typography.bodyMedium, color = TextPrimaryLight)
                            }
                        }
                    }
                }
            }

            WisdomCardsSection(onSpeakArabic)
        }
    }
}

@Composable
private fun QuestionAndRadarLab(
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var nearDistance by remember { mutableStateOf(true) }
    var singularNumber by remember { mutableStateOf(true) }

    val radarTitle = when {
        nearDistance && singularNumber -> "هٰذا (مذکر)  /  هٰذِهِ (مؤنث)"
        nearDistance && !singularNumber -> "هٰؤُلاءِ (جمع انسان نزدیک)"
        !nearDistance && singularNumber -> "ذٰلِكَ (مذکر)  /  تِلْكَ (مؤنث)"
        else -> "أُولٰئِكَ (جمع انسان دور)"
    }
    val radarMeaning = when {
        nearDistance && singularNumber -> "این (یک نفر یا یک چیزِ نزدیک)"
        nearDistance && !singularNumber -> "اینها (چند نفرِ نزدیک)"
        !nearDistance && singularNumber -> "آن (یک نفر یا یک چیزِ دور)"
        else -> "آنها (چند نفرِ دور)"
    }
    val radarSpeak = when {
        nearDistance && singularNumber -> "هٰذا طالِبٌ وَ هٰذِهِ طالِبَةٌ"
        nearDistance && !singularNumber -> "هٰؤُلاءِ طُلّابٌ"
        !nearDistance && singularNumber -> "ذٰلِكَ بُسْتانٌ وَ تِلْكَ شَجَرَةٌ"
        else -> "أُولٰئِكَ مُعَلِّمونَ"
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeaderBadge(
                title = "جعبه ابزار پرسش و رادار اشاره",
                subtitle = "محورهای رادار (نزدیک/دور × مفرد/جمع) را تغییر دهید تا مختصات اشاره روشن شود",
                accentColor = ArabicUnit1Accent
            )

            // Question toolbox chips
            val qWords = listOf(
                Triple("مَنْ", "چه کسی؟ (اشخاص)", "مَنْ هٰذا؟"),
                Triple("ما / ماذا", "چه چیزی؟ (اشیا)", "ماذا تَكْتُبُ؟"),
                Triple("كَمْ", "چند؟ (تعداد)", "كَمْ كِتاباً؟"),
                Triple("أَيْنَ", "کجا؟ (مکان)", "أَيْنَ الْمَدْرَسَةُ؟"),
                Triple("هَلْ / أَ", "آیا؟ (تایید یا رد)", "هَلْ أَنْتَ طالِبٌ؟")
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(qWords) { (ar, fa, ex) ->
                    TvFocusableCard(
                        onClick = { onSpeakArabic(ex, "qtool_$ar") },
                        accentColor = ArabicUnit1Accent
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            RtlArabicText(
                                text = ar,
                                style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = ArabicUnit1Accent)
                            )
                            Text(fa, style = MaterialTheme.typography.labelMedium, color = TextPrimaryLight)
                        }
                    }
                }
            }

            HorizontalDivider(color = SubtleOutline)

            // Interactive 2-Axis Radar
            Text("رادار تعاملی اشاره (انتخاب مختصات):", style = MaterialTheme.typography.titleMedium, color = TextPrimaryLight)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                TvSecondaryButton(
                    text = "فاصله: نزدیک",
                    accentColor = if (nearDistance) EmeraldMintTertiary else TextTertiarySubtle,
                    onClick = { nearDistance = true },
                    modifier = Modifier.weight(1f).testTag("radar_near")
                )
                TvSecondaryButton(
                    text = "فاصله: دور",
                    accentColor = if (!nearDistance) AmberGoldSecondary else TextTertiarySubtle,
                    onClick = { nearDistance = false },
                    modifier = Modifier.weight(1f).testTag("radar_far")
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                TvSecondaryButton(
                    text = "تعداد: مفرد (۱)",
                    accentColor = if (singularNumber) SkyTealPrimary else TextTertiarySubtle,
                    onClick = { singularNumber = true },
                    modifier = Modifier.weight(1f).testTag("radar_singular")
                )
                TvSecondaryButton(
                    text = "تعداد: جمع (۳+)",
                    accentColor = if (!singularNumber) ArabicUnit4Accent else TextTertiarySubtle,
                    onClick = { singularNumber = false },
                    modifier = Modifier.weight(1f).testTag("radar_plural")
                )
            }

            TvFocusableCard(
                onClick = { onSpeakArabic(radarSpeak, "radar_output") },
                accentColor = ArabicUnit1Accent,
                containerColor = HighlightCardSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        RtlArabicText(
                            text = radarTitle,
                            style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 36.sp, color = ArabicUnit1Accent)
                        )
                        Text(radarMeaning, style = MaterialTheme.typography.bodyLarge, color = TextPrimaryLight)
                        RtlArabicText(
                            text = "مثال: $radarSpeak",
                            style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontSize = 18.sp, color = TextSecondaryMuted)
                        )
                    }
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "پخش اشاره", tint = ArabicUnit1Accent)
                }
            }
        }
    }
}

@Composable
private fun NounSorterAndBalanceLab(
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val itemsList = Arabic8VocabData.nounSortItems
    var itemIndex by remember { mutableIntStateOf(0) }
    var pickedCategory by remember { mutableStateOf<NounCategory?>(null) }
    val activeItem = itemsList[itemIndex % itemsList.size]

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeaderBadge(
                title = "دستگاه مرتب‌سازی اسم‌ها و ترازوی واژگان",
                subtitle = "اسم ورودی را در سبد درست بگذارید و تعادل مترادف/متضادها را ببینید (صفحات ۶ و ۷)",
                accentColor = ArabicUnit2Accent
            )

            Surface(shape = RoundedCornerShape(16.dp), color = ElevatedCardSurface, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    @OptIn(ExperimentalLayoutApi::class)
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("کلمه ورودی (${(itemIndex % itemsList.size) + 1} از ${itemsList.size}):", style = MaterialTheme.typography.labelLarge, color = AmberGoldSecondary)
                        TvSecondaryButton(
                            text = "شنیدن تلفظ",
                            icon = Icons.AutoMirrored.Filled.VolumeUp,
                            onClick = { onSpeakArabic(activeItem.arabic, "sort_${activeItem.id}") }
                        )
                    }
                    RtlArabicText(
                        text = "${activeItem.arabic}  (${activeItem.persian})",
                        style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 24.sp, color = ArabicUnit2Accent)
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(NounCategory.entries) { cat ->
                            val isPicked = pickedCategory == cat
                            val isRight = cat == activeItem.category
                            val bg = when {
                                pickedCategory == null -> DeepSlateSurface
                                isPicked && isRight -> EmeraldMintContainer
                                isPicked && !isRight -> CoralErrorContainer
                                isRight -> EmeraldMintContainer.copy(alpha = 0.45f)
                                else -> DeepSlateSurface
                            }
                            TvFocusableCard(
                                onClick = { pickedCategory = cat },
                                accentColor = ArabicUnit2Accent,
                                containerColor = bg,
                                cornerRadius = 12.dp
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(cat.titleFa, style = MaterialTheme.typography.labelLarge, color = TextPrimaryLight)
                                    Text(cat.patternFa, style = MaterialTheme.typography.labelMedium, color = TextTertiarySubtle)
                                }
                            }
                        }
                    }

                    if (pickedCategory != null) {
                        val right = pickedCategory == activeItem.category
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (right) EmeraldMintContainer else CoralErrorContainer
                        ) {
                            @OptIn(ExperimentalLayoutApi::class)
                            FlowRow(
                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = (if (right) "✅ دقیقاً! " else "❌ راهنما: ") + activeItem.hintFa,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextPrimaryLight
                                )
                                TvActionButton(
                                    text = "کلمه بعدی",
                                    onClick = {
                                        itemIndex++
                                        pickedCategory = null
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // Balance Scale (Synonyms & Antonyms)
            Text("ترازوی واژگان (مترادف = در برابر متضاد ≠):", style = MaterialTheme.typography.titleMedium, color = TextPrimaryLight)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Arabic8VocabData.balanceScalePairs.forEach { pair ->
                    val accent = if (pair.isSynonym) EmeraldMintTertiary else CoralError
                    TvFocusableCard(
                        onClick = { onSpeakArabic("${pair.leftArabic} ... ${pair.rightArabic}", "scale_${pair.id}") },
                        accentColor = accent,
                        containerColor = if (pair.isSynonym) EmeraldMintContainer.copy(alpha = 0.25f) else CoralErrorContainer.copy(alpha = 0.22f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                    RtlArabicText(
                                        text = pair.leftArabic,
                                        style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = TextPrimaryLight)
                                    )
                                    Text(
                                        text = if (pair.isSynonym) "=" else "≠",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = accent
                                    )
                                    RtlArabicText(
                                        text = pair.rightArabic,
                                        style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = TextPrimaryLight)
                                    )
                                }
                                Text("${pair.leftPersian} / ${pair.rightPersian} — ${pair.noteFa}", style = MaterialTheme.typography.bodyMedium, color = TextSecondaryMuted)
                            }
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "شنیدن جفت", tint = accent)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PastTimeMachineLab(
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val endings = listOf(
        Triple("تُ", "ذَهَبْتُ", "من رفتم (نشانگر اول‌شخص مفرد)"),
        Triple("تَ", "ذَهَبْتَ", "تو (پسر) رفتی"),
        Triple("تِ", "ذَهَبْتِ", "تو (دختر) رفتی"),
        Triple("نا", "ذَهَبْنا", "ما رفتیم"),
        Triple("وا", "ذَهَبُوا", "آنها رفتند")
    )
    var selectedIdx by remember { mutableIntStateOf(0) }
    val active = endings[selectedIdx]

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeaderBadge(
                title = "ماشین زمان گذشته (فعل ماضی)",
                subtitle = "یک شناسه انتخاب کنید تا به ریشه «ذَهَبَ» متصل شود و معنایش را ببینید (صفحه ۸)",
                accentColor = ArabicUnit3Accent
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                itemsIndexed(endings) { idx, (suffix, _, _) ->
                    val isSelected = idx == selectedIdx
                    TvFocusableCard(
                        onClick = {
                            selectedIdx = idx
                            onSpeakArabic(endings[idx].second, "past_$idx")
                        },
                        accentColor = ArabicUnit3Accent,
                        containerColor = if (isSelected) ArabicUnit3Accent.copy(alpha = 0.25f) else ElevatedCardSurface,
                        modifier = Modifier.testTag("past_suffix_$idx")
                    ) {
                        RtlArabicText(
                            text = "+ $suffix",
                            style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = if (isSelected) ArabicUnit3Accent else TextPrimaryLight),
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                        )
                    }
                }
            }

            TvFocusableCard(
                onClick = { onSpeakArabic(active.second, "past_result") },
                accentColor = ArabicUnit3Accent,
                containerColor = HighlightCardSurface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        RtlArabicText(
                            text = "ذَهَبَ + ${active.first}  =  ${active.second}",
                            style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 38.sp, color = ArabicUnit3Accent)
                        )
                        Text(active.third, style = MaterialTheme.typography.titleLarge, color = TextPrimaryLight)
                    }
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "شنیدن فعل ماضی", tint = ArabicUnit3Accent)
                }
            }
        }
    }
}

@Composable
private fun PresentAnatomyMatrixLab(
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedPart by remember { mutableIntStateOf(0) }
    val anatomyParts = listOf(
        Triple("تَـ", "نشانه زمان حال (مضارع)", "هر گاه یکی از حروف «أَ، تَ، يَ، نَ» اولِ فعل بیاید، یعنی کار هم‌اکنون در حال انجام است."),
        Triple("سْمَح / فْعَل", "ریشه فعل", "مغز معنایی فعل اینجاست: «سْمَح» یعنی اجازه دادن و «فْعَل» یعنی انجام دادن."),
        Triple("ـينَ", "شناسه اختصاصی تو (مؤنث)", "این پسوندِ پایانی همیشه نشان می‌دهد مخاطب ما «تو (دختر)» هستی: تَسْمَحينَ = تو اجازه می‌دهی.")
    )

    val prefixes = listOf(
        Triple("أَ", "أَذْهَبُ", "من می‌روم"),
        Triple("تَ", "تَذْهَبُ", "تو (پسر) می‌روی / او (دختر) می‌رود"),
        Triple("يَ", "يَذْهَبُ", "او (پسر) می‌رود"),
        Triple("نَ", "نَذْهَبُ", "ما می‌رویم")
    )
    var prefixIdx by remember { mutableIntStateOf(0) }

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeaderBadge(
                title = "فرمول مضارع، ماتریس طلایی و کالبدشکافی فعل",
                subtitle = "پیشوندهای زمان حال را آزمایش کنید و روی قطعات فعل «تَسْمَحينَ / تَفْعَلينَ» کلیک کنید (صفحات ۹ تا ۱۲)",
                accentColor = ArabicUnit4Accent
            )

            // Prefix switcher
            Text("۱. فرمول ساخت زمان حال (پیشوندهای أَ، تَ، يَ، نَ):", style = MaterialTheme.typography.titleMedium, color = TextPrimaryLight)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                prefixes.forEachIndexed { idx, (pre, _, _) ->
                    val active = idx == prefixIdx
                    TvFocusableCard(
                        onClick = {
                            prefixIdx = idx
                            onSpeakArabic(prefixes[idx].second, "pre_$idx")
                        },
                        accentColor = ArabicUnit4Accent,
                        containerColor = if (active) ArabicUnit4Accent.copy(alpha = 0.25f) else ElevatedCardSurface,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(modifier = Modifier.fillMaxWidth().padding(10.dp), contentAlignment = Alignment.Center) {
                            RtlArabicText(
                                text = pre,
                                style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = if (active) ArabicUnit4Accent else TextPrimaryLight)
                            )
                        }
                    }
                }
            }
            val activePrefix = prefixes[prefixIdx]
            Surface(shape = RoundedCornerShape(12.dp), color = HighlightCardSurface, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RtlArabicText(
                        text = "${activePrefix.first} + ذْهَبُ  =  ${activePrefix.second}  (${activePrefix.third})",
                        style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AmberGoldSecondary)
                    )
                }
            }

            HorizontalDivider(color = SubtleOutline)

            // Golden Time Matrix
            Text("۲. ماتریس طلایی زمان (گذشته در برابر حال):", style = MaterialTheme.typography.titleMedium, color = TextPrimaryLight)
            val matrixRows = listOf(
                Triple("من (أَنا)", "أَنا فَعَلْتُ (گذشته)", "أَنا أَفْعَلُ (حال)"),
                Triple("تو مذکر (أَنْتَ)", "أَنْتَ فَعَلْتَ (گذشته)", "أَنْتَ تَفْعَلُ (حال)"),
                Triple("تو مؤنث (أَنْتِ)", "أَنْتِ فَعَلْتِ (گذشته)", "أَنْتِ تَفْعَلينَ (حال)")
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                matrixRows.forEachIndexed { idx, (who, past, pres) ->
                    TvFocusableCard(
                        onClick = { onSpeakArabic("$past ... $pres", "mat_$idx") },
                        accentColor = ArabicUnit4Accent
                    ) {
                        @OptIn(ExperimentalLayoutApi::class)
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FlowRow(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(who, style = MaterialTheme.typography.labelLarge, color = AmberGoldSecondary)
                                RtlArabicText(text = "$past  ↔  $pres", style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextPrimaryLight))
                            }
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "شنیدن مقایسه", tint = ArabicUnit4Accent)
                        }
                    }
                }
            }

            HorizontalDivider(color = SubtleOutline)

            // Verb Anatomy Dissector
            Text("۳. کالبدشکافی فعل «تَسْمَحينَ» (روی هر بخش بزنید):", style = MaterialTheme.typography.titleMedium, color = TextPrimaryLight)
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isCompact = maxWidth < 460.dp
                if (isCompact) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        anatomyParts.forEachIndexed { idx, (piece, role, _) ->
                            val active = idx == selectedPart
                            val partColor = if (idx == 0) SkyTealPrimary else if (idx == 1) EmeraldMintTertiary else AmberGoldSecondary
                            TvFocusableCard(
                                onClick = { selectedPart = idx },
                                accentColor = partColor,
                                containerColor = if (active) HighlightCardSurface else ElevatedCardSurface,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RtlArabicText(
                                        text = piece,
                                        style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = partColor)
                                    )
                                    Text(role, style = MaterialTheme.typography.labelMedium, color = TextSecondaryMuted)
                                }
                            }
                        }
                    }
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        anatomyParts.forEachIndexed { idx, (piece, role, _) ->
                            val active = idx == selectedPart
                            val partColor = if (idx == 0) SkyTealPrimary else if (idx == 1) EmeraldMintTertiary else AmberGoldSecondary
                            TvFocusableCard(
                                onClick = { selectedPart = idx },
                                accentColor = partColor,
                                containerColor = if (active) HighlightCardSurface else ElevatedCardSurface,
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    RtlArabicText(
                                        text = piece,
                                        style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = partColor)
                                    )
                                    Text(role, style = MaterialTheme.typography.labelMedium, color = TextSecondaryMuted)
                                }
                            }
                        }
                    }
                }
            }
            Surface(shape = RoundedCornerShape(12.dp), color = ElevatedCardSurface, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "🔍 ${anatomyParts[selectedPart].second}: ${anatomyParts[selectedPart].third}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextPrimaryLight,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }
    }
}

@Composable
private fun JobsDecoderAndWisdomLab(
    onSpeakArabic: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val tokens = Arabic8VocabData.decodedSentenceTokens
    var selectedTokenIdx by remember { mutableIntStateOf(0) }

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeaderBadge(
                title = "رمزگشای رنگ‌بندی‌شده جمله و کلید حکمت‌ها",
                subtitle = "روی هر واژه از جمله بزنید تا معنای دقیق و نقش آن نمایان شود (صفحات ۱۳ تا ۱۵)",
                accentColor = ArabicUnit5Accent
            )

            @OptIn(ExperimentalLayoutApi::class)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("جمله نمونه صفحه ۱۴ (کلمه‌به‌کلمه):", style = MaterialTheme.typography.titleMedium, color = TextPrimaryLight)
                TvSecondaryButton(
                    text = "شنیدن جمله کامل",
                    icon = Icons.AutoMirrored.Filled.VolumeUp,
                    onClick = { onSpeakArabic("أَنا أَكْتُبُ بِالْقَلَمِ الْأَسْوَدِ.", "decode_full") }
                )
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                itemsIndexed(tokens) { idx, tok ->
                    val active = idx == selectedTokenIdx
                    val colors = listOf(SkyTealPrimary, EmeraldMintTertiary, AmberGoldSecondary, ArabicUnit4Accent, ArabicUnit5Accent)
                    val tint = colors[idx % colors.size]
                    TvFocusableCard(
                        onClick = {
                            selectedTokenIdx = idx
                            onSpeakArabic(tok.arabic, "tok_$idx")
                        },
                        accentColor = tint,
                        containerColor = if (active) tint.copy(alpha = 0.25f) else ElevatedCardSurface
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            RtlArabicText(
                                text = tok.arabic,
                                style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = tint)
                            )
                            Text(tok.persian, style = MaterialTheme.typography.labelLarge, color = TextPrimaryLight)
                        }
                    }
                }
            }

            val chosenToken = tokens[selectedTokenIdx]
            Surface(shape = RoundedCornerShape(12.dp), color = HighlightCardSurface, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "رمزگشایی کلمه «${chosenToken.arabic}» ← ${chosenToken.persian}",
                        style = MaterialTheme.typography.titleMedium,
                        color = AmberGoldSecondary
                    )
                    Text("نقش دستوری: ${chosenToken.roleFa}", style = MaterialTheme.typography.bodyMedium, color = TextSecondaryMuted)
                    Text("ترجمه کامل جمله: «من با خودکار مشکی می‌نویسم.»", style = MaterialTheme.typography.bodyLarge, color = EmeraldMintTertiary)
                }
            }

            HorizontalDivider(color = SubtleOutline)
            WisdomCardsSection(onSpeakArabic)
        }
    }
}

@Composable
private fun WisdomCardsSection(onSpeakArabic: (String, String) -> Unit) {
    Text("کلید حکمت‌های درسی (صفحه ۱۵):", style = MaterialTheme.typography.titleMedium, color = AmberGoldSecondary)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Arabic8VocabData.wisdomSayings.forEach { wisdom ->
            TvFocusableCard(
                onClick = { onSpeakArabic(wisdom.arabic, wisdom.id) },
                accentColor = AmberGoldSecondary,
                containerColor = AmberGoldContainer.copy(alpha = 0.26f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        RtlArabicText(
                            text = wisdom.arabic,
                            style = TextStyle(fontFamily = ArabicDisplayFontFamily, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 34.sp, color = AmberGoldSecondary)
                        )
                        Text(wisdom.persian, style = MaterialTheme.typography.bodyLarge, color = TextPrimaryLight)
                        Text(wisdom.insightFa, style = MaterialTheme.typography.bodyMedium, color = TextSecondaryMuted)
                    }
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "شنیدن حکمت", tint = AmberGoldSecondary)
                }
            }
        }
    }
}
