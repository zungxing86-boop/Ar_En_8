package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.model.SubjectBook
import com.example.data.model.UnitType
import com.example.data.model.VocabWord
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.TutorDashboardState

private enum class DictionaryMode {
    BROWSE,
    FLASHCARD,
    QUIZ
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DictionaryScreen(
    dashboardState: TutorDashboardState,
    initialWeakOnly: Boolean,
    isWideScreen: Boolean,
    buildReviewQueue: (SubjectBook, Int?) -> List<VocabWord>,
    onPlayWord: (text: String, isArabic: Boolean) -> Unit,
    onRecordWordReview: (VocabWord, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSubject = dashboardState.preferences.activeSubject
    val isArabicBook = activeSubject == SubjectBook.ARABIC_8
    val subjectWords = remember(activeSubject) { UnifiedCurriculumCatalog.wordsFor(activeSubject) }
    val lessonUnits = remember(activeSubject) {
        if (isArabicBook) {
            UnifiedCurriculumCatalog.unitsFor(activeSubject)
        } else {
            UnifiedCurriculumCatalog.unitsFor(activeSubject).filter { it.type == UnitType.LESSON }
        }
    }

    var mode by remember(initialWeakOnly) {
        mutableStateOf(if (initialWeakOnly) DictionaryMode.FLASHCARD else DictionaryMode.BROWSE)
    }
    var selectedLessonFilter by remember(activeSubject) { mutableStateOf<Int?>(null) }
    var weakOnlyFilter by remember(initialWeakOnly) { mutableStateOf(initialWeakOnly) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredWords = remember(activeSubject, selectedLessonFilter, weakOnlyFilter, searchQuery, dashboardState.wordMasteryMap) {
        subjectWords.filter { word ->
            val matchesLesson = selectedLessonFilter == null || word.lessonId == selectedLessonFilter
            val mastery = dashboardState.wordMasteryMap[word.id]
            val matchesWeak = !weakOnlyFilter || (mastery != null && (mastery.wrongCount > 0 && mastery.masteryLevel < 4))
            val matchesQuery = searchQuery.isBlank() ||
                word.english.contains(searchQuery, ignoreCase = true) ||
                word.persian.contains(searchQuery)
            matchesLesson && matchesWeak && matchesQuery
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = if (isWideScreen) 28.dp else 14.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SectionHeaderBadge(
            title = if (isArabicBook) "واژه‌نامه حرکت‌دار، مترادف و متضاد عربی" else "آموزش واژگان و دیکشنری هوشمند",
            subtitle = if (isArabicBook) {
                "تمرین درک واژگان عربی ← فارسی، هم‌معنی‌ها و متضادها (بدون ترجمه فارسی به عربی)"
            } else {
                "استخراج تمام لغات دروس و Photo Dictionary، تلفظ صوتی و تکرار هوشمند لغات فراموش‌شده"
            },
            accentColor = if (isArabicBook) AmberGoldSecondary else SkyTealPrimary
        )

        // Mode Switcher
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(DictionaryMode.entries) { entry ->
                val active = mode == entry
                val label = when (entry) {
                    DictionaryMode.BROWSE -> "واژه‌نامه هوشمند"
                    DictionaryMode.FLASHCARD -> "فلش‌کارت مرور هوشمند"
                    DictionaryMode.QUIZ -> if (isArabicBook) "آزمون درک واژه (عربی ← فارسی)" else "آزمون دوطرفه (EN ↔ FA)"
                }
                TvFocusableCard(
                    onClick = { mode = entry },
                    accentColor = SkyTealPrimary,
                    containerColor = if (active) SkyTealContainer else DeepSlateSurface,
                    cornerRadius = 12.dp,
                    modifier = Modifier.testTag("dict_mode_${entry.name}")
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (active) TextPrimaryLight else TextSecondaryMuted,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            }
        }

        // Lesson & Weak Filter Row
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                TvFocusableCard(
                    onClick = {
                        selectedLessonFilter = null
                        weakOnlyFilter = false
                    },
                    accentColor = SkyTealPrimary,
                    containerColor = if (selectedLessonFilter == null && !weakOnlyFilter) SkyTealContainer else DeepSlateSurface,
                    cornerRadius = 10.dp
                ) {
                    Text(
                        text = "همه (${subjectWords.size})",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextPrimaryLight,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
            item {
                TvFocusableCard(
                    onClick = {
                        weakOnlyFilter = !weakOnlyFilter
                        if (weakOnlyFilter) selectedLessonFilter = null
                    },
                    accentColor = CoralError,
                    containerColor = if (weakOnlyFilter) CoralErrorContainer else DeepSlateSurface,
                    cornerRadius = 10.dp
                ) {
                    Text(
                        text = "لغات فراموش‌شده (${dashboardState.weakWords.size})",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (weakOnlyFilter) TextPrimaryLight else CoralError,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
            items(lessonUnits, key = { it.id }) { unit ->
                val active = selectedLessonFilter == unit.id && !weakOnlyFilter
                TvFocusableCard(
                    onClick = {
                        selectedLessonFilter = unit.id
                        weakOnlyFilter = false
                    },
                    accentColor = unit.accentColor,
                    containerColor = if (active) unit.accentColor.copy(alpha = 0.25f) else DeepSlateSurface,
                    cornerRadius = 10.dp
                ) {
                    Text(
                        text = unit.numberLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = TextPrimaryLight,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }

        when (mode) {
            DictionaryMode.BROWSE -> {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(if (isArabicBook) "جستجوی واژه عربی یا معنی فارسی..." else "جستجوی کلمه انگلیسی یا معنی فارسی...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dictionary_search_input"),
                    shape = RoundedCornerShape(14.dp)
                )

                if (filteredWords.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = if (weakOnlyFilter) "تبریک! هیچ لغت فراموش‌شده‌ای در این بخش ثبت نشده است." else "موردی یافت نشد.",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondaryMuted
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(bottom = 20.dp)
                    ) {
                        items(filteredWords, key = { it.id }) { word ->
                            val isAr = word.subject == SubjectBook.ARABIC_8
                            val mastery = dashboardState.wordMasteryMap[word.id]
                            val level = mastery?.masteryLevel ?: 0
                            TvFocusableCard(
                                onClick = { onPlayWord("${word.english}. ${word.exampleEn}", isAr) },
                                accentColor = if (isAr) AmberGoldSecondary else SkyTealPrimary
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            TargetLanguageText(
                                                text = word.english,
                                                isArabic = isAr,
                                                color = if (isAr) AmberGoldSecondary else SkyTealPrimary,
                                                fontSizeSp = if (isAr) 21 else 19
                                            )
                                            Text(text = word.phonetic, style = MaterialTheme.typography.labelMedium, color = TextTertiarySubtle)
                                            Surface(
                                                shape = RoundedCornerShape(50),
                                                color = if (level >= 3) EmeraldMintContainer else DeepSlateSurface
                                            ) {
                                                Text(
                                                    text = "تسلط $level/۵",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = if (level >= 3) EmeraldMintTertiary else AmberGoldSecondary,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = "${word.persian}  •  ${word.categoryFa} (ص ${word.bookPage})",
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = TextPrimaryLight
                                        )
                                        TargetLanguageText(
                                            text = word.exampleEn,
                                            isArabic = isAr,
                                            color = TextSecondaryMuted,
                                            fontSizeSp = if (isAr) 17 else 15
                                        )
                                        Text(
                                            text = word.exampleFa,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = TextTertiarySubtle
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "پخش تلفظ",
                                        tint = if (isAr) AmberGoldSecondary else SkyTealPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            DictionaryMode.FLASHCARD -> {
                val queue = remember(activeSubject, selectedLessonFilter, weakOnlyFilter) {
                    val base = buildReviewQueue(activeSubject, selectedLessonFilter)
                    if (weakOnlyFilter && dashboardState.weakWords.isNotEmpty()) dashboardState.weakWords else base
                }
                SmartFlashcardDeck(
                    words = queue,
                    isArabicBook = isArabicBook,
                    isWideScreen = isWideScreen,
                    onPlayWord = { txt -> onPlayWord(txt, isArabicBook) },
                    onMarkKnown = { w -> onRecordWordReview(w, true) },
                    onMarkForgotten = { w -> onRecordWordReview(w, false) }
                )
            }

            DictionaryMode.QUIZ -> {
                val pool = remember(activeSubject, selectedLessonFilter) {
                    buildReviewQueue(activeSubject, selectedLessonFilter)
                }
                VocabQuizDeck(
                    pool = pool,
                    allBookWords = subjectWords,
                    isArabicBook = isArabicBook,
                    onPlayWord = { txt -> onPlayWord(txt, isArabicBook) },
                    onRecordResult = onRecordWordReview
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SmartFlashcardDeck(
    words: List<VocabWord>,
    isArabicBook: Boolean,
    isWideScreen: Boolean,
    onPlayWord: (String) -> Unit,
    onMarkKnown: (VocabWord) -> Unit,
    onMarkForgotten: (VocabWord) -> Unit
) {
    if (words.isEmpty()) return
    var index by remember(words) { mutableIntStateOf(0) }
    var revealed by remember(index, words) { mutableStateOf(false) }
    // For Arabic, strictly adhere to Page 3 rule: NEVER ask Persian -> Arabic!
    var askPersianToEnglish by remember(isArabicBook) { mutableStateOf(false) }

    val word = words[index % words.size]

    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "کارت ${(index % words.size) + 1} از ${words.size} (اولویت هوشمند با لغات نیازمند مرور)",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondaryMuted
            )
            if (!isArabicBook) {
                TvSecondaryButton(
                    text = if (askPersianToEnglish) "حالت: فارسی ← انگلیسی" else "حالت: انگلیسی ← فارسی",
                    icon = Icons.Default.SwapHoriz,
                    onClick = {
                        askPersianToEnglish = !askPersianToEnglish
                        revealed = false
                    }
                )
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(if (isWideScreen) 24.dp else 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "${word.categoryFa} • صفحه ${word.bookPage}",
                    style = MaterialTheme.typography.labelLarge,
                    color = AmberGoldSecondary
                )

                if (!askPersianToEnglish || isArabicBook) {
                    TargetLanguageText(
                        text = word.english,
                        isArabic = isArabicBook,
                        color = if (isArabicBook) AmberGoldSecondary else SkyTealPrimary,
                        fontSizeSp = if (isArabicBook) 30 else 28
                    )
                    Text(text = word.phonetic, style = MaterialTheme.typography.titleMedium, color = TextTertiarySubtle)
                    TvSecondaryButton(
                        text = if (isArabicBook) "شنیدن تلفظ عربی" else "شنیدن تلفظ انگلیسی",
                        icon = Icons.AutoMirrored.Filled.VolumeUp,
                        onClick = { onPlayWord(word.english) }
                    )
                } else {
                    Text(text = word.persian, style = MaterialTheme.typography.displaySmall, color = SkyTealPrimary)
                }

                if (revealed) {
                    HorizontalDivider(color = SubtleOutline)
                    if (!askPersianToEnglish || isArabicBook) {
                        Text(text = word.persian, style = MaterialTheme.typography.headlineMedium, color = EmeraldMintTertiary)
                    } else {
                        LtrEnglishText(text = "${word.english} (${word.phonetic})")
                    }
                    TargetLanguageText(text = word.exampleEn, isArabic = isArabicBook, color = TextPrimaryLight, fontSizeSp = 19)
                    Text(text = word.exampleFa, style = MaterialTheme.typography.bodyMedium, color = TextSecondaryMuted)
                }
            }
        }

        if (!revealed) {
            TvActionButton(
                text = "نمایش معنی و مثال",
                icon = Icons.Default.Visibility,
                onClick = { revealed = true },
                modifier = Modifier.fillMaxWidth().testTag("flashcard_reveal")
            )
        } else if (isWideScreen) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TvActionButton(
                    text = "فراموش کرده بودم (تکرار شود)",
                    icon = Icons.Default.Replay,
                    containerColor = CoralError,
                    onClick = {
                        onMarkForgotten(word)
                        index++
                    },
                    modifier = Modifier.weight(1f).testTag("flashcard_forgot")
                )
                TvActionButton(
                    text = "کاملاً بلدم ✓",
                    icon = Icons.Default.Check,
                    containerColor = EmeraldMintTertiary,
                    onClick = {
                        onMarkKnown(word)
                        index++
                    },
                    modifier = Modifier.weight(1f).testTag("flashcard_known")
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                TvActionButton(
                    text = "کاملاً بلدم ✓",
                    icon = Icons.Default.Check,
                    containerColor = EmeraldMintTertiary,
                    onClick = {
                        onMarkKnown(word)
                        index++
                    },
                    modifier = Modifier.fillMaxWidth().testTag("flashcard_known")
                )
                TvActionButton(
                    text = "فراموش کرده بودم (تکرار شود)",
                    icon = Icons.Default.Replay,
                    containerColor = CoralError,
                    onClick = {
                        onMarkForgotten(word)
                        index++
                    },
                    modifier = Modifier.fillMaxWidth().testTag("flashcard_forgot")
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VocabQuizDeck(
    pool: List<VocabWord>,
    allBookWords: List<VocabWord>,
    isArabicBook: Boolean,
    onPlayWord: (String) -> Unit,
    onRecordResult: (VocabWord, Boolean) -> Unit
) {
    if (pool.size < 4) return
    var questionCounter by remember(pool) { mutableIntStateOf(0) }
    val targetWord = remember(questionCounter, pool) { pool[questionCounter % pool.size] }
    // For Arabic, always quiz Target Arabic -> Persian meaning (never Persian -> Arabic)
    val askTargetToPersian = remember(questionCounter, isArabicBook) {
        if (isArabicBook) true else questionCounter % 2 == 0
    }

    val options = remember(targetWord, askTargetToPersian) {
        val distractors = allBookWords.filter { it.id != targetWord.id }.shuffled().take(3)
        (distractors + targetWord).shuffled()
    }
    var selectedId by remember(questionCounter, pool) { mutableStateOf<String?>(null) }

    Card(
        colors = CardDefaults.cardColors(containerColor = DeepSlateSurface),
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = when {
                        isArabicBook -> "درک واژه عربی ← انتخاب معنای درست فارسی"
                        askTargetToPersian -> "پرسش انگلیسی ← انتخاب معنی فارسی"
                        else -> "پرسش فارسی ← انتخاب کلمه انگلیسی"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = AmberGoldSecondary
                )
                TvSecondaryButton(
                    text = "تلفظ کلمه",
                    icon = Icons.AutoMirrored.Filled.VolumeUp,
                    onClick = { onPlayWord(targetWord.english) }
                )
            }

            if (askTargetToPersian) {
                TargetLanguageText(
                    text = targetWord.english,
                    isArabic = isArabicBook,
                    color = if (isArabicBook) AmberGoldSecondary else SkyTealPrimary,
                    fontSizeSp = if (isArabicBook) 28 else 26
                )
            } else {
                Text(text = targetWord.persian, style = MaterialTheme.typography.displaySmall, color = SkyTealPrimary)
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                options.forEach { optWord ->
                    val picked = selectedId == optWord.id
                    val isRight = optWord.id == targetWord.id
                    val bg = when {
                        selectedId == null -> ElevatedCardSurface
                        isRight -> EmeraldMintContainer
                        picked -> CoralErrorContainer
                        else -> ElevatedCardSurface
                    }
                    TvFocusableCard(
                        onClick = {
                            if (selectedId == null) {
                                selectedId = optWord.id
                                onRecordResult(targetWord, isRight)
                            }
                        },
                        accentColor = if (selectedId != null && isRight) EmeraldMintTertiary else SkyTealPrimary,
                        containerColor = bg
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (askTargetToPersian) {
                                Text(text = optWord.persian, style = MaterialTheme.typography.bodyLarge, color = TextPrimaryLight)
                            } else {
                                LtrEnglishText(text = optWord.english)
                            }
                            if (selectedId != null && (isRight || picked)) {
                                Icon(
                                    imageVector = if (isRight) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                    contentDescription = null,
                                    tint = if (isRight) EmeraldMintTertiary else CoralError
                                )
                            }
                        }
                    }
                }
            }

            if (selectedId != null) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (selectedId == targetWord.id) "✅ عالی بود! امتیاز و تسلط افزایش یافت." else "❌ پاسخ درست: ${targetWord.english} = ${targetWord.persian}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimaryLight
                    )
                    TvActionButton(
                        text = "کلمه بعدی",
                        onClick = { questionCounter++ },
                        modifier = Modifier.testTag("vocab_quiz_next")
                    )
                }
            }
        }
    }
}
