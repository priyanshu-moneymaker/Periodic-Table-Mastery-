package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.AppSection
import com.example.data.model.LearningLevel
import com.example.data.model.TargetExam
import com.example.ui.components.TagPill
import com.example.ui.screens.*
import com.example.ui.theme.LocalPeriodicColors
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeriodicMasteryApp(viewModel: MainViewModel) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val elementProgress by viewModel.elementProgress.collectAsStateWithLifecycle()
    val mistakes by viewModel.mistakes.collectAsStateWithLifecycle()
    val quizSessions by viewModel.quizSessions.collectAsStateWithLifecycle()
    val unlockedAchievements by viewModel.unlockedAchievements.collectAsStateWithLifecycle()
    val blockTheoryRead by viewModel.blockTheoryRead.collectAsStateWithLifecycle()
    val currentSection by viewModel.currentSection.collectAsStateWithLifecycle()
    val selectedElementZ by viewModel.selectedElementZ.collectAsStateWithLifecycle()
    val compareElementZs by viewModel.compareElementZs.collectAsStateWithLifecycle()
    val showCompareSheet by viewModel.showCompareSheet.collectAsStateWithLifecycle()
    val activeQuiz by viewModel.activeQuiz.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val currentLevel = remember(profile.learningLevel) {
        LearningLevel.entries.firstOrNull { it.name == profile.learningLevel } ?: LearningLevel.BOARD
    }
    val currentExam = remember(profile.targetExam) {
        TargetExam.entries.firstOrNull { it.name == profile.targetExam } ?: TargetExam.JEE_MAIN
    }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage != null) {
            snackbarHostState.showSnackbar(snackbarMessage!!)
            viewModel.clearMessage()
        }
    }

    // 1. Active Quiz Overlay (takes highest priority, even right after onboarding diagnostic)
    if (activeQuiz != null) {
        ActiveQuizOverlay(
            state = activeQuiz!!,
            onToggleOption = viewModel::toggleOptionSelection,
            onUpdateNumeric = viewModel::updateNumericInput,
            onSubmitAnswer = viewModel::submitCurrentAnswer,
            onRevealSelfAssessment = viewModel::revealSelfAssessment,
            onSubmitSelfAssessment = viewModel::submitSelfAssessment,
            onDismissWrongPopup = viewModel::dismissWrongPopup,
            onNextQuestion = viewModel::nextQuestion,
            onExitQuiz = viewModel::exitQuiz,
            onApplySuggestedLevel = viewModel::switchLearningLevel
        )
        return
    }

    // 2. Onboarding Wizard on first launch
    if (!profile.onboardingCompleted) {
        OnboardingScreen(
            onComplete = { name, cls, exam, lvl, mode, board, startDiag ->
                viewModel.completeOnboarding(name, cls, exam, lvl, mode, board, startDiag)
            }
        )
        return
    }

    // 3. Fullscreen Element Comparison Overlay
    if (showCompareSheet) {
        ElementComparisonSheet(
            selectedZs = compareElementZs,
            onToggleElement = viewModel::toggleElementInComparison,
            onDismiss = viewModel::closeCompareSheet
        )
        return
    }

    // 4. Fullscreen Element Detail Overlay
    if (selectedElementZ != null) {
        ElementDetailScreen(
            atomicNumber = selectedElementZ!!,
            currentLevel = currentLevel,
            progress = elementProgress[selectedElementZ!!],
            onBack = viewModel::closeElementDetail,
            onToggleMastered = { viewModel.toggleElementMastered(selectedElementZ!!) },
            onCompareWithElement = { z ->
                viewModel.closeElementDetail()
                val second = if (z == 11) 17 else if (z == 13) 31 else (z + 1).coerceAtMost(118)
                viewModel.openCompareSheet(listOf(z, second))
            },
            onStartElementQuiz = { cfg ->
                viewModel.closeElementDetail()
                viewModel.startQuiz(cfg)
            }
        )
        return
    }

    // Custom navigation BackHandler for secondary screens
    BackHandler(enabled = currentSection != AppSection.HOME) {
        viewModel.navigateBack()
    }

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val sem = LocalPeriodicColors.current

    val primaryBottomNav = listOf(
        AppSection.HOME,
        AppSection.PERIODIC_TABLE,
        AppSection.ELEMENT_QUIZ,
        AppSection.BLOCK_LEARNING,
        AppSection.EXAM_PREP
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 700.dp

        val mainContent: @Composable (Modifier) -> Unit = { contentModifier ->
            Box(
                modifier = contentModifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(modifier = Modifier.fillMaxSize().widthIn(max = 980.dp)) {
                    when (currentSection) {
                        AppSection.HOME -> HomeDashboardScreen(
                            profile = profile,
                            currentLevel = currentLevel,
                            elementProgress = elementProgress,
                            mistakes = mistakes,
                            quizSessions = quizSessions,
                            onSwitchLevel = viewModel::switchLearningLevel,
                            onNavigate = viewModel::navigateTo,
                            onStartDailyChallenge = { viewModel.startDailyOrWeeklyChallenge(false) },
                            onStartDiagnostic = viewModel::startDiagnosticQuiz,
                            onStartSmartRevision = viewModel::startSmartRevisionQuiz
                        )
                        AppSection.LEARN -> LearnAndTrendsScreen(
                            currentLevel = currentLevel,
                            onSwitchLevel = viewModel::switchLearningLevel,
                            onOpenElement = viewModel::openElementDetail,
                            onOpenCompare = viewModel::openCompareSheet,
                            onStartLevelQuiz = viewModel::startQuiz
                        )
                        AppSection.PERIODIC_TABLE -> PeriodicTableScreen(
                            currentLevel = currentLevel,
                            progressMap = elementProgress,
                            compareElementZs = compareElementZs,
                            onSelectElement = viewModel::openElementDetail,
                            onToggleCompareElement = viewModel::toggleElementInComparison,
                            onOpenCompareSheet = { viewModel.openCompareSheet() }
                        )
                        AppSection.ELEMENT_QUIZ -> QuizCustomizerScreen(
                            currentLevel = currentLevel,
                            currentExam = currentExam,
                            onStartQuiz = viewModel::startQuiz
                        )
                        AppSection.BLOCK_LEARNING -> BlockLearningScreen(
                            currentLevel = currentLevel,
                            elementProgress = elementProgress,
                            quizSessions = quizSessions,
                            completedSections = blockTheoryRead,
                            onSelectElement = viewModel::openElementDetail,
                            onMarkSectionCompleted = viewModel::markBlockSectionCompleted,
                            onStartQuiz = viewModel::startQuiz
                        )
                        AppSection.EXAM_PREP -> ExamPrepScreen(
                            boardCurriculum = profile.boardCurriculum,
                            onStartQuiz = viewModel::startQuiz,
                            onStartDiagnostic = viewModel::startDiagnosticQuiz
                        )
                        AppSection.FLASHCARDS -> FlashcardsScreen(
                            elementProgress = elementProgress,
                            onMarkStatus = viewModel::markFlashcard
                        )
                        AppSection.CHALLENGE_ARENA -> ChallengeArenaScreen(
                            profile = profile,
                            currentLevel = currentLevel,
                            unlockedAchievementIds = unlockedAchievements,
                            onStartDailyOrWeekly = viewModel::startDailyOrWeeklyChallenge,
                            onStartQuiz = viewModel::startQuiz,
                            onStartBossBattle = viewModel::startBossBattle
                        )
                        AppSection.REVISION_NOTEBOOK -> RevisionNotebookScreen(
                            mistakes = mistakes,
                            elementProgress = elementProgress,
                            onAdvanceSpacedRepetition = viewModel::advanceSpacedRepetition,
                            onMarkMastered = viewModel::markMistakeMastered,
                            onDeleteMistake = viewModel::deleteMistake,
                            onOpenElement = viewModel::openElementDetail,
                            onStartSmartRevisionQuiz = viewModel::startSmartRevisionQuiz
                        )
                        AppSection.ANALYTICS -> AnalyticsScreen(
                            profile = profile,
                            elementProgress = elementProgress,
                            mistakes = mistakes,
                            quizSessions = quizSessions
                        )
                        AppSection.SETTINGS -> SettingsScreen(
                            profile = profile,
                            onToggleDarkMode = viewModel::updateThemeDarkMode,
                            onSaveProfile = viewModel::updateProfileSettings,
                            onExportJson = viewModel::exportProgressJson,
                            onImportJson = viewModel::importProgressJson,
                            onResetProgress = viewModel::resetAllProgress
                        )
                    }
                }
            }
        }

        if (isWideScreen) {
            // Tablet / Foldable Canonical NavigationRail Layout (All 11 Sections Visible)
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = WindowInsets.safeDrawing
            ) { padding ->
                Row(modifier = Modifier.fillMaxSize().padding(padding)) {
                    NavigationRail(
                        modifier = Modifier.verticalScroll(rememberScrollState())
                    ) {
                        AppSection.entries.forEach { section ->
                            NavigationRailItem(
                                selected = currentSection == section,
                                onClick = { viewModel.navigateTo(section) },
                                icon = { Icon(sectionIcon(section), contentDescription = section.label) },
                                label = { Text(section.shortLabel, maxLines = 1) },
                                modifier = Modifier.testTag("rail_${section.name}")
                            )
                        }
                    }
                    VerticalDivider()
                    mainContent(Modifier.weight(1f))
                }
            }
        } else {
            // Mobile Adaptive Layout: Drawer (All 11 Sections) + TopBar + Bottom NavigationBar
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 12.dp, vertical = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                            Text(
                                text = stringResource(R.string.offline_ready_badge),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            AppSection.entries.forEach { section ->
                                NavigationDrawerItem(
                                    label = { Text(section.label) },
                                    selected = currentSection == section,
                                    onClick = {
                                        viewModel.navigateTo(section)
                                        scope.launch { drawerState.close() }
                                    },
                                    icon = { Icon(sectionIcon(section), contentDescription = section.label) },
                                    modifier = Modifier.testTag("drawer_${section.name}")
                                )
                            }
                        }
                    }
                }
            ) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = if (currentSection == AppSection.HOME) "Periodic Table Mastery" else currentSection.label,
                                    style = MaterialTheme.typography.titleLarge,
                                    maxLines = 1
                                )
                            },
                            navigationIcon = {
                                IconButton(
                                    onClick = { scope.launch { drawerState.open() } },
                                    modifier = Modifier.testTag("open_drawer_btn")
                                ) {
                                    Icon(Icons.Filled.Menu, contentDescription = "Open all 11 navigation sections")
                                }
                            },
                            actions = {
                                TagPill("${profile.xp} XP", sem.xpGold)
                                IconButton(
                                    onClick = { viewModel.updateThemeDarkMode(!profile.darkMode) },
                                    modifier = Modifier.testTag("topbar_theme_toggle")
                                ) {
                                    Icon(
                                        imageVector = if (profile.darkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                        contentDescription = "Toggle Dark or Light Mode"
                                    )
                                }
                            }
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            primaryBottomNav.forEach { section ->
                                NavigationBarItem(
                                    selected = currentSection == section,
                                    onClick = { viewModel.navigateTo(section) },
                                    icon = { Icon(sectionIcon(section), contentDescription = section.label) },
                                    label = { Text(section.shortLabel, maxLines = 1) },
                                    modifier = Modifier.testTag("bottom_nav_${section.name}")
                                )
                            }
                        }
                    },
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { padding ->
                    mainContent(Modifier.padding(padding))
                }
            }
        }
    }
}

private fun sectionIcon(section: AppSection): ImageVector = when (section) {
    AppSection.HOME -> Icons.Filled.Home
    AppSection.LEARN -> Icons.Filled.AutoGraph
    AppSection.PERIODIC_TABLE -> Icons.Filled.Apps
    AppSection.ELEMENT_QUIZ -> Icons.Filled.Quiz
    AppSection.BLOCK_LEARNING -> Icons.Filled.ViewModule
    AppSection.EXAM_PREP -> Icons.Filled.School
    AppSection.FLASHCARDS -> Icons.Filled.Style
    AppSection.CHALLENGE_ARENA -> Icons.Filled.EmojiEvents
    AppSection.REVISION_NOTEBOOK -> Icons.Filled.BookmarkAdded
    AppSection.ANALYTICS -> Icons.Filled.Insights
    AppSection.SETTINGS -> Icons.Filled.Settings
}
