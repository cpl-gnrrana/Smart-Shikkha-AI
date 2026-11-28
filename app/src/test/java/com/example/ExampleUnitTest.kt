package com.example

import com.example.data.CurriculumCatalog
import com.example.model.AppLanguage
import com.example.model.Subject
import com.example.model.formatClassLabel
import com.example.model.toLocalizedDigits
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun bilingualClassLabelsAndDigitsWorkAcrossClasses1To10() {
        assertEquals("Class 1", formatClassLabel(1, AppLanguage.ENGLISH))
        assertEquals("Class 10", formatClassLabel(10, AppLanguage.ENGLISH))
        assertEquals("১ম শ্রেণি", formatClassLabel(1, AppLanguage.BENGALI))
        assertEquals("৫ম শ্রেণি", formatClassLabel(5, AppLanguage.BENGALI))
        assertEquals("১০ম শ্রেণি", formatClassLabel(10, AppLanguage.BENGALI))
        assertEquals("৮৫", 85.toLocalizedDigits(AppLanguage.BENGALI))
        assertEquals("85", 85.toLocalizedDigits(AppLanguage.ENGLISH))
        assertEquals(AppLanguage.BENGALI, AppLanguage.ENGLISH.toggle())
        assertEquals(AppLanguage.ENGLISH, AppLanguage.BENGALI.toggle())
    }

    @Test
    fun allSevenSubjectsHaveTopicsAndStartersForClasses1To10() {
        assertEquals(7, Subject.entries.size)
        for (grade in 1..10) {
            for (subject in Subject.entries) {
                assertEquals(subject, Subject.fromId(subject.id))
                val topics = CurriculumCatalog.topicsFor(grade, subject)
                assertTrue("Expected topics for Class $grade ${subject.id}", topics.isNotEmpty())
                assertTrue(CurriculumCatalog.starterQuestions(subject, grade, AppLanguage.ENGLISH).isNotEmpty())
                assertTrue(CurriculumCatalog.starterQuestions(subject, grade, AppLanguage.BENGALI).isNotEmpty())
            }
            assertTrue(CurriculumCatalog.sampleMathProblems(grade, AppLanguage.ENGLISH).isNotEmpty())
            assertTrue(CurriculumCatalog.sampleMathProblems(grade, AppLanguage.BENGALI).isNotEmpty())
        }
    }
}
