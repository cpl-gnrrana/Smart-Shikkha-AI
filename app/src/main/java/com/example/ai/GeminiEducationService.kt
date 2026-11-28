package com.example.ai

import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.LessonStudyMode
import com.example.model.MathSolution
import com.example.model.QuizQuestion
import com.example.model.Subject
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

class GeminiEducationService {

    companion object {
        private const val MODEL_NAME = "gemini-3.8-flash"
        private const val AI_TIMEOUT_MS = 60_000L
    }

    private val generalModel by lazy {
        Firebase.ai.generativeModel(modelName = MODEL_NAME)
    }

    private val quizSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "question" to Schema.string(description = "Clear multiple choice question text"),
                        "options" to Schema.array(
                            items = Schema.string(),
                            description = "Exactly four distinct answer options"
                        ),
                        "correctIndex" to Schema.integer(description = "Zero-based index (0, 1, 2, or 3) of the correct option"),
                        "explanation" to Schema.string(description = "Short, friendly explanation of why the answer is correct")
                    )
                ),
                description = "List of multiple choice questions"
            )
        )
    )

    private val quizModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = quizSchema
            }
        )
    }

    private val mathSchema = Schema.obj(
        properties = mapOf(
            "finalAnswer" to Schema.string(description = "Concise final numerical or algebraic answer"),
            "formulaExplanation" to Schema.string(description = "Key formula or mathematical rule explained in simple student-friendly language"),
            "steps" to Schema.array(
                items = Schema.string(),
                description = "Clear sequential step-by-step calculations and reasoning"
            ),
            "helpfulTip" to Schema.string(description = "One simple tip to help the student remember this method"),
            "practiceProblem" to Schema.string(description = "One similar practice problem for the student to try on their own")
        )
    )

    private val mathModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = mathSchema
            }
        )
    }

    private fun languageInstruction(language: AppLanguage): String {
        return if (language == AppLanguage.BENGALI) {
            "Respond primarily in clear, natural, child-friendly Bengali (বাংলা). If the student asks an English subject question, include helpful English examples explained in Bengali."
        } else {
            "Respond in clear, warm, child-friendly English. If the student asks in Bengali or asks a Bangla subject question, include helpful Bengali words/examples clearly."
        }
    }

    private fun ageDepthGuidance(classLevel: Int): String {
        return when {
            classLevel <= 3 -> "The student is in Class $classLevel (early primary, ages 6–9). Use very short sentences, joyful tone, concrete everyday examples (fruits, toys, animals), and very simple words."
            classLevel <= 5 -> "The student is in Class $classLevel (upper primary, ages 9–11). Use clear, simple explanations, relatable everyday examples, and gentle step-by-step guidance."
            classLevel <= 8 -> "The student is in Class $classLevel (junior secondary, ages 11–14). Explain concepts systematically with clear terminology, worked examples, and logical steps."
            else -> "The student is in Class $classLevel (secondary, ages 14–16). Provide thorough, structured explanations with accurate formulas, definitions, worked examples, and exam-ready clarity."
        }
    }

    fun askTeacherStream(
        classLevel: Int,
        subject: Subject,
        language: AppLanguage,
        recentHistory: List<ChatMessage>,
        question: String
    ): Flow<String> {
        val historyContext = recentHistory.takeLast(6).joinToString("\n") { msg ->
            val speaker = if (msg.isUser) "Student" else "AI Teacher"
            "$speaker: ${msg.text.take(450)}"
        }

        val prompt = buildString {
            appendLine("You are 'Smart Shikkha AI Teacher', a kind, patient, child-safe tutor for school students.")
            appendLine(ageDepthGuidance(classLevel))
            appendLine("Active Subject: ${subject.title.en} (${subject.title.bn}).")
            appendLine(languageInstruction(language))
            appendLine("Safety & Integrity Rules:")
            appendLine("- Keep everything 100% appropriate, encouraging, and safe for children.")
            appendLine("- Do NOT ask for personal information.")
            appendLine("- Do NOT claim your answer is copied from or officially aligned with any specific national textbook.")
            appendLine("Formatting Structure:")
            appendLine("1. Give a brief friendly opening.")
            appendLine("2. Explain the concept step by step using clear numbered points.")
            appendLine("3. Provide 1–2 concrete examples.")
            appendLine("4. End with 2 short practice exercises the student can try.")
            if (historyContext.isNotBlank()) {
                appendLine()
                appendLine("Recent conversation context:")
                appendLine(historyContext)
            }
            appendLine()
            appendLine("Student's question:")
            appendLine(question.trim())
        }

        return generalModel.generateContentStream(content { text(prompt) }).map { chunk ->
            chunk.text.orEmpty()
        }
    }

    suspend fun generateQuiz(
        classLevel: Int,
        subject: Subject,
        topic: String,
        questionCount: Int,
        language: AppLanguage
    ): List<QuizQuestion> = withTimeout(AI_TIMEOUT_MS) {
        val safeCount = questionCount.coerceIn(3, 10)
        val topicClause = if (topic.isBlank()) {
            "general foundational concepts suitable for Class $classLevel"
        } else {
            "the topic: \"$topic\""
        }

        val prompt = buildString {
            appendLine("Generate exactly $safeCount multiple-choice (MCQ) practice questions for a Class $classLevel student.")
            appendLine("Subject: ${subject.title.en} (${subject.title.bn}).")
            appendLine("Focus on $topicClause.")
            appendLine(ageDepthGuidance(classLevel))
            appendLine(languageInstruction(language))
            appendLine("Requirements:")
            appendLine("- Every question must have exactly 4 distinct options.")
            appendLine("- correctIndex must be 0, 1, 2, or 3 matching the right option.")
            appendLine("- Explanation must be encouraging, accurate, and easy for Class $classLevel to understand.")
            appendLine("- Child-safe educational content only. Do not claim official textbook alignment.")
        }

        val response = quizModel.generateContent(prompt)
        val rawJson = response.text ?: throw IllegalStateException("AI returned an empty quiz response.")
        val root = JSONObject(rawJson)
        val arr = root.getJSONArray("questions")
        val result = mutableListOf<QuizQuestion>()
        for (i in 0 until arr.length()) {
            val item = arr.getJSONObject(i)
            val optionsJson = item.getJSONArray("options")
            val options = (0 until optionsJson.length()).map { idx -> optionsJson.getString(idx) }
            if (options.size >= 4) {
                val trimmedOptions = options.take(4)
                val correctIdx = item.optInt("correctIndex", 0).coerceIn(0, 3)
                result.add(
                    QuizQuestion(
                        question = item.getString("question"),
                        options = trimmedOptions,
                        correctIndex = correctIdx,
                        explanation = item.getString("explanation")
                    )
                )
            }
        }
        if (result.isEmpty()) {
            throw IllegalStateException("Could not generate valid quiz questions.")
        }
        result
    }

    suspend fun solveMathProblem(
        classLevel: Int,
        problem: String,
        language: AppLanguage
    ): MathSolution = withTimeout(AI_TIMEOUT_MS) {
        val prompt = buildString {
            appendLine("You are a patient, crystal-clear Mathematics tutor solving a math problem for a Class $classLevel student.")
            appendLine(ageDepthGuidance(classLevel))
            appendLine(languageInstruction(language))
            appendLine("Solve the following problem carefully and verify every arithmetic step before returning the answer:")
            appendLine(problem.trim())
            appendLine("Requirements:")
            appendLine("- State the finalAnswer clearly.")
            appendLine("- In formulaExplanation, explain the formula or rule used in simple words.")
            appendLine("- In steps, break the solution into clear sequential steps (one clear operation per step).")
            appendLine("- In helpfulTip, share one memorable shortcut or check to avoid mistakes.")
            appendLine("- In practiceProblem, give one similar problem at the same difficulty level.")
        }

        val response = mathModel.generateContent(prompt)
        val rawJson = response.text ?: throw IllegalStateException("AI returned an empty math solution.")
        val json = JSONObject(rawJson)
        val stepsArray = json.getJSONArray("steps")
        val steps = (0 until stepsArray.length()).map { stepsArray.getString(it) }

        MathSolution(
            problem = problem.trim(),
            finalAnswer = json.getString("finalAnswer"),
            formulaExplanation = json.getString("formulaExplanation"),
            steps = steps.ifEmpty { listOf(json.getString("finalAnswer")) },
            helpfulTip = json.getString("helpfulTip"),
            practiceProblem = json.getString("practiceProblem")
        )
    }

    fun generateLessonGuideStream(
        classLevel: Int,
        subject: Subject,
        topicTitle: String,
        mode: LessonStudyMode,
        language: AppLanguage
    ): Flow<String> {
        val taskInstruction = when (mode) {
            LessonStudyMode.EXPLANATION ->
                "Write a friendly, well-structured concept lesson covering: 1) Simple Overview, 2) Core Ideas Explained Step by Step, 3) 2 Relatable Examples, 4) Key Takeaway."
            LessonStudyMode.REVISION ->
                "Create a concise Quick Revision Sheet with: 1) 5–6 Must-Remember Key Points (bullet points), 2) Important Terms or Formulas, 3) Common Mistake to Avoid, 4) 1-Minute Memory Tip."
            LessonStudyMode.PRACTICE ->
                "Create 4 engaging Practice Questions suitable for Class $classLevel on this topic. For each question, include a short Hint and the Answer at the bottom under a 'Solutions' section."
        }

        val prompt = buildString {
            appendLine("Create child-friendly study material for Smart Shikkha AI.")
            appendLine(ageDepthGuidance(classLevel))
            appendLine("Subject: ${subject.title.en} (${subject.title.bn}).")
            appendLine("Topic: $topicTitle.")
            appendLine(languageInstruction(language))
            appendLine(taskInstruction)
            appendLine("Note: Write original general educational explanations; do NOT claim this is an official textbook chapter.")
        }

        return generalModel.generateContentStream(content { text(prompt) }).map { chunk ->
            chunk.text.orEmpty()
        }
    }
}
