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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.QuizUiState
import com.example.model.Subject
import com.example.model.formatClassLabel
import com.example.model.toLocalizedDigits
import com.example.ui.components.ErrorBannerCard
import com.example.ui.components.SubjectChipsRow
import com.example.ui.theme.ErrorContainerLight
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@Composable
fun QuizScreen(
    selectedClass: Int,
    selectedSubject: Subject,
    language: AppLanguage,
    topicInput: String,
    questionCount: Int,
    uiState: QuizUiState,
    onSelectSubject: (Subject) -> Unit,
    onTopicInputChange: (String) -> Unit,
    onSelectQuestionCount: (Int) -> Unit,
    onStartQuiz: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onAdvanceQuiz: () -> Unit,
    onResetQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (uiState is QuizUiState.Active || uiState is QuizUiState.Completed) {
        BackHandler(onBack = onResetQuiz)
    }

    when (uiState) {
        is QuizUiState.Setup -> QuizSetupView(
            selectedClass = selectedClass,
            selectedSubject = selectedSubject,
            language = language,
            topicInput = topicInput,
            questionCount = questionCount,
            onSelectSubject = onSelectSubject,
            onTopicInputChange = onTopicInputChange,
            onSelectQuestionCount = onSelectQuestionCount,
            onStartQuiz = onStartQuiz,
            modifier = modifier
        )

        is QuizUiState.Loading -> Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.padding(24.dp)
            ) {
                CircularProgressIndicator(
                    color = selectedSubject.accentColor,
                    strokeWidth = 4.dp
                )
                Text(
                    text = AppStrings.generatingQuiz.get(language),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "${formatClassLabel(selectedClass, language)} • ${selectedSubject.title.get(language)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        is QuizUiState.Error -> Box(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ErrorBannerCard(
                    message = uiState.message,
                    language = language,
                    onRetry = onStartQuiz
                )
                Button(
                    onClick = onResetQuiz,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("quiz_error_back_button")
                ) {
                    Text(AppStrings.back.get(language))
                }
            }
        }

        is QuizUiState.Active -> ActiveQuizView(
            state = uiState,
            language = language,
            onSelectOption = onSelectOption,
            onAdvanceQuiz = onAdvanceQuiz,
            modifier = modifier
        )

        is QuizUiState.Completed -> QuizCompletedView(
            state = uiState,
            language = language,
            onTakeAnother = onResetQuiz,
            modifier = modifier
        )
    }
}

@Composable
private fun QuizSetupView(
    selectedClass: Int,
    selectedSubject: Subject,
    language: AppLanguage,
    topicInput: String,
    questionCount: Int,
    onSelectSubject: (Subject) -> Unit,
    onTopicInputChange: (String) -> Unit,
    onSelectQuestionCount: (Int) -> Unit,
    onStartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = AppStrings.quizSetupTitle.get(language),
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                    Text(
                        text = AppStrings.quizSetupDesc.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Text(
                            text = "${formatClassLabel(selectedClass, language)} • ${selectedSubject.title.get(language)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = selectedSubject.accentColor,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = AppStrings.chooseSubject.get(language),
                    style = MaterialTheme.typography.titleMedium
                )
                SubjectChipsRow(
                    selectedSubject = selectedSubject,
                    language = language,
                    onSelectSubject = onSelectSubject
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = AppStrings.optionalTopicLabel.get(language),
                    style = MaterialTheme.typography.titleSmall
                )
                OutlinedTextField(
                    value = topicInput,
                    onValueChange = onTopicInputChange,
                    placeholder = { Text(AppStrings.optionalTopicHint.get(language)) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_topic_input")
                )
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = AppStrings.questionCountLabel.get(language),
                    style = MaterialTheme.typography.titleSmall
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf(5, 8).forEach { count ->
                        FilterChip(
                            selected = questionCount == count,
                            onClick = { onSelectQuestionCount(count) },
                            label = {
                                Text(
                                    text = "${count.toLocalizedDigits(language)} MCQ",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("quiz_count_$count")
                        )
                    }
                }
            }
        }

        item {
            Button(
                onClick = onStartQuiz,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 54.dp)
                    .testTag("start_quiz_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = AppStrings.startQuiz.get(language),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
private fun ActiveQuizView(
    state: QuizUiState.Active,
    language: AppLanguage,
    onSelectOption: (Int) -> Unit,
    onAdvanceQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val question = state.questions[state.currentIndex]
    val selected = state.selectedOptionIndex
    val isAnswered = selected != null
    val isLast = state.currentIndex == state.questions.lastIndex
    val optionLetters = if (language == AppLanguage.BENGALI) listOf("ক", "খ", "গ", "ঘ") else listOf("A", "B", "C", "D")

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${AppStrings.questionProgress.get(language)} ${(state.currentIndex + 1).toLocalizedDigits(language)} / ${state.questions.size.toLocalizedDigits(language)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = state.subject.accentColor
                    )
                    Text(
                        text = state.subject.shortTitle.get(language),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LinearProgressIndicator(
                    progress = { (state.currentIndex + 1f) / state.questions.size.toFloat() },
                    color = state.subject.accentColor,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape)
                )
            }
        }

        // Question Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, state.subject.accentColor.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(18.dp)
                )
            }
        }

        // 4 MCQ Options
        itemsIndexed(question.options) { idx, optionText ->
            val isCorrectOption = idx == question.correctIndex
            val isUserChoice = idx == selected

            val bgColor = when {
                !isAnswered -> MaterialTheme.colorScheme.surface
                isCorrectOption -> SuccessContainer
                isUserChoice && !isCorrectOption -> ErrorContainerLight
                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
            }
            val borderColor = when {
                !isAnswered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                isCorrectOption -> SuccessGreen
                isUserChoice && !isCorrectOption -> ErrorRed
                else -> Color.Transparent
            }
            val badgeBg = when {
                !isAnswered -> state.subject.accentColor.copy(alpha = 0.14f)
                isCorrectOption -> SuccessGreen
                isUserChoice && !isCorrectOption -> ErrorRed
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
            }
            val badgeTextColor = when {
                !isAnswered -> state.subject.accentColor
                isCorrectOption || isUserChoice -> Color.White
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            }

            Surface(
                onClick = { onSelectOption(idx) },
                enabled = !isAnswered,
                shape = RoundedCornerShape(18.dp),
                color = bgColor,
                border = BorderStroke(1.5.dp, borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .testTag("quiz_option_$idx")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(badgeBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = optionLetters.getOrElse(idx) { "${idx + 1}" },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = badgeTextColor
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    if (isAnswered && isCorrectOption) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Correct",
                            tint = SuccessGreen
                        )
                    } else if (isAnswered && isUserChoice && !isCorrectOption) {
                        Icon(
                            imageVector = Icons.Rounded.Cancel,
                            contentDescription = "Incorrect",
                            tint = ErrorRed
                        )
                    }
                }
            }
        }

        // Instant Feedback & Explanation Card
        if (isAnswered) {
            val gotItRight = selected == question.correctIndex
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (gotItRight) SuccessContainer else MaterialTheme.colorScheme.secondaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (gotItRight) {
                                AppStrings.correctFeedback.get(language)
                            } else {
                                AppStrings.incorrectFeedback.get(language)
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (gotItRight) SuccessGreen else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (gotItRight) Color(0xFF052E16) else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            item {
                Button(
                    onClick = onAdvanceQuiz,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("quiz_next_button")
                ) {
                    Text(
                        text = if (isLast) AppStrings.finishQuiz.get(language) else AppStrings.nextQuestion.get(language),
                        style = MaterialTheme.typography.titleSmall
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizCompletedView(
    state: QuizUiState.Completed,
    language: AppLanguage,
    onTakeAnother: () -> Unit,
    modifier: Modifier = Modifier
) {
    val total = state.questions.size.coerceAtLeast(1)
    val percent = ((state.score * 100f) / total).toInt()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = AppStrings.quizCompleteTitle.get(language),
                            tint = Color(0xFFFEF3C7),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    Text(
                        text = AppStrings.quizCompleteTitle.get(language),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "${state.score.toLocalizedDigits(language)} / ${total.toLocalizedDigits(language)} (${percent.toLocalizedDigits(language)}%)",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${formatClassLabel(state.classLevel, language)} • ${state.subject.title.get(language)}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = onTakeAnother,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("quiz_new_quiz_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(AppStrings.takeAnotherQuiz.get(language))
                    }
                }
            }
        }

        item {
            Text(
                text = AppStrings.reviewAnswers.get(language),
                style = MaterialTheme.typography.titleLarge
            )
        }

        itemsIndexed(state.questions) { idx, q ->
            val userAns = state.answers[idx]
            val correct = userAns == q.correctIndex
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, if (correct) SuccessGreen.copy(alpha = 0.45f) else ErrorRed.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = if (correct) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                            contentDescription = null,
                            tint = if (correct) SuccessGreen else ErrorRed,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${(idx + 1).toLocalizedDigits(language)}. ${q.question}",
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Text(
                        text = "${AppStrings.correctAnswerPrefix.get(language)} ${q.options.getOrElse(q.correctIndex) { "" }}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = SuccessGreen
                    )
                    Text(
                        text = q.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}
