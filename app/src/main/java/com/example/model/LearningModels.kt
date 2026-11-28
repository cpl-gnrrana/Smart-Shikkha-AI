package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.SubjectBanglaColor
import com.example.ui.theme.SubjectBgsColor
import com.example.ui.theme.SubjectEnglishColor
import com.example.ui.theme.SubjectIctColor
import com.example.ui.theme.SubjectMathColor
import com.example.ui.theme.SubjectMoralColor
import com.example.ui.theme.SubjectScienceColor

enum class AppLanguage(val code: String) {
    ENGLISH("en"),
    BENGALI("bn");

    fun toggle(): AppLanguage = if (this == ENGLISH) BENGALI else ENGLISH
}

data class BilingualText(
    val en: String,
    val bn: String
) {
    fun get(language: AppLanguage): String = if (language == AppLanguage.BENGALI) bn else en
}

fun Int.toLocalizedDigits(language: AppLanguage): String {
    val raw = this.toString()
    if (language != AppLanguage.BENGALI) return raw
    val bnDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    return buildString(raw.length) {
        for (ch in raw) {
            if (ch in '0'..'9') append(bnDigits[ch - '0']) else append(ch)
        }
    }
}

fun formatClassLabel(classLevel: Int, language: AppLanguage): String {
    return if (language == AppLanguage.BENGALI) {
        val ordinal = when (classLevel) {
            1 -> "১ম"
            2 -> "২য়"
            3 -> "৩য়"
            4 -> "৪র্থ"
            5 -> "৫ম"
            6 -> "৬ষ্ঠ"
            7 -> "৭ম"
            8 -> "৮ম"
            9 -> "৯ম"
            10 -> "১০ম"
            else -> classLevel.toLocalizedDigits(AppLanguage.BENGALI)
        }
        "$ordinal শ্রেণি"
    } else {
        "Class $classLevel"
    }
}

enum class Subject(
    val id: String,
    val title: BilingualText,
    val shortTitle: BilingualText,
    val tagline: BilingualText,
    val accentColor: Color,
    val icon: ImageVector
) {
    BANGLA(
        id = "bangla",
        title = BilingualText("Bangla", "বাংলা"),
        shortTitle = BilingualText("Bangla", "বাংলা"),
        tagline = BilingualText("Reading, grammar & writing", "পঠন, ব্যাকরণ ও রচনা"),
        accentColor = SubjectBanglaColor,
        icon = Icons.Rounded.MenuBook
    ),
    ENGLISH(
        id = "english",
        title = BilingualText("English", "ইংরেজি"),
        shortTitle = BilingualText("English", "ইংরেজি"),
        tagline = BilingualText("Vocabulary, grammar & skills", "শব্দভাণ্ডার, গ্রামার ও চর্চা"),
        accentColor = SubjectEnglishColor,
        icon = Icons.Rounded.AutoStories
    ),
    MATHEMATICS(
        id = "mathematics",
        title = BilingualText("Mathematics", "গণিত"),
        shortTitle = BilingualText("Math", "গণিত"),
        tagline = BilingualText("Numbers, algebra & geometry", "সংখ্যা, বীজগণিত ও জ্যামিতি"),
        accentColor = SubjectMathColor,
        icon = Icons.Rounded.Calculate
    ),
    SCIENCE(
        id = "science",
        title = BilingualText("Science", "বিজ্ঞান"),
        shortTitle = BilingualText("Science", "বিজ্ঞান"),
        tagline = BilingualText("Nature, physics & discovery", "প্রকৃতি, পদার্থ ও অনুসন্ধান"),
        accentColor = SubjectScienceColor,
        icon = Icons.Rounded.Science
    ),
    BGS(
        id = "bgs",
        title = BilingualText("Bangladesh & Global Studies", "বাংলাদেশ ও বিশ্বপরিচয়"),
        shortTitle = BilingualText("BGS", "বা. ও বিশ্বপরিচয়"),
        tagline = BilingualText("Society, geography & heritage", "সমাজ, ভূগোল ও ঐতিহ্য"),
        accentColor = SubjectBgsColor,
        icon = Icons.Rounded.Public
    ),
    ICT(
        id = "ict",
        title = BilingualText("ICT", "তথ্য ও যোগাযোগ প্রযুক্তি"),
        shortTitle = BilingualText("ICT", "আইসিটি"),
        tagline = BilingualText("Computers, safety & coding", "কম্পিউটার, নিরাপত্তা ও প্রযুক্তি"),
        accentColor = SubjectIctColor,
        icon = Icons.Rounded.Computer
    ),
    RELIGION_MORAL(
        id = "religion_moral",
        title = BilingualText("Religion & Moral Education", "ধর্ম ও নৈতিক শিক্ষা"),
        shortTitle = BilingualText("Moral Ed.", "নৈতিক শিক্ষা"),
        tagline = BilingualText("Kindness, values & character", "সততা, মূল্যবোধ ও চরিত্রগঠন"),
        accentColor = SubjectMoralColor,
        icon = Icons.Rounded.VolunteerActivism
    );

    companion object {
        fun fromId(id: String): Subject = entries.firstOrNull { it.id == id } ?: MATHEMATICS
    }
}

enum class MainTab {
    DASHBOARD,
    AI_TEACHER,
    LEARN,
    QUIZ,
    PROGRESS
}

enum class LearnSubSection {
    LESSONS,
    MATH_SOLVER
}

enum class LessonStudyMode {
    EXPLANATION,
    REVISION,
    PRACTICE
}

data class LessonTopic(
    val id: String,
    val subject: Subject,
    val minClass: Int,
    val maxClass: Int,
    val title: BilingualText,
    val summary: BilingualText,
    val estimatedMinutes: Int
)

data class ChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val subject: Subject,
    val classLevel: Int,
    val isStreaming: Boolean = false
)

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

sealed interface QuizUiState {
    data object Setup : QuizUiState
    data object Loading : QuizUiState
    data class Active(
        val subject: Subject,
        val classLevel: Int,
        val topicLabel: String,
        val questions: List<QuizQuestion>,
        val currentIndex: Int = 0,
        val selectedOptionIndex: Int? = null,
        val answers: Map<Int, Int> = emptyMap()
    ) : QuizUiState
    data class Completed(
        val subject: Subject,
        val classLevel: Int,
        val topicLabel: String,
        val questions: List<QuizQuestion>,
        val answers: Map<Int, Int>,
        val score: Int
    ) : QuizUiState
    data class Error(val message: String) : QuizUiState
}

data class MathSolution(
    val problem: String,
    val finalAnswer: String,
    val formulaExplanation: String,
    val steps: List<String>,
    val helpfulTip: String,
    val practiceProblem: String
)

sealed interface MathSolverUiState {
    data object Idle : MathSolverUiState
    data object Loading : MathSolverUiState
    data class Success(val solution: MathSolution) : MathSolverUiState
    data class Error(val message: String) : MathSolverUiState
}

sealed interface LessonStudyUiState {
    data object Idle : LessonStudyUiState
    data object Loading : LessonStudyUiState
    data class Streaming(val text: String, val mode: LessonStudyMode) : LessonStudyUiState
    data class Success(val text: String, val mode: LessonStudyMode) : LessonStudyUiState
    data class Error(val message: String, val mode: LessonStudyMode) : LessonStudyUiState
}
