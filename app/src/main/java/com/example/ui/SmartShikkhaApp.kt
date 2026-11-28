package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.MainTab
import com.example.ui.components.ClassSelectorRow
import com.example.ui.components.SmartShikkhaTopBar
import com.example.ui.screens.AiTeacherScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LearnAndMathScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.viewmodel.SmartShikkhaViewModel

private data class NavDestination(
    val tab: MainTab,
    val label: (AppLanguage) -> String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

private val mainDestinations = listOf(
    NavDestination(MainTab.DASHBOARD, { AppStrings.navHome.get(it) }, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    NavDestination(MainTab.AI_TEACHER, { AppStrings.navTeacher.get(it) }, Icons.Rounded.Psychology, Icons.Outlined.Psychology, "nav_teacher"),
    NavDestination(MainTab.LEARN, { AppStrings.navLearn.get(it) }, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories, "nav_learn"),
    NavDestination(MainTab.QUIZ, { AppStrings.navQuiz.get(it) }, Icons.Rounded.Quiz, Icons.Outlined.Quiz, "nav_quiz"),
    NavDestination(MainTab.PROGRESS, { AppStrings.navProgress.get(it) }, Icons.Rounded.BarChart, Icons.Outlined.BarChart, "nav_progress")
)

@Composable
fun SmartShikkhaApp(
    viewModel: SmartShikkhaViewModel
) {
    val selectedClass by viewModel.selectedClass.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val selectedSubject by viewModel.selectedSubject.collectAsStateWithLifecycle()
    val learnSubSection by viewModel.learnSubSection.collectAsStateWithLifecycle()

    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isTeacherStreaming by viewModel.isTeacherStreaming.collectAsStateWithLifecycle()
    val teacherError by viewModel.teacherError.collectAsStateWithLifecycle()

    val quizUiState by viewModel.quizUiState.collectAsStateWithLifecycle()
    val quizTopicInput by viewModel.quizTopicInput.collectAsStateWithLifecycle()
    val quizQuestionCount by viewModel.quizQuestionCount.collectAsStateWithLifecycle()

    val mathProblemInput by viewModel.mathProblemInput.collectAsStateWithLifecycle()
    val mathSolverUiState by viewModel.mathSolverUiState.collectAsStateWithLifecycle()

    val activeLessonTopic by viewModel.activeLessonTopic.collectAsStateWithLifecycle()
    val lessonStudyUiState by viewModel.lessonStudyUiState.collectAsStateWithLifecycle()

    val quizRecords by viewModel.quizRecords.collectAsStateWithLifecycle()
    val completedLessons by viewModel.completedLessons.collectAsStateWithLifecycle()
    val mathSolvedRecords by viewModel.mathSolvedRecords.collectAsStateWithLifecycle()

    val completedTopicIds = remember(completedLessons) {
        completedLessons.map { it.topicId }.toSet()
    }

    var showClassPickerDialog by remember { mutableStateOf(false) }

    if (activeTab != MainTab.DASHBOARD && activeLessonTopic == null) {
        BackHandler {
            viewModel.selectTab(MainTab.DASHBOARD)
        }
    }

    if (showClassPickerDialog) {
        AlertDialog(
            onDismissRequest = { showClassPickerDialog = false },
            title = { Text(AppStrings.selectYourClass.get(language)) },
            text = {
                ClassSelectorRow(
                    selectedClass = selectedClass,
                    language = language,
                    onSelectClass = { grade ->
                        viewModel.selectClass(grade)
                        showClassPickerDialog = false
                    }
                )
            },
            confirmButton = {
                TextButton(onClick = { showClassPickerDialog = false }) {
                    Text(AppStrings.cancel.get(language))
                }
            }
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 680.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                SmartShikkhaTopBar(
                    selectedClass = selectedClass,
                    language = language,
                    onToggleLanguage = viewModel::toggleLanguage,
                    onClassChipClick = { showClassPickerDialog = true },
                    modifier = Modifier.statusBarsPadding()
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        mainDestinations.forEach { dest ->
                            val isSelected = activeTab == dest.tab
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label(language)
                                    )
                                },
                                label = {
                                    Text(
                                        text = dest.label(language),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag(dest.tag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 12.dp)
                        ) {
                            mainDestinations.forEach { dest ->
                                val isSelected = activeTab == dest.tab
                                NavigationRailItem(
                                    selected = isSelected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (isSelected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label(language)
                                        )
                                    },
                                    label = { Text(dest.label(language)) },
                                    modifier = Modifier.testTag(dest.tag)
                                )
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                            .fillMaxHeight()
                    ) {
                        when (activeTab) {
                            MainTab.DASHBOARD -> DashboardScreen(
                                selectedClass = selectedClass,
                                language = language,
                                quizRecords = quizRecords,
                                completedLessons = completedLessons,
                                mathSolvedCount = mathSolvedRecords.size,
                                onSelectClass = viewModel::selectClass,
                                onOpenSubject = viewModel::openSubjectInLessons,
                                onOpenTab = viewModel::selectTab,
                                onOpenMathSolver = viewModel::openMathSolver
                            )

                            MainTab.AI_TEACHER -> AiTeacherScreen(
                                selectedClass = selectedClass,
                                selectedSubject = selectedSubject,
                                language = language,
                                messages = chatMessages,
                                isStreaming = isTeacherStreaming,
                                errorMessage = teacherError,
                                onSelectSubject = viewModel::selectSubject,
                                onAskQuestion = viewModel::askAiTeacher,
                                onClearChat = viewModel::clearTeacherChat
                            )

                            MainTab.LEARN -> LearnAndMathScreen(
                                selectedClass = selectedClass,
                                selectedSubject = selectedSubject,
                                language = language,
                                subSection = learnSubSection,
                                completedTopicIds = completedTopicIds,
                                activeLessonTopic = activeLessonTopic,
                                lessonStudyUiState = lessonStudyUiState,
                                mathProblemInput = mathProblemInput,
                                mathSolverUiState = mathSolverUiState,
                                onSelectSubSection = viewModel::selectLearnSubSection,
                                onSelectSubject = viewModel::selectSubject,
                                onOpenLessonTopic = viewModel::openLessonTopic,
                                onCloseLessonTopic = viewModel::closeLessonTopic,
                                onSelectLessonMode = viewModel::loadLessonStudyContent,
                                onToggleLessonCompleted = viewModel::toggleLessonCompleted,
                                onAskTeacherAboutTopic = viewModel::askTeacherAboutTopic,
                                onMathInputChange = viewModel::updateMathProblemInput,
                                onSolveMath = viewModel::solveMathProblem
                            )

                            MainTab.QUIZ -> QuizScreen(
                                selectedClass = selectedClass,
                                selectedSubject = selectedSubject,
                                language = language,
                                topicInput = quizTopicInput,
                                questionCount = quizQuestionCount,
                                uiState = quizUiState,
                                onSelectSubject = viewModel::selectSubject,
                                onTopicInputChange = viewModel::updateQuizTopicInput,
                                onSelectQuestionCount = viewModel::updateQuizQuestionCount,
                                onStartQuiz = viewModel::startQuiz,
                                onSelectOption = viewModel::selectQuizOption,
                                onAdvanceQuiz = viewModel::advanceQuiz,
                                onResetQuiz = viewModel::resetQuizToSetup
                            )

                            MainTab.PROGRESS -> ProgressScreen(
                                selectedClass = selectedClass,
                                language = language,
                                quizRecords = quizRecords,
                                completedLessons = completedLessons,
                                mathSolvedCount = mathSolvedRecords.size,
                                onResetProgress = viewModel::resetLocalProgress
                            )
                        }
                    }
                }
            }
        }
    }
}
