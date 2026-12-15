package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.model.CurriculumUnit
import com.example.data.model.SubjectBook
import com.example.data.model.UnitType
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.TutorDashboardState

@Composable
fun HomeScreen(
    dashboardState: TutorDashboardState,
    isWideScreen: Boolean,
    onOpenUnit: (unitId: Int, startStage: Int) -> Unit,
    onOpenWeakWordsReview: () -> Unit,
    onOpenAiTutor: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSubject = dashboardState.preferences.activeSubject
    val subjectUnits = remember(activeSubject) { UnifiedCurriculumCatalog.unitsFor(activeSubject) }
    val lastUnit = remember(activeSubject, dashboardState.preferences.lastUnitId, dashboardState.preferences.lastArabicUnitId) {
        UnifiedCurriculumCatalog.unitById(dashboardState.preferences.currentUnitId())
    }
    val lastStage = dashboardState.preferences.currentStageIndex()
    val primaryAccent = if (activeSubject == SubjectBook.ARABIC_8) AmberGoldSecondary else SkyTealPrimary

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columns = if (maxWidth >= 660.dp) 2 else 1
        val useFourKpiRow = maxWidth >= 900.dp

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                horizontal = if (isWideScreen) 24.dp else 14.dp,
                vertical = 14.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Compact Hero Banner
            item(span = { GridItemSpan(columns) }) {
                HeroTutorBanner(
                    activeSubject = activeSubject,
                    studentName = dashboardState.preferences.studentName,
                    lastUnit = lastUnit,
                    lastStage = lastStage,
                    isWideScreen = isWideScreen,
                    onContinueClick = { onOpenUnit(lastUnit.id, lastStage) },
                    onAskTutorClick = onOpenAiTutor
                )
            }

            // KPI / Quick Status Section (4-col only on >=900dp so 720p TV cards never squish!)
            item(span = { GridItemSpan(columns) }) {
                if (useFourKpiRow) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatChipCard(
                            title = "پیشرفت این کتاب",
                            value = "${dashboardState.overallBookPercent}٪",
                            icon = Icons.Default.AutoGraph,
                            accent = primaryAccent,
                            modifier = Modifier.weight(1f),
                            onClick = { onOpenUnit(lastUnit.id, lastStage) }
                        )
                        StatChipCard(
                            title = "امتیاز یادگیری",
                            value = "${dashboardState.preferences.totalXp} XP",
                            icon = Icons.Default.EmojiEvents,
                            accent = AmberGoldSecondary,
                            modifier = Modifier.weight(1f),
                            onClick = { onOpenUnit(lastUnit.id, lastStage) }
                        )
                        StatChipCard(
                            title = "واژگان تثبیت‌شده",
                            value = "${dashboardState.masteredWordsCount} / ${dashboardState.totalSubjectWordsCount}",
                            icon = Icons.Default.Verified,
                            accent = EmeraldMintTertiary,
                            modifier = Modifier.weight(1f),
                            onClick = onOpenWeakWordsReview
                        )
                        StatChipCard(
                            title = "نیازمند مرور",
                            value = "${dashboardState.weakWords.size} لغت",
                            icon = Icons.Default.ReplayCircleFilled,
                            accent = if (dashboardState.weakWords.isNotEmpty()) CoralError else EmeraldMintTertiary,
                            modifier = Modifier.weight(1f),
                            onClick = onOpenWeakWordsReview
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatChipCard(
                                title = "پیشرفت این کتاب",
                                value = "${dashboardState.overallBookPercent}٪",
                                icon = Icons.Default.AutoGraph,
                                accent = primaryAccent,
                                modifier = Modifier.weight(1f),
                                onClick = { onOpenUnit(lastUnit.id, lastStage) }
                            )
                            StatChipCard(
                                title = "امتیاز یادگیری",
                                value = "${dashboardState.preferences.totalXp} XP",
                                icon = Icons.Default.EmojiEvents,
                                accent = AmberGoldSecondary,
                                modifier = Modifier.weight(1f),
                                onClick = { onOpenUnit(lastUnit.id, lastStage) }
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatChipCard(
                                title = "واژگان تثبیت‌شده",
                                value = "${dashboardState.masteredWordsCount} / ${dashboardState.totalSubjectWordsCount}",
                                icon = Icons.Default.Verified,
                                accent = EmeraldMintTertiary,
                                modifier = Modifier.weight(1f),
                                onClick = onOpenWeakWordsReview
                            )
                            StatChipCard(
                                title = "نیازمند مرور",
                                value = "${dashboardState.weakWords.size} لغت",
                                icon = Icons.Default.ReplayCircleFilled,
                                accent = if (dashboardState.weakWords.isNotEmpty()) CoralError else EmeraldMintTertiary,
                                modifier = Modifier.weight(1f),
                                onClick = onOpenWeakWordsReview
                            )
                        }
                    }
                }
            }

            // Section Header
            item(span = { GridItemSpan(columns) }) {
                if (activeSubject == SubjectBook.ARABIC_8) {
                    SectionHeaderBadge(
                        title = "مسیر تصویری و گام‌به‌گام عربی پایه هشتم",
                        subtitle = "پیش‌درآمد + درس ۱ و ۲ با روخوانی حرکت‌دار، رادار اشاره و ماشین زمان فعل",
                        accentColor = AmberGoldSecondary
                    )
                } else {
                    SectionHeaderBadge(
                        title = "مسیر گام‌به‌گام درس‌های کتاب (Prospect 2)",
                        subtitle = "۷ درس اصلی + ۳ مرور جامع مطابق ترتیب کتاب درسی پایه هشتم",
                        accentColor = SkyTealPrimary
                    )
                }
            }

            // Curriculum Units
            items(subjectUnits, key = { it.id }) { unit ->
                val progress = dashboardState.lessonProgressMap[unit.id]?.completionPercent ?: 0
                val bestQuiz = dashboardState.lessonProgressMap[unit.id]?.let { p ->
                    if (p.quizTotalQuestions > 0) "${p.quizBestScore}/${p.quizTotalQuestions}" else null
                }
                UnitRoadmapCard(
                    unit = unit,
                    completionPercent = progress,
                    bestQuizLabel = bestQuiz,
                    isLastVisited = unit.id == lastUnit.id,
                    onClick = { onOpenUnit(unit.id, 0) }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroTutorBanner(
    activeSubject: SubjectBook,
    studentName: String,
    lastUnit: CurriculumUnit,
    lastStage: Int,
    isWideScreen: Boolean,
    onContinueClick: () -> Unit,
    onAskTutorClick: () -> Unit
) {
    val stageLabels = if (activeSubject == SubjectBook.ARABIC_8) {
        listOf("متن و خواندن", "واژگان", "آزمایشگاه الگو", "حل تمرین", "آزمون")
    } else {
        listOf("مکالمه", "واژگان", "گرامر", "حل تمرین", "آزمون")
    }
    val stageName = stageLabels.getOrElse(lastStage) { stageLabels.first() }
    val isArabic = activeSubject == SubjectBook.ARABIC_8

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(DeepSlateSurface)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_tv_banner_1794882547276),
            contentDescription = "تصویر پس‌زمینه کتاب فعال",
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.25f
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            MidnightBg.copy(alpha = 0.94f),
                            MidnightBg.copy(alpha = 0.8f),
                            DeepSlateSurface.copy(alpha = 0.6f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isWideScreen) 22.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (isArabic) AmberGoldContainer else SkyTealContainer
                ) {
                    Text(
                        text = if (isArabic) "عربی پایه هشتم • کشف کدهای زبان قرآن" else "انگلیسی پایه هشتم • Prospect 2",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isArabic) AmberGoldSecondary else SkyTealPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = EmeraldMintContainer
                ) {
                    Text(
                        text = "۱۰۰٪ آفلاین • بدون نیاز به اینترنت",
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldMintTertiary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }

            Text(
                text = "خوش آمدی، $studentName!",
                style = if (isWideScreen) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.headlineSmall,
                color = TextPrimaryLight
            )
            Text(
                text = if (isArabic) {
                    "روخوانی حرکت‌دار، رادار اشاره، ماشین زمان ماضی/مضارع و رمزگشایی جمله بدون حفظ طوطی‌وار"
                } else {
                    "آموزش کامل ۷ درس کتاب پراسپکت ۲ روی گوشی، تبلت و تلویزیون با تلفظ همزمان و مرور هوشمند"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondaryMuted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TvActionButton(
                    text = "ادامه: ${lastUnit.numberLabel} ($stageName)",
                    icon = Icons.AutoMirrored.Filled.ArrowForward,
                    containerColor = if (isArabic) AmberGoldSecondary else SkyTealPrimary,
                    onClick = onContinueClick,
                    modifier = Modifier.testTag("continue_learning_button")
                )
                TvSecondaryButton(
                    text = "پرسش از معلم هوشمند",
                    icon = Icons.Default.Psychology,
                    accentColor = if (isArabic) SkyTealPrimary else AmberGoldSecondary,
                    onClick = onAskTutorClick,
                    modifier = Modifier.testTag("hero_ask_tutor_button")
                )
            }
        }
    }
}

@Composable
private fun StatChipCard(
    title: String,
    value: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    TvFocusableCard(
        onClick = onClick,
        accentColor = accent,
        containerColor = DeepSlateSurface,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = accent.copy(alpha = 0.16f),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimaryLight,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextTertiarySubtle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun UnitRoadmapCard(
    unit: CurriculumUnit,
    completionPercent: Int,
    bestQuizLabel: String?,
    isLastVisited: Boolean,
    onClick: () -> Unit
) {
    TvFocusableCard(
        onClick = onClick,
        accentColor = unit.accentColor,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("unit_card_${unit.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = unit.accentColor.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = unit.numberLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = unit.accentColor,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (unit.type == UnitType.REVIEW) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = AmberGoldContainer
                        ) {
                            Text(
                                text = "مرور و جمع‌بندی",
                                style = MaterialTheme.typography.labelMedium,
                                color = AmberGoldSecondary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    if (isLastVisited) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = EmeraldMintContainer
                        ) {
                            Text(
                                text = "آخرین مرحله",
                                style = MaterialTheme.typography.labelMedium,
                                color = EmeraldMintTertiary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
                Text(
                    text = unit.pageRange,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextTertiarySubtle
                )
            }

            TargetLanguageText(
                text = unit.titleEn,
                isArabic = unit.isArabic,
                color = TextPrimaryLight,
                fontSizeSp = if (unit.isArabic) 20 else 18
            )
            Text(
                text = "${unit.titleFa} — ${unit.themeFa}",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondaryMuted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                LinearProgressIndicator(
                    progress = { (completionPercent / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .weight(1f)
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = unit.accentColor,
                    trackColor = SubtleOutline
                )
                Text(
                    text = "$completionPercent٪",
                    style = MaterialTheme.typography.labelLarge,
                    color = unit.accentColor
                )
                if (bestQuizLabel != null) {
                    Text(
                        text = "آزمون: $bestQuizLabel",
                        style = MaterialTheme.typography.labelMedium,
                        color = AmberGoldSecondary
                    )
                }
            }
        }
    }
}
