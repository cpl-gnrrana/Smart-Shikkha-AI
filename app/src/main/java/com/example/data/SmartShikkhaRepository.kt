package com.example.data

import com.example.data.local.CompletedLessonEntity
import com.example.data.local.MathSolvedEntity
import com.example.data.local.QuizRecordEntity
import com.example.data.local.SmartShikkhaDao
import com.example.data.local.StudentPreferencesStore
import com.example.model.AppLanguage
import com.example.model.LessonTopic
import com.example.model.Subject
import kotlinx.coroutines.flow.Flow

class SmartShikkhaRepository(
    private val dao: SmartShikkhaDao,
    private val prefs: StudentPreferencesStore
) {
    val selectedClass: Flow<Int> = prefs.selectedClass
    val language: Flow<AppLanguage> = prefs.language
    val quizRecords: Flow<List<QuizRecordEntity>> = dao.getAllQuizRecords()
    val completedLessons: Flow<List<CompletedLessonEntity>> = dao.getAllCompletedLessons()
    val mathSolvedRecords: Flow<List<MathSolvedEntity>> = dao.getAllMathSolved()

    suspend fun setSelectedClass(classLevel: Int) = prefs.setSelectedClass(classLevel)

    suspend fun setLanguage(language: AppLanguage) = prefs.setLanguage(language)

    suspend fun saveQuizResult(
        subject: Subject,
        classLevel: Int,
        topicLabel: String,
        score: Int,
        totalQuestions: Int
    ) {
        dao.insertQuizRecord(
            QuizRecordEntity(
                subjectId = subject.id,
                classLevel = classLevel,
                topicLabel = topicLabel,
                score = score,
                totalQuestions = totalQuestions
            )
        )
    }

    suspend fun toggleLessonCompleted(topic: LessonTopic, classLevel: Int, currentlyCompleted: Boolean) {
        if (currentlyCompleted) {
            dao.unmarkLessonCompleted(topic.id)
        } else {
            dao.markLessonCompleted(
                CompletedLessonEntity(
                    topicId = topic.id,
                    subjectId = topic.subject.id,
                    classLevel = classLevel,
                    titleEn = topic.title.en,
                    titleBn = topic.title.bn
                )
            )
        }
    }

    suspend fun recordMathSolved(classLevel: Int, problem: String) {
        dao.insertMathSolved(
            MathSolvedEntity(
                classLevel = classLevel,
                problemPreview = problem.trim().take(80)
            )
        )
    }

    suspend fun resetAllLocalProgress() {
        dao.clearQuizRecords()
        dao.clearCompletedLessons()
        dao.clearMathSolved()
    }
}
