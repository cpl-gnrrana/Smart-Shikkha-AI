package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.QuizRecordEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.MainTab
import com.example.model.Subject
import com.example.model.formatClassLabel
import com.example.model.toLocalizedDigits
import com.example.ui.components.ClassSelectorRow
import com.example.ui.components.SectionHeader

@Composable
fun DashboardScreen(
    selectedClass: Int,
    language: AppLanguage,
    quizRecords: List<QuizRecordEntity>,
    completedLessons: List<CompletedLessonEntity>,
    mathSolvedCount: Int,
    onSelectClass: (Int) -> Unit,
    onOpenSubject: (Subject) -> Unit,
    onOpenTab: (MainTab) -> Unit,
    onOpenMathSolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val avgScorePercent = if (quizRecords.isEmpty()) 0 else {
        val totalRight = quizRecords.sumOf { it.score }
        val totalQ = quizRecords.sumOf { it.totalQuestions }.coerceAtLeast(1)
        ((totalRight * 100f) / totalQ).toInt()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Hero Banner Card with sunlit classroom artwork
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_classroom),
                        contentDescription = AppStrings.welcomeTitle.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(188.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(188.dp)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xE6042F2E),
                                        Color(0xB30F766E),
                                        Color(0x400F766E)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = Color(0xFFFEF3C7),
                            shape = CircleShape
                        ) {
                            Text(
                                text = formatClassLabel(selectedClass, language),
                                style = MaterialTheme.typography.labelLarge,
                                color = Color(0xFF451A03),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = AppStrings.welcomeTitle.get(language),
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = AppStrings.welcomeSubtitle.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f),
                            maxLines = 3
                        )
                    }
                }
            }
        }

        // Compact Learning Summary Strip
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MiniStatPill(
                    label = AppStrings.statLessons.get(language),
                    value = completedLessons.size.toLocalizedDigits(language),
                    icon = Icons.Rounded.CheckCircle,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f),
                    onClick = { onOpenTab(MainTab.PROGRESS) }
                )
                MiniStatPill(
                    label = AppStrings.statQuizzes.get(language),
                    value = quizRecords.size.toLocalizedDigits(language),
                    icon = Icons.Rounded.EmojiEvents,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f),
                    onClick = { onOpenTab(MainTab.PROGRESS) }
                )
                MiniStatPill(
                    label = AppStrings.statAvgScore.get(language),
                    value = "${avgScorePercent.toLocalizedDigits(language)}%",
                    icon = Icons.Rounded.TrendingUp,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.weight(1f),
                    onClick = { onOpenTab(MainTab.PROGRESS) }
                )
            }
        }

        // Class 1 to 10 Selector
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = AppStrings.selectYourClass.get(language),
                    trailing = formatClassLabel(selectedClass, language)
                )
                ClassSelectorRow(
                    selectedClass = selectedClass,
                    language = language,
                    onSelectClass = onSelectClass
                )
            }
        }

        // Quick Tools 2x2 Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = AppStrings.quickTools.get(language))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickToolCard(
                        title = AppStrings.navTeacher.get(language),
                        subtitle = AppStrings.toolTeacherDesc.get(language),
                        icon = Icons.Rounded.Psychology,
                        accent = MaterialTheme.colorScheme.primary,
                        tag = "dashboard_open_teacher",
                        onClick = { onOpenTab(MainTab.AI_TEACHER) },
                        modifier = Modifier.weight(1f)
                    )
                    QuickToolCard(
                        title = AppStrings.navQuiz.get(language),
                        subtitle = AppStrings.toolQuizDesc.get(language),
                        icon = Icons.Rounded.Quiz,
                        accent = MaterialTheme.colorScheme.tertiary,
                        tag = "dashboard_open_quiz",
                        onClick = { onOpenTab(MainTab.QUIZ) },
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickToolCard(
                        title = AppStrings.toolMathTitle.get(language),
                        subtitle = AppStrings.toolMathDesc.get(language),
                        icon = Icons.Rounded.Calculate,
                        accent = MaterialTheme.colorScheme.secondary,
                        tag = "dashboard_open_math",
                        onClick = onOpenMathSolver,
                        modifier = Modifier.weight(1f)
                    )
                    QuickToolCard(
                        title = AppStrings.toolLessonsTitle.get(language),
                        subtitle = AppStrings.toolLessonsDesc.get(language),
                        icon = Icons.Rounded.AutoStories,
                        accent = Color(0xFF3730A3),
                        tag = "dashboard_open_lessons",
                        onClick = { onOpenTab(MainTab.LEARN) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // All 7 Subjects
        item {
            SectionHeader(
                title = AppStrings.chooseSubject.get(language),
                trailing = "${Subject.entries.size.toLocalizedDigits(language)}"
            )
        }

        items(Subject.entries.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { subject ->
                    val doneCount = completedLessons.count { it.subjectId == subject.id }
                    SubjectDashboardCard(
                        subject = subject,
                        language = language,
                        doneCount = doneCount,
                        onClick = { onOpenSubject(subject) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        // Recent Activity Preview
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(title = AppStrings.recentActivity.get(language))
                if (quizRecords.isEmpty() && completedLessons.isEmpty() && mathSolvedCount == 0) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = AppStrings.noActivityYet.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    quizRecords.take(3).forEach { record ->
                        val subj = Subject.fromId(record.subjectId)
                        Surface(
                            onClick = { onOpenTab(MainTab.PROGRESS) },
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(subj.accentColor.copy(alpha = 0.14f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = subj.icon,
                                        contentDescription = null,
                                        tint = subj.accentColor,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${subj.shortTitle.get(language)} • ${record.topicLabel}",
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = formatClassLabel(record.classLevel, language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = "${record.score.toLocalizedDigits(language)}/${record.totalQuestions.toLocalizedDigits(language)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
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
private fun MiniStatPill(
    label: String,
    value: String,
    icon: ImageVector,
    tint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = modifier.heightIn(min = 68.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickToolCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = accent.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
        modifier = modifier
            .heightIn(min = 96.dp)
            .testTag(tag)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accent),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SubjectDashboardCard(
    subject: Subject,
    language: AppLanguage,
    doneCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, subject.accentColor.copy(alpha = 0.25f)),
        tonalElevation = 1.dp,
        modifier = modifier
            .heightIn(min = 122.dp)
            .testTag("dashboard_subject_${subject.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(subject.accentColor.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = subject.icon,
                        contentDescription = subject.title.get(language),
                        tint = subject.accentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = subject.accentColor.copy(alpha = 0.7f),
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = subject.title.get(language),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = if (doneCount > 0) {
                    "${doneCount.toLocalizedDigits(language)} ${AppStrings.completedBadge.get(language)}"
                } else {
                    subject.tagline.get(language)
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (doneCount > 0) subject.accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
