package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.CurriculumCatalog
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.MathSolvedEntity
import com.example.data.local.QuizRecordEntity
import com.example.data.local.SmartShikkhaDatabase
import com.example.model.AppLanguage
import com.example.model.Subject
import com.example.model.formatClassLabel
import com.example.model.toLocalizedDigits
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Smart Shikkha AI`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Smart Shikkha AI", appName)
    }

    @Test
    fun `bilingual class labels and Bengali digits work for Class 1 to 10`() {
        assertEquals("Class 1", formatClassLabel(1, AppLanguage.ENGLISH))
        assertEquals("১ম শ্রেণি", formatClassLabel(1, AppLanguage.BENGALI))
        assertEquals("৫ম শ্রেণি", formatClassLabel(5, AppLanguage.BENGALI))
        assertEquals("১০ম শ্রেণি", formatClassLabel(10, AppLanguage.BENGALI))
        assertEquals("৮৫", 85.toLocalizedDigits(AppLanguage.BENGALI))
        assertEquals(AppLanguage.BENGALI, AppLanguage.ENGLISH.toggle())
    }

    @Test
    fun `all 7 subjects have lessons and starter questions across Class 1 to 10`() {
        assertEquals(7, Subject.entries.size)
        for (grade in 1..10) {
            for (subject in Subject.entries) {
                val topics = CurriculumCatalog.topicsFor(grade, subject)
                assertTrue("Expected topics for Class $grade ${subject.id}", topics.isNotEmpty())
                val startersEn = CurriculumCatalog.starterQuestions(subject, grade, AppLanguage.ENGLISH)
                val startersBn = CurriculumCatalog.starterQuestions(subject, grade, AppLanguage.BENGALI)
                assertTrue(startersEn.isNotEmpty())
                assertTrue(startersBn.isNotEmpty())
            }
            assertTrue(CurriculumCatalog.sampleMathProblems(grade, AppLanguage.ENGLISH).isNotEmpty())
            assertTrue(CurriculumCatalog.sampleMathProblems(grade, AppLanguage.BENGALI).isNotEmpty())
        }
    }

    @Test
    fun `room database persists quiz scores, completed lessons, and math history`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, SmartShikkhaDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = db.smartShikkhaDao()

            dao.insertQuizRecord(
                QuizRecordEntity(
                    subjectId = Subject.MATHEMATICS.id,
                    classLevel = 6,
                    topicLabel = "Linear Equations",
                    score = 4,
                    totalQuestions = 5
                )
            )
            dao.markLessonCompleted(
                CompletedLessonEntity(
                    topicId = "ma_j2",
                    subjectId = Subject.MATHEMATICS.id,
                    classLevel = 6,
                    titleEn = "Algebraic Expressions & Linear Equations",
                    titleBn = "বীজগণিতীয় রাশি ও সরল সমীকরণ"
                )
            )
            dao.insertMathSolved(
                MathSolvedEntity(
                    classLevel = 6,
                    problemPreview = "3x + 7 = 22"
                )
            )

            val quizzes = dao.getAllQuizRecords().first()
            val lessons = dao.getAllCompletedLessons().first()
            val maths = dao.getAllMathSolved().first()

            assertEquals(1, quizzes.size)
            assertEquals(4, quizzes.first().score)
            assertEquals(1, lessons.size)
            assertEquals("ma_j2", lessons.first().topicId)
            assertEquals(1, maths.size)
        } finally {
            db.close()
        }
    }
}
