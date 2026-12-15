package com.example

import android.app.UiModeManager
import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.model.SubjectBook
import com.example.firebase.configureAppCheck
import com.example.ui.components.TvFocusableCard
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.TutorViewModel

private object AppRoutes {
    const val BOOK_SELECTOR = "book_selector"
    const val HOME = "home"
    const val LESSON = "lesson/{unitId}/{stageIndex}"
    const val DICTIONARY = "dictionary?weakOnly={weakOnly}"
    const val PRONUNCIATION = "pronunciation"
    const val AI_TUTOR = "tutor?unitId={unitId}&prompt={prompt}"
    const val PROGRESS = "progress"

    fun lessonRoute(unitId: Int, stageIndex: Int = 0) = "lesson/$unitId/$stageIndex"
    fun dictionaryRoute(weakOnly: Boolean = false) = "dictionary?weakOnly=$weakOnly"
    fun tutorRoute(unitId: Int, prompt: String = "") =
        "tutor?unitId=$unitId&prompt=${android.net.Uri.encode(prompt)}"
}

private data class NavDestinationItem(
    val routeBase: String,
    val titleFa: String,
    val shortTitleFa: String,
    val icon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Mandatory Step 1: Configure Firebase App Check with launch Intent before UI/ViewModels
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            ProspectTutorTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    ProspectTutorApp()
                }
            }
        }
    }
}

@Composable
fun ProspectTutorApp(
    viewModel: TutorViewModel = viewModel()
) {
    val context = LocalContext.current
    val isTv = remember(context) {
        val uiModeManager = context.getSystemService(Context.UI_MODE_SERVICE) as? UiModeManager
        uiModeManager?.currentModeType == Configuration.UI_MODE_TYPE_TELEVISION
    }

    val navController = rememberNavController()
    val dashboardState by viewModel.dashboardState.collectAsStateWithLifecycle()
    val playbackState by viewModel.playbackState.collectAsStateWithLifecycle()
    val pronunciationResult by viewModel.pronunciationResult.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val tutorStreamState by viewModel.tutorStreamState.collectAsStateWithLifecycle()

    val activeSubject = dashboardState.preferences.activeSubject
    var tutorSelectedUnitId by remember(activeSubject) {
        mutableIntStateOf(UnifiedCurriculumCatalog.defaultUnitIdFor(activeSubject))
    }

    // Collapsible menu starts CLOSED so TV & phone workspaces stay uncluttered
    var isMenuDrawerOpen by remember { mutableStateOf(false) }

    val navItems = remember {
        listOf(
            NavDestinationItem(AppRoutes.HOME, "خانه و درس‌ها", "خانه", Icons.Default.Home, "nav_home"),
            NavDestinationItem("dictionary", "واژگان هوشمند", "واژگان", Icons.Default.MenuBook, "nav_dictionary"),
            NavDestinationItem(AppRoutes.PRONUNCIATION, "تلفظ و خواندن", "تلفظ", Icons.Default.RecordVoiceOver, "nav_pronunciation"),
            NavDestinationItem("tutor", "معلم هوشمند", "معلم", Icons.Default.Psychology, "nav_tutor"),
            NavDestinationItem(AppRoutes.PROGRESS, "پیشرفت و راهنما", "پیشرفت", Icons.Default.Assessment, "nav_progress")
        )
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AppRoutes.BOOK_SELECTOR
    val isInBookWorkspace = currentRoute != AppRoutes.BOOK_SELECTOR

    BackHandler(enabled = isMenuDrawerOpen) {
        isMenuDrawerOpen = false
    }

    val navigateToSection: (NavDestinationItem) -> Unit = { item ->
        viewModel.stopSpeaking()
        isMenuDrawerOpen = false
        val target = when (item.routeBase) {
            "dictionary" -> AppRoutes.dictionaryRoute(false)
            "tutor" -> AppRoutes.tutorRoute(tutorSelectedUnitId, "")
            else -> item.routeBase
        }
        navController.navigate(target) {
            popUpTo(AppRoutes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    val quickSwitchBook: (SubjectBook) -> Unit = { subject ->
        viewModel.stopSpeaking()
        viewModel.setActiveSubject(subject)
        isMenuDrawerOpen = false
        navController.navigate(AppRoutes.HOME) {
            popUpTo(AppRoutes.BOOK_SELECTOR) { inclusive = false }
            launchSingleTop = true
        }
    }

    val openBookSelector: () -> Unit = {
        viewModel.stopSpeaking()
        isMenuDrawerOpen = false
        navController.navigate(AppRoutes.BOOK_SELECTOR) {
            popUpTo(AppRoutes.BOOK_SELECTOR) { inclusive = true }
            launchSingleTop = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBg)
    ) {
        val isWideScreen = maxWidth >= 600.dp || isTv

        Box(modifier = Modifier.fillMaxSize()) {
            if (!isInBookWorkspace) {
                // Step 1: Dedicated Book Selection Screen (no clutter, no side menus)
                ProspectNavHost(
                    navController = navController,
                    viewModel = viewModel,
                    dashboardState = dashboardState,
                    playbackState = playbackState,
                    pronunciationResult = pronunciationResult,
                    chatMessages = chatMessages,
                    tutorStreamState = tutorStreamState,
                    tutorSelectedUnitId = tutorSelectedUnitId,
                    onSelectTutorUnit = { tutorSelectedUnitId = it },
                    onEnterBook = { subject -> quickSwitchBook(subject) },
                    isWideScreen = isWideScreen,
                    isTv = isTv
                )
            } else if (isWideScreen) {
                // Wide / Android TV Book Workspace: compact top bar + closed-by-default menu drawer
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(
                            horizontal = if (isTv) 24.dp else 12.dp,
                            vertical = if (isTv) 14.dp else 8.dp
                        )
                ) {
                    BookWorkspaceTopBar(
                        activeSubject = activeSubject,
                        xp = dashboardState.preferences.totalXp,
                        isTv = isTv,
                        onOpenMenu = { isMenuDrawerOpen = true },
                        onQuickToggleSubject = {
                            val next = if (activeSubject == SubjectBook.ARABIC_8) SubjectBook.ENGLISH_8 else SubjectBook.ARABIC_8
                            quickSwitchBook(next)
                        },
                        onOpenBookSelector = openBookSelector
                    )

                    Spacer(Modifier.height(10.dp))

                    Box(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(modifier = Modifier.widthIn(max = 1180.dp).fillMaxSize()) {
                            ProspectNavHost(
                                navController = navController,
                                viewModel = viewModel,
                                dashboardState = dashboardState,
                                playbackState = playbackState,
                                pronunciationResult = pronunciationResult,
                                chatMessages = chatMessages,
                                tutorStreamState = tutorStreamState,
                                tutorSelectedUnitId = tutorSelectedUnitId,
                                onSelectTutorUnit = { tutorSelectedUnitId = it },
                                onEnterBook = { subject -> quickSwitchBook(subject) },
                                isWideScreen = true,
                                isTv = isTv
                            )
                        }
                    }
                }
            } else {
                // Smartphone Book Workspace: Top Bar with Menu/Quick-Switch + M3 Bottom NavigationBar
                Scaffold(
                    containerColor = MidnightBg,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    topBar = {
                        BookWorkspaceTopBar(
                            activeSubject = activeSubject,
                            xp = dashboardState.preferences.totalXp,
                            isTv = false,
                            onOpenMenu = { isMenuDrawerOpen = true },
                            onQuickToggleSubject = {
                                val next = if (activeSubject == SubjectBook.ARABIC_8) SubjectBook.ENGLISH_8 else SubjectBook.ARABIC_8
                                quickSwitchBook(next)
                            },
                            onOpenBookSelector = openBookSelector
                        )
                    },
                    bottomBar = {
                        NavigationBar(
                            containerColor = DeepSlateSurface,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            navItems.forEach { item ->
                                val selected = currentRoute.startsWith(item.routeBase)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToSection(item) },
                                    icon = {
                                        Icon(imageVector = item.icon, contentDescription = item.titleFa)
                                    },
                                    label = {
                                        Text(
                                            text = item.shortTitleFa,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag(item.testTag),
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = SkyTealPrimary,
                                        selectedTextColor = SkyTealPrimary,
                                        indicatorColor = SkyTealContainer,
                                        unselectedIconColor = TextTertiarySubtle,
                                        unselectedTextColor = TextTertiarySubtle
                                    )
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                        ProspectNavHost(
                            navController = navController,
                            viewModel = viewModel,
                            dashboardState = dashboardState,
                            playbackState = playbackState,
                            pronunciationResult = pronunciationResult,
                            chatMessages = chatMessages,
                            tutorStreamState = tutorStreamState,
                            tutorSelectedUnitId = tutorSelectedUnitId,
                            onSelectTutorUnit = { tutorSelectedUnitId = it },
                            onEnterBook = { subject -> quickSwitchBook(subject) },
                            isWideScreen = false,
                            isTv = false
                        )
                    }
                }
            }

            // Collapsible Overlay Menu Drawer (with Quick Book Switcher section inside Menus!)
            AnimatedVisibility(
                visible = isMenuDrawerOpen && isInBookWorkspace,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MidnightBg.copy(alpha = 0.72f))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { isMenuDrawerOpen = false }
                        )
                )
            }

            AnimatedVisibility(
                visible = isMenuDrawerOpen && isInBookWorkspace,
                enter = slideInHorizontally(initialOffsetX = { it }) + fadeIn(),
                exit = slideOutHorizontally(targetOffsetX = { it }) + fadeOut(),
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                CollapsibleNavigationMenu(
                    items = navItems,
                    currentRoute = currentRoute,
                    activeSubject = activeSubject,
                    xp = dashboardState.preferences.totalXp,
                    isTv = isTv,
                    onClose = { isMenuDrawerOpen = false },
                    onQuickSwitchBook = quickSwitchBook,
                    onOpenBookSelector = openBookSelector,
                    onSelectSection = navigateToSection
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BookWorkspaceTopBar(
    activeSubject: SubjectBook,
    xp: Int,
    isTv: Boolean,
    onOpenMenu: () -> Unit,
    onQuickToggleSubject: () -> Unit,
    onOpenBookSelector: () -> Unit
) {
    val accent = if (activeSubject == SubjectBook.ARABIC_8) AmberGoldSecondary else SkyTealPrimary
    Surface(
        color = DeepSlateSurface,
        shape = if (isTv) RoundedCornerShape(18.dp) else RoundedCornerShape(0.dp),
        tonalElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (!isTv) Modifier.windowInsetsPadding(WindowInsets.statusBars) else Modifier)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                TvFocusableCard(
                    onClick = onOpenMenu,
                    accentColor = accent,
                    containerColor = ElevatedCardSurface,
                    cornerRadius = 12.dp,
                    modifier = Modifier.testTag("open_menu_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "باز کردن منو",
                            tint = TextPrimaryLight,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "منو",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimaryLight,
                            maxLines = 1
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = activeSubject.titleFa,
                        style = MaterialTheme.typography.titleMedium,
                        color = accent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (isTv) {
                        Text(
                            text = activeSubject.subtitleFa,
                            style = MaterialTheme.typography.labelMedium,
                            color = TextTertiarySubtle,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isTv) {
                    TvFocusableCard(
                        onClick = onOpenBookSelector,
                        accentColor = TextSecondaryMuted,
                        containerColor = ElevatedCardSurface,
                        cornerRadius = 12.dp,
                        modifier = Modifier.testTag("topbar_book_selector")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Apps,
                                contentDescription = "انتخاب کتاب",
                                tint = TextSecondaryMuted,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "کتاب‌ها",
                                style = MaterialTheme.typography.labelMedium,
                                color = TextPrimaryLight,
                                maxLines = 1
                            )
                        }
                    }
                }

                TvFocusableCard(
                    onClick = onQuickToggleSubject,
                    accentColor = accent,
                    containerColor = if (activeSubject == SubjectBook.ARABIC_8) SkyTealContainer.copy(alpha = 0.72f) else AmberGoldContainer.copy(alpha = 0.72f),
                    cornerRadius = 12.dp,
                    modifier = Modifier.testTag("mobile_switch_subject")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SwapHoriz,
                            contentDescription = "انتقال سریع میان کتاب‌ها",
                            tint = if (activeSubject == SubjectBook.ARABIC_8) SkyTealPrimary else AmberGoldSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (activeSubject == SubjectBook.ARABIC_8) "برو به انگلیسی" else "برو به عربی",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextPrimaryLight,
                            maxLines = 1
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = ElevatedCardSurface
                ) {
                    Text(
                        text = "$xp XP",
                        style = MaterialTheme.typography.labelMedium,
                        color = AmberGoldSecondary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CollapsibleNavigationMenu(
    items: List<NavDestinationItem>,
    currentRoute: String,
    activeSubject: SubjectBook,
    xp: Int,
    isTv: Boolean,
    onClose: () -> Unit,
    onQuickSwitchBook: (SubjectBook) -> Unit,
    onOpenBookSelector: () -> Unit,
    onSelectSection: (NavDestinationItem) -> Unit
) {
    Surface(
        color = DeepSlateSurface,
        shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
        tonalElevation = 12.dp,
        modifier = Modifier
            .widthIn(min = 260.dp, max = 320.dp)
            .fillMaxHeight()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "منوی برنامه",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimaryLight
                    )
                    Text(
                        text = "${activeSubject.shortBadgeFa} • $xp XP",
                        style = MaterialTheme.typography.labelMedium,
                        color = AmberGoldSecondary
                    )
                }
                TvFocusableCard(
                    onClick = onClose,
                    accentColor = CoralError,
                    containerColor = ElevatedCardSurface,
                    cornerRadius = 10.dp,
                    modifier = Modifier.testTag("close_menu_button")
                ) {
                    Box(modifier = Modifier.padding(8.dp), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "بستن منو",
                            tint = TextPrimaryLight,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Dedicated Quick Book Switcher Section inside Menus (per user request!)
            Surface(
                color = ElevatedCardSurface,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SwapHoriz,
                            contentDescription = null,
                            tint = AmberGoldSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "انتقال سریع میان کتاب‌ها",
                            style = MaterialTheme.typography.titleMedium,
                            color = AmberGoldSecondary
                        )
                    }

                    SubjectBook.entries.forEach { book ->
                        val isCurrent = activeSubject == book
                        val bookAccent = if (book == SubjectBook.ARABIC_8) AmberGoldSecondary else SkyTealPrimary
                        val bg = when {
                            isCurrent && book == SubjectBook.ARABIC_8 -> AmberGoldContainer.copy(alpha = 0.72f)
                            isCurrent -> SkyTealContainer.copy(alpha = 0.78f)
                            else -> DeepSlateSurface
                        }
                        TvFocusableCard(
                            onClick = { onQuickSwitchBook(book) },
                            accentColor = bookAccent,
                            containerColor = bg,
                            cornerRadius = 12.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("menu_quick_switch_${book.name}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = if (book == SubjectBook.ARABIC_8) Icons.Default.AutoStories else Icons.Default.Translate,
                                        contentDescription = book.titleFa,
                                        tint = bookAccent,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = book.titleFa,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = TextPrimaryLight,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                if (isCurrent) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "فعال",
                                        tint = EmeraldMintTertiary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }

                    TvFocusableCard(
                        onClick = onOpenBookSelector,
                        accentColor = EmeraldMintTertiary,
                        containerColor = DeepSlateSurface,
                        cornerRadius = 12.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("menu_book_selector")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Apps,
                                contentDescription = null,
                                tint = EmeraldMintTertiary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "صفحه انتخاب کتاب‌ها",
                                style = MaterialTheme.typography.labelLarge,
                                color = EmeraldMintTertiary
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = SubtleOutline)

            Text(
                text = "بخش‌های آموزشی کتاب",
                style = MaterialTheme.typography.labelLarge,
                color = TextTertiarySubtle
            )

            items.forEach { item ->
                val selected = currentRoute.startsWith(item.routeBase)
                TvFocusableCard(
                    onClick = { onSelectSection(item) },
                    accentColor = SkyTealPrimary,
                    containerColor = if (selected) SkyTealContainer else ElevatedCardSurface.copy(alpha = 0.6f),
                    focusedContainerColor = SkyTealContainer.copy(alpha = 0.85f),
                    cornerRadius = 14.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("drawer_${item.testTag}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.titleFa,
                            tint = if (selected) SkyTealPrimary else TextSecondaryMuted,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = item.titleFa,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) TextPrimaryLight else TextSecondaryMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(MidnightBg.copy(alpha = 0.65f))
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isTv) "کنترل TV: جهت‌نما + OK • Back بستن منو" else "حالت دوگانه: موبایل + تلویزیون",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextTertiarySubtle,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun ProspectNavHost(
    navController: androidx.navigation.NavHostController,
    viewModel: TutorViewModel,
    dashboardState: com.example.ui.viewmodel.TutorDashboardState,
    playbackState: com.example.audio.PlaybackState,
    pronunciationResult: com.example.audio.PronunciationResult,
    chatMessages: List<com.example.ui.viewmodel.ChatMessage>,
    tutorStreamState: com.example.ai.TutorStreamState,
    tutorSelectedUnitId: Int,
    onSelectTutorUnit: (Int) -> Unit,
    onEnterBook: (SubjectBook) -> Unit,
    isWideScreen: Boolean,
    isTv: Boolean
) {
    val activeSubject = dashboardState.preferences.activeSubject

    NavHost(
        navController = navController,
        startDestination = AppRoutes.BOOK_SELECTOR,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(AppRoutes.BOOK_SELECTOR) {
            BookSelectorScreen(
                dashboardState = dashboardState,
                isTv = isTv,
                onSelectBook = onEnterBook
            )
        }

        composable(AppRoutes.HOME) {
            HomeScreen(
                dashboardState = dashboardState,
                isWideScreen = isWideScreen,
                onOpenUnit = { unitId, stage ->
                    navController.navigate(AppRoutes.lessonRoute(unitId, stage))
                },
                onOpenWeakWordsReview = {
                    navController.navigate(AppRoutes.dictionaryRoute(weakOnly = true))
                },
                onOpenAiTutor = {
                    navController.navigate(AppRoutes.tutorRoute(dashboardState.preferences.currentUnitId(), ""))
                }
            )
        }

        composable(
            route = AppRoutes.LESSON,
            arguments = listOf(
                navArgument("unitId") { type = NavType.IntType },
                navArgument("stageIndex") { type = NavType.IntType }
            )
        ) { backStack ->
            val unitId = backStack.arguments?.getInt("unitId") ?: 201
            val stageIndex = backStack.arguments?.getInt("stageIndex") ?: 0
            val unit = remember(unitId) { UnifiedCurriculumCatalog.unitById(unitId) }

            LessonDetailScreen(
                unit = unit,
                initialStage = stageIndex,
                dashboardState = dashboardState,
                playbackState = playbackState,
                isWideScreen = isWideScreen,
                onBack = { navController.popBackStack() },
                onStageChanged = { st -> viewModel.saveLastLocation(unitId, st) },
                onMarkStageDone = { st -> viewModel.markStageDone(unitId, st) },
                onPlayText = { txt, tag, lineIdx -> viewModel.speakText(txt, tag, lineIdx, isArabic = unit.isArabic) },
                onPlayConversation = { lines, start -> viewModel.playConversation(lines, start, isArabic = unit.isArabic) },
                onStopSpeech = { viewModel.stopSpeaking() },
                onSetSpeechRate = { viewModel.setSpeechRate(it) },
                onTogglePersian = { viewModel.setShowPersianTranslation(it) },
                onRecordGrammarMistake = { title, userAns, correct ->
                    viewModel.recordGrammarMistake(unitId, title, userAns, correct)
                },
                onRecordExercise = { ex, solved, hints, userAns ->
                    viewModel.recordExerciseResult(
                        exerciseId = ex.id,
                        lessonId = unitId,
                        solved = solved,
                        hintsUsed = hints,
                        userAnswer = userAns,
                        correctAnswer = ex.correctAnswer,
                        titleFa = ex.titleFa
                    )
                },
                onRecordQuiz = { score, total, mistakes ->
                    viewModel.recordQuizCompletion(unitId, score, total, mistakes)
                },
                onAskTutorAboutLesson = { prompt ->
                    onSelectTutorUnit(unit.id)
                    navController.navigate(AppRoutes.tutorRoute(unit.id, prompt))
                },
                onOpenNextUnit = { nextId ->
                    navController.navigate(AppRoutes.lessonRoute(nextId, 0)) {
                        popUpTo(AppRoutes.HOME)
                    }
                }
            )
        }

        composable(
            route = AppRoutes.DICTIONARY,
            arguments = listOf(
                navArgument("weakOnly") {
                    type = NavType.BoolType
                    defaultValue = false
                }
            )
        ) { backStack ->
            val weakOnly = backStack.arguments?.getBoolean("weakOnly") ?: false
            DictionaryScreen(
                dashboardState = dashboardState,
                initialWeakOnly = weakOnly,
                isWideScreen = isWideScreen,
                buildReviewQueue = { subj, filter -> viewModel.buildSmartReviewQueue(subj, filter) },
                onPlayWord = { txt, isArabic -> viewModel.speakText(txt, "dict_$txt", isArabic = isArabic) },
                onRecordWordReview = { word, isCorrect -> viewModel.recordWordReview(word, isCorrect) }
            )
        }

        composable(AppRoutes.PRONUNCIATION) {
            PronunciationLabScreen(
                activeSubject = activeSubject,
                playbackState = playbackState,
                pronunciationResult = pronunciationResult,
                isWideScreen = isWideScreen,
                isSpeechRecAvailable = viewModel.isSpeechRecognitionAvailable(),
                onPlayText = { txt, tag, idx, isArabic -> viewModel.speakText(txt, tag, idx, isArabic = isArabic) },
                onPlayConversation = { lines, start, isArabic -> viewModel.playConversation(lines, start, isArabic = isArabic) },
                onStopSpeech = { viewModel.stopSpeaking() },
                onSetSpeechRate = { viewModel.setSpeechRate(it) },
                onStartSpeakingPractice = { target, isArabic -> viewModel.startPronunciationPractice(target, isArabic = isArabic) },
                onClearSpeakingResult = { viewModel.clearPronunciationResult() }
            )
        }

        composable(
            route = AppRoutes.AI_TUTOR,
            arguments = listOf(
                navArgument("unitId") {
                    type = NavType.IntType
                    defaultValue = 201
                },
                navArgument("prompt") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { backStack ->
            val argUnitId = backStack.arguments?.getInt("unitId") ?: tutorSelectedUnitId
            val argPrompt = backStack.arguments?.getString("prompt")?.takeIf { it.isNotBlank() }
            val resolvedUnit = UnifiedCurriculumCatalog.unitById(
                if (UnifiedCurriculumCatalog.unitsFor(activeSubject).any { it.id == argUnitId }) argUnitId
                else tutorSelectedUnitId
            )

            AiTutorScreen(
                activeSubject = activeSubject,
                messages = chatMessages,
                streamState = tutorStreamState,
                selectedUnit = resolvedUnit,
                initialPrompt = argPrompt,
                isWideScreen = isWideScreen,
                onSelectUnit = { onSelectTutorUnit(it) },
                onSendPrompt = { q, u, offline -> viewModel.askTutor(q, u, offline) },
                onClearChat = { viewModel.clearChat(activeSubject) }
            )
        }

        composable(AppRoutes.PROGRESS) {
            ProgressReportScreen(
                dashboardState = dashboardState,
                isWideScreen = isWideScreen,
                onUpdateStudentName = { viewModel.setStudentName(it) },
                onOpenLesson = { unitId -> navController.navigate(AppRoutes.lessonRoute(unitId, 0)) },
                onPracticeWeakWords = { navController.navigate(AppRoutes.dictionaryRoute(weakOnly = true)) },
                onAskTutorWeakness = {
                    navController.navigate(
                        AppRoutes.tutorRoute(
                            dashboardState.preferences.currentUnitId(),
                            "نقاط ضعف من را تحلیل کن و تمرین جبرانی بده"
                        )
                    )
                },
                onResetAllProgress = { viewModel.clearAllProgress() }
            )
        }
    }
}
