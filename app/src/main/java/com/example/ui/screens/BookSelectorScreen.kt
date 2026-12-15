package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.model.SubjectBook
import com.example.ui.components.TvActionButton
import com.example.ui.components.TvFocusableCard
import com.example.ui.theme.*
import com.example.ui.viewmodel.TutorDashboardState

/**
 * First-launch Book Selection screen: students pick Arabic 8th Grade or English Prospect 2
 * cleanly before entering the book workspace, with zero cluttered menus or overflow.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookSelectorScreen(
    dashboardState: TutorDashboardState,
    isTv: Boolean,
    onSelectBook: (SubjectBook) -> Unit,
    modifier: Modifier = Modifier
) {
    val arabicCount = UnifiedCurriculumCatalog.unitsFor(SubjectBook.ARABIC_8).size
    val arabicWords = UnifiedCurriculumCatalog.wordsFor(SubjectBook.ARABIC_8).size
    val englishCount = UnifiedCurriculumCatalog.unitsFor(SubjectBook.ENGLISH_8).size
    val englishWords = UnifiedCurriculumCatalog.wordsFor(SubjectBook.ENGLISH_8).size

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightBg)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(
                horizontal = if (isTv) 32.dp else 16.dp,
                vertical = if (isTv) 20.dp else 14.dp
            )
    ) {
        val sideBySide = maxWidth >= 680.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 1120.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(if (isTv) 18.dp else 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Compact Welcome Banner (bounded, never overflows screen/frame)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(DeepSlateSurface)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_tv_banner_1794882547276),
                    contentDescription = "کتابخانه هوشمند پایه هشتم",
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop,
                    alpha = 0.26f
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    MidnightBg.copy(alpha = 0.94f),
                                    MidnightBg.copy(alpha = 0.82f),
                                    DeepSlateSurface.copy(alpha = 0.65f)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(if (sideBySide) 24.dp else 18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = SkyTealContainer
                        ) {
                            Text(
                                text = "کاملاً آفلاین • ویژه موبایل و تلویزیون",
                                style = MaterialTheme.typography.labelMedium,
                                color = SkyTealPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = AmberGoldContainer
                        ) {
                            Text(
                                text = "امتیاز کل: ${dashboardState.preferences.totalXp} XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = AmberGoldSecondary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Text(
                        text = "خوش آمدی، ${dashboardState.preferences.studentName}!",
                        style = if (sideBySide) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.headlineSmall,
                        color = TextPrimaryLight
                    )
                    Text(
                        text = "ابتدا کتاب درسی مورد نظر خود را انتخاب کنید تا وارد محیط آموزش، روخوانی، تمرین و معلم هوشمند شوید.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondaryMuted
                    )
                }
            }

            // Book Selection Grid (2 columns on wide/TV, vertical stack on phones)
            if (sideBySide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    BookEntryCard(
                        subject = SubjectBook.ARABIC_8,
                        progressPercent = dashboardState.arabicBookPercent,
                        unitCountLabel = "$arabicCount بخش آموزشی (پیش‌درآمد + درس ۱ و ۲)",
                        wordCountLabel = "$arabicWords واژه حرکت‌دار",
                        highlights = listOf(
                            "روخوانی صوتی با اعراب کامل و هایلایت کلمه",
                            "آزمایشگاه بصری: رادار اشاره، ماشین زمان ماضی و مضارع",
                            "رمزگشایی رنگ‌بندی‌شده جمله و کلید حکمت‌ها"
                        ),
                        ctaText = "ورود به کتاب عربی پایه هشتم",
                        onClick = { onSelectBook(SubjectBook.ARABIC_8) },
                        modifier = Modifier.weight(1f)
                    )
                    BookEntryCard(
                        subject = SubjectBook.ENGLISH_8,
                        progressPercent = dashboardState.englishBookPercent,
                        unitCountLabel = "$englishCount فصل (۷ درس اصلی + ۳ مرور جامع)",
                        wordCountLabel = "$englishWords واژه + تلفظ",
                        highlights = listOf(
                            "مکالمات کامل کتاب Prospect 2 با تلفظ آهسته و عادی",
                            "آموزش گام‌به‌گام گرامر، آواشناسی و حل تمرین کتاب",
                            "فلش‌کارت هوشمند و تمرین تلفظ با معلم هوشمند"
                        ),
                        ctaText = "ورود به کتاب انگلیسی (Prospect 2)",
                        onClick = { onSelectBook(SubjectBook.ENGLISH_8) },
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    BookEntryCard(
                        subject = SubjectBook.ARABIC_8,
                        progressPercent = dashboardState.arabicBookPercent,
                        unitCountLabel = "$arabicCount بخش آموزشی (پیش‌درآمد + درس ۱ و ۲)",
                        wordCountLabel = "$arabicWords واژه حرکت‌دار",
                        highlights = listOf(
                            "روخوانی صوتی با اعراب کامل و هایلایت کلمه",
                            "آزمایشگاه بصری: رادار اشاره، ماشین زمان ماضی و مضارع",
                            "رمزگشایی رنگ‌بندی‌شده جمله و کلید حکمت‌ها"
                        ),
                        ctaText = "ورود به کتاب عربی پایه هشتم",
                        onClick = { onSelectBook(SubjectBook.ARABIC_8) },
                        modifier = Modifier.fillMaxWidth()
                    )
                    BookEntryCard(
                        subject = SubjectBook.ENGLISH_8,
                        progressPercent = dashboardState.englishBookPercent,
                        unitCountLabel = "$englishCount فصل (۷ درس اصلی + ۳ مرور جامع)",
                        wordCountLabel = "$englishWords واژه + تلفظ",
                        highlights = listOf(
                            "مکالمات کامل کتاب Prospect 2 با تلفظ آهسته و عادی",
                            "آموزش گام‌به‌گام گرامر، آواشناسی و حل تمرین کتاب",
                            "فلش‌کارت هوشمند و تمرین تلفظ با معلم هوشمند"
                        ),
                        ctaText = "ورود به کتاب انگلیسی (Prospect 2)",
                        onClick = { onSelectBook(SubjectBook.ENGLISH_8) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Text(
                text = if (isTv) {
                    "راهنمای کنترل تلویزیون: با کلیدهای چپ و راست کتاب را انتخاب و با OK وارد شوید (تغییر کتاب در منوی داخل برنامه نیز در دسترس است)"
                } else {
                    "پس از ورود به هر کتاب، از طریق منو می‌توانید به‌سرعت بین عربی و انگلیسی جابه‌جا شوید"
                },
                style = MaterialTheme.typography.labelMedium,
                color = TextTertiarySubtle
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BookEntryCard(
    subject: SubjectBook,
    progressPercent: Int,
    unitCountLabel: String,
    wordCountLabel: String,
    highlights: List<String>,
    ctaText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isArabic = subject == SubjectBook.ARABIC_8
    val accent = if (isArabic) AmberGoldSecondary else SkyTealPrimary
    val container = if (isArabic) DeepSlateSurface else DeepSlateSurface
    val badgeBg = if (isArabic) AmberGoldContainer else SkyTealContainer

    TvFocusableCard(
        onClick = onClick,
        accentColor = accent,
        containerColor = container,
        focusedContainerColor = HighlightCardSurface,
        cornerRadius = 22.dp,
        modifier = modifier.testTag("select_book_${subject.name}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = badgeBg,
                        modifier = Modifier.size(46.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isArabic) Icons.Default.AutoStories else Icons.Default.Translate,
                                contentDescription = subject.titleFa,
                                tint = accent,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = subject.titleFa,
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimaryLight,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = subject.subtitleFa,
                            style = MaterialTheme.typography.labelMedium,
                            color = accent,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = ElevatedCardSurface
                ) {
                    Text(
                        text = "پیشرفت $progressPercent٪",
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldMintTertiary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = ElevatedCardSurface) {
                    Text(
                        text = unitCountLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = TextPrimaryLight,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Surface(shape = RoundedCornerShape(8.dp), color = ElevatedCardSurface) {
                    Text(
                        text = wordCountLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                highlights.forEach { bullet ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = EmeraldMintTertiary,
                            modifier = Modifier.size(16.dp).padding(top = 2.dp)
                        )
                        Text(
                            text = bullet,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondaryMuted,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            LinearProgressIndicator(
                progress = { (progressPercent / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = accent,
                trackColor = SubtleOutline
            )

            TvActionButton(
                text = ctaText,
                icon = Icons.AutoMirrored.Filled.ArrowForward,
                containerColor = accent,
                onClick = onClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
