package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumCatalog
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.LearnSubSection
import com.example.model.LessonStudyMode
import com.example.model.LessonStudyUiState
import com.example.model.LessonTopic
import com.example.model.MathSolution
import com.example.model.MathSolverUiState
import com.example.model.Subject
import com.example.model.formatClassLabel
import com.example.model.toLocalizedDigits
import com.example.ui.components.ErrorBannerCard
import com.example.ui.components.FormattedAiText
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectChipsRow
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@Composable
fun LearnAndMathScreen(
    selectedClass: Int,
    selectedSubject: Subject,
    language: AppLanguage,
    subSection: LearnSubSection,
    completedTopicIds: Set<String>,
    activeLessonTopic: LessonTopic?,
    lessonStudyUiState: LessonStudyUiState,
    mathProblemInput: String,
    mathSolverUiState: MathSolverUiState,
    onSelectSubSection: (LearnSubSection) -> Unit,
    onSelectSubject: (Subject) -> Unit,
    onOpenLessonTopic: (LessonTopic) -> Unit,
    onCloseLessonTopic: () -> Unit,
    onSelectLessonMode: (LessonTopic, LessonStudyMode) -> Unit,
    onToggleLessonCompleted: (LessonTopic) -> Unit,
    onAskTeacherAboutTopic: (LessonTopic) -> Unit,
    onMathInputChange: (String) -> Unit,
    onSolveMath: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    if (activeLessonTopic != null) {
        BackHandler(onBack = onCloseLessonTopic)
        LessonStudyDetailView(
            topic = activeLessonTopic,
            selectedClass = selectedClass,
            language = language,
            isCompleted = completedTopicIds.contains(activeLessonTopic.id),
            uiState = lessonStudyUiState,
            onBack = onCloseLessonTopic,
            onSelectMode = { mode -> onSelectLessonMode(activeLessonTopic, mode) },
            onToggleCompleted = { onToggleLessonCompleted(activeLessonTopic) },
            onAskTeacher = { onAskTeacherAboutTopic(activeLessonTopic) },
            modifier = modifier
        )
        return
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Sub-section Switcher: Lessons vs Math Solver
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SubSectionPill(
                title = AppStrings.tabLessons.get(language),
                icon = Icons.Rounded.AutoStories,
                selected = subSection == LearnSubSection.LESSONS,
                tag = "learn_tab_lessons",
                onClick = { onSelectSubSection(LearnSubSection.LESSONS) },
                modifier = Modifier.weight(1f)
            )
            SubSectionPill(
                title = AppStrings.tabMathSolver.get(language),
                icon = Icons.Rounded.Calculate,
                selected = subSection == LearnSubSection.MATH_SOLVER,
                tag = "learn_tab_math_solver",
                onClick = { onSelectSubSection(LearnSubSection.MATH_SOLVER) },
                modifier = Modifier.weight(1f)
            )
        }

        if (subSection == LearnSubSection.LESSONS) {
            LessonsBrowserView(
                selectedClass = selectedClass,
                selectedSubject = selectedSubject,
                language = language,
                completedTopicIds = completedTopicIds,
                onSelectSubject = onSelectSubject,
                onOpenTopic = onOpenLessonTopic,
                onToggleCompleted = onToggleLessonCompleted
            )
        } else {
            MathSolverView(
                selectedClass = selectedClass,
                language = language,
                problemInput = mathProblemInput,
                uiState = mathSolverUiState,
                onInputChange = onMathInputChange,
                onSolve = onSolveMath
            )
        }
    }
}

@Composable
private fun SubSectionPill(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        ),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.White else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun LessonsBrowserView(
    selectedClass: Int,
    selectedSubject: Subject,
    language: AppLanguage,
    completedTopicIds: Set<String>,
    onSelectSubject: (Subject) -> Unit,
    onOpenTopic: (LessonTopic) -> Unit,
    onToggleCompleted: (LessonTopic) -> Unit
) {
    val topics = remember(selectedClass, selectedSubject) {
        CurriculumCatalog.topicsFor(selectedClass, selectedSubject)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SubjectChipsRow(
                selectedSubject = selectedSubject,
                language = language,
                onSelectSubject = onSelectSubject
            )
        }

        item {
            SectionHeader(
                title = "${selectedSubject.title.get(language)} • ${formatClassLabel(selectedClass, language)}"
            )
        }

        item {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = AppStrings.curriculumNote.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        items(topics, key = { it.id }) { topic ->
            val isDone = completedTopicIds.contains(topic.id)
            Card(
                onClick = { onOpenTopic(topic) },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isDone) SuccessGreen.copy(alpha = 0.45f) else selectedSubject.accentColor.copy(alpha = 0.25f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_topic_${topic.id}")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = topic.title.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = topic.summary.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(
                            onClick = { onToggleCompleted(topic) },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("toggle_lesson_done_${topic.id}")
                        ) {
                            Icon(
                                imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = if (isDone) AppStrings.markedCompleted.get(language) else AppStrings.markComplete.get(language),
                                tint = if (isDone) SuccessGreen else MaterialTheme.colorScheme.outline
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${topic.estimatedMinutes.toLocalizedDigits(language)} ${AppStrings.minutesShort.get(language)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = selectedSubject.accentColor.copy(alpha = 0.14f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    tint = selectedSubject.accentColor,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = AppStrings.modeExplanation.get(language),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = selectedSubject.accentColor
                                )
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun LessonStudyDetailView(
    topic: LessonTopic,
    selectedClass: Int,
    language: AppLanguage,
    isCompleted: Boolean,
    uiState: LessonStudyUiState,
    onBack: () -> Unit,
    onSelectMode: (LessonStudyMode) -> Unit,
    onToggleCompleted: () -> Unit,
    onAskTeacher: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeMode = when (uiState) {
        is LessonStudyUiState.Streaming -> uiState.mode
        is LessonStudyUiState.Success -> uiState.mode
        is LessonStudyUiState.Error -> uiState.mode
        else -> LessonStudyMode.EXPLANATION
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("lesson_detail_back")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = AppStrings.back.get(language)
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = topic.title.get(language),
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "${topic.subject.shortTitle.get(language)} • ${formatClassLabel(selectedClass, language)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = topic.subject.accentColor
                    )
                }
            }
        }

        // Mode Chips: Explanation / Revision Notes / Practice Questions
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = activeMode == LessonStudyMode.EXPLANATION,
                    onClick = { onSelectMode(LessonStudyMode.EXPLANATION) },
                    label = { Text(AppStrings.modeExplanation.get(language)) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("lesson_mode_explanation")
                )
                FilterChip(
                    selected = activeMode == LessonStudyMode.REVISION,
                    onClick = { onSelectMode(LessonStudyMode.REVISION) },
                    label = { Text(AppStrings.modeRevision.get(language)) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("lesson_mode_revision")
                )
                FilterChip(
                    selected = activeMode == LessonStudyMode.PRACTICE,
                    onClick = { onSelectMode(LessonStudyMode.PRACTICE) },
                    label = { Text(AppStrings.modePractice.get(language)) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("lesson_mode_practice")
                )
            }
        }

        item {
            when (uiState) {
                is LessonStudyUiState.Idle, is LessonStudyUiState.Loading -> {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = topic.subject.accentColor)
                            Text(
                                text = AppStrings.generatingStudyGuide.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                is LessonStudyUiState.Streaming -> {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            FormattedAiText(text = uiState.text)
                            Spacer(modifier = Modifier.height(10.dp))
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp
                            )
                        }
                    }
                }
                is LessonStudyUiState.Success -> {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            FormattedAiText(text = uiState.text)
                        }
                    }
                }
                is LessonStudyUiState.Error -> {
                    ErrorBannerCard(
                        message = uiState.message,
                        language = language,
                        onRetry = { onSelectMode(uiState.mode) }
                    )
                }
            }
        }

        // Action Buttons: Mark Completed & Ask AI Teacher
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onToggleCompleted,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .testTag("lesson_detail_mark_completed")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isCompleted) {
                            AppStrings.markedCompleted.get(language)
                        } else {
                            AppStrings.markComplete.get(language)
                        }
                    )
                }

                OutlinedButton(
                    onClick = onAskTeacher,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .testTag("lesson_detail_ask_teacher")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Psychology,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = AppStrings.askTeacherAboutThis.get(language))
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun MathSolverView(
    selectedClass: Int,
    language: AppLanguage,
    problemInput: String,
    uiState: MathSolverUiState,
    onInputChange: (String) -> Unit,
    onSolve: (String?) -> Unit
) {
    val sampleProblems = remember(selectedClass, language) {
        CurriculumCatalog.sampleMathProblems(selectedClass, language)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Functions,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = AppStrings.mathHeroTitle.get(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    Text(
                        text = AppStrings.mathHeroDesc.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = problemInput,
                onValueChange = onInputChange,
                placeholder = { Text(AppStrings.mathInputPlaceholder.get(language)) },
                shape = RoundedCornerShape(18.dp),
                minLines = 3,
                maxLines = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("math_solver_input")
            )
        }

        item {
            Button(
                onClick = { onSolve(null) },
                enabled = problemInput.isNotBlank() && uiState !is MathSolverUiState.Loading,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("math_solver_submit")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Calculate,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = AppStrings.solveNow.get(language),
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }

        // Sample Problems for current class
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = AppStrings.sampleProblems.get(language),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                sampleProblems.forEachIndexed { idx, sample ->
                    Surface(
                        onClick = { onSolve(sample) },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("math_sample_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = sample,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        // Solution Area
        when (uiState) {
            is MathSolverUiState.Idle -> Unit
            is MathSolverUiState.Loading -> {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator()
                            Text(
                                text = AppStrings.solvingMath.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            is MathSolverUiState.Error -> {
                item {
                    ErrorBannerCard(
                        message = uiState.message,
                        language = language,
                        onRetry = { onSolve(null) }
                    )
                }
            }
            is MathSolverUiState.Success -> {
                item {
                    MathSolutionCard(
                        solution = uiState.solution,
                        language = language,
                        onTryPractice = { onSolve(uiState.solution.practiceProblem) }
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun MathSolutionCard(
    solution: MathSolution,
    language: AppLanguage,
    onTryPractice: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Final Answer Banner
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SuccessContainer),
            border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = AppStrings.finalAnswer.get(language),
                    style = MaterialTheme.typography.labelLarge,
                    color = SuccessGreen
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = solution.finalAnswer,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF052E16)
                )
            }
        }

        // Formula & Method Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = AppStrings.formulaAndMethod.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = solution.formulaExplanation,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Step-by-Step Numbered Cards
        Text(
            text = AppStrings.stepByStepTitle.get(language),
            style = MaterialTheme.typography.titleLarge
        )
        solution.steps.forEachIndexed { index, stepText ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (index + 1).toLocalizedDigits(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stepText,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Helpful Tip + Try Practice Problem
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.TipsAndUpdates,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = AppStrings.helpfulTip.get(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Text(
                    text = solution.helpfulTip,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${AppStrings.tryYourself.get(language)}: ${solution.practiceProblem}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                OutlinedButton(
                    onClick = onTryPractice,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("math_solve_practice_button")
                ) {
                    Text(text = AppStrings.solveNow.get(language))
                }
            }
        }
    }
}
