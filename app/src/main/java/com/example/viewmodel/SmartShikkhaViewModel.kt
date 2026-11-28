package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ai.GeminiEducationService
import com.example.data.SmartShikkhaRepository
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.MathSolvedEntity
import com.example.data.local.QuizRecordEntity
import com.example.model.AppLanguage
import com.example.model.ChatMessage
import com.example.model.LearnSubSection
import com.example.model.LessonStudyMode
import com.example.model.LessonStudyUiState
import com.example.model.LessonTopic
import com.example.model.MainTab
import com.example.model.MathSolverUiState
import com.example.model.QuizUiState
import com.example.model.Subject
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "SmartShikkhaVM"
private const val STREAM_TIMEOUT_MS = 60_000L

class SmartShikkhaViewModel(
    private val repository: SmartShikkhaRepository,
    private val aiService: GeminiEducationService
) : ViewModel() {

    val selectedClass: StateFlow<Int> = repository.selectedClass.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = 5
    )

    val language: StateFlow<AppLanguage> = repository.language.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppLanguage.ENGLISH
    )

    val quizRecords: StateFlow<List<QuizRecordEntity>> = repository.quizRecords.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val completedLessons: StateFlow<List<CompletedLessonEntity>> = repository.completedLessons.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val mathSolvedRecords: StateFlow<List<MathSolvedEntity>> = repository.mathSolvedRecords.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val _activeTab = MutableStateFlow(MainTab.DASHBOARD)
    val activeTab: StateFlow<MainTab> = _activeTab.asStateFlow()

    private val _selectedSubject = MutableStateFlow(Subject.MATHEMATICS)
    val selectedSubject: StateFlow<Subject> = _selectedSubject.asStateFlow()

    private val _learnSubSection = MutableStateFlow(LearnSubSection.LESSONS)
    val learnSubSection: StateFlow<LearnSubSection> = _learnSubSection.asStateFlow()

    // AI Teacher state
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isTeacherStreaming = MutableStateFlow(false)
    val isTeacherStreaming: StateFlow<Boolean> = _isTeacherStreaming.asStateFlow()

    private val _teacherError = MutableStateFlow<String?>(null)
    val teacherError: StateFlow<String?> = _teacherError.asStateFlow()

    private var teacherJob: Job? = null

    // Quiz state
    private val _quizUiState = MutableStateFlow<QuizUiState>(QuizUiState.Setup)
    val quizUiState: StateFlow<QuizUiState> = _quizUiState.asStateFlow()

    private val _quizTopicInput = MutableStateFlow("")
    val quizTopicInput: StateFlow<String> = _quizTopicInput.asStateFlow()

    private val _quizQuestionCount = MutableStateFlow(5)
    val quizQuestionCount: StateFlow<Int> = _quizQuestionCount.asStateFlow()

    // Math Solver state
    private val _mathProblemInput = MutableStateFlow("")
    val mathProblemInput: StateFlow<String> = _mathProblemInput.asStateFlow()

    private val _mathSolverUiState = MutableStateFlow<MathSolverUiState>(MathSolverUiState.Idle)
    val mathSolverUiState: StateFlow<MathSolverUiState> = _mathSolverUiState.asStateFlow()

    // Lesson Study state
    private val _activeLessonTopic = MutableStateFlow<LessonTopic?>(null)
    val activeLessonTopic: StateFlow<LessonTopic?> = _activeLessonTopic.asStateFlow()

    private val _lessonStudyUiState = MutableStateFlow<LessonStudyUiState>(LessonStudyUiState.Idle)
    val lessonStudyUiState: StateFlow<LessonStudyUiState> = _lessonStudyUiState.asStateFlow()

    private var lessonJob: Job? = null

    fun selectTab(tab: MainTab) {
        _activeTab.value = tab
    }

    fun selectClass(classLevel: Int) {
        viewModelScope.launch {
            repository.setSelectedClass(classLevel)
        }
    }

    fun toggleLanguage() {
        viewModelScope.launch {
            repository.setLanguage(language.value.toggle())
        }
    }

    fun selectSubject(subject: Subject) {
        _selectedSubject.value = subject
    }

    fun openSubjectInLessons(subject: Subject) {
        _selectedSubject.value = subject
        _learnSubSection.value = LearnSubSection.LESSONS
        _activeLessonTopic.value = null
        _activeTab.value = MainTab.LEARN
    }

    fun openMathSolver() {
        _selectedSubject.value = Subject.MATHEMATICS
        _learnSubSection.value = LearnSubSection.MATH_SOLVER
        _activeLessonTopic.value = null
        _activeTab.value = MainTab.LEARN
    }

    fun selectLearnSubSection(subSection: LearnSubSection) {
        _learnSubSection.value = subSection
        if (subSection == LearnSubSection.MATH_SOLVER) {
            _activeLessonTopic.value = null
        }
    }

    // --- AI Teacher ---

    fun askAiTeacher(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || _isTeacherStreaming.value) return

        teacherJob?.cancel()
        val currentClass = selectedClass.value
        val currentSubject = _selectedSubject.value
        val currentLang = language.value

        val userMsg = ChatMessage(
            id = UUID.randomUUID().toString(),
            isUser = true,
            text = trimmed,
            subject = currentSubject,
            classLevel = currentClass
        )
        val aiMsgId = UUID.randomUUID().toString()
        val aiPlaceholder = ChatMessage(
            id = aiMsgId,
            isUser = false,
            text = "",
            subject = currentSubject,
            classLevel = currentClass,
            isStreaming = true
        )

        val historySnapshot = _chatMessages.value
        _teacherError.value = null
        _isTeacherStreaming.value = true
        _chatMessages.update { it + userMsg + aiPlaceholder }

        teacherJob = viewModelScope.launch {
            val builder = StringBuilder()
            try {
                withTimeout(STREAM_TIMEOUT_MS) {
                    aiService.askTeacherStream(
                        classLevel = currentClass,
                        subject = currentSubject,
                        language = currentLang,
                        recentHistory = historySnapshot,
                        question = trimmed
                    ).collect { chunk ->
                        if (chunk.isNotEmpty()) {
                            builder.append(chunk)
                            val updatedText = builder.toString()
                            _chatMessages.update { list ->
                                list.map { msg ->
                                    if (msg.id == aiMsgId) msg.copy(text = updatedText) else msg
                                }
                            }
                        }
                    }
                }
                val finalText = builder.toString().trim()
                if (finalText.isEmpty()) {
                    _chatMessages.update { list -> list.filterNot { it.id == aiMsgId } }
                    _teacherError.value = "AI Teacher returned an empty answer. Please try again."
                } else {
                    _chatMessages.update { list ->
                        list.map { msg ->
                            if (msg.id == aiMsgId) msg.copy(text = finalText, isStreaming = false) else msg
                        }
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Teacher timed out", e)
                _chatMessages.update { list -> list.filterNot { it.id == aiMsgId && it.text.isBlank() } }
                _teacherError.value = "Response timed out after 60 seconds. Please check your internet and retry."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Teacher request failed", e)
                _chatMessages.update { list -> list.filterNot { it.id == aiMsgId && it.text.isBlank() } }
                _teacherError.value = e.localizedMessage ?: "Failed to connect to AI Teacher."
            } finally {
                _isTeacherStreaming.value = false
            }
        }
    }

    fun askTeacherAboutTopic(topic: LessonTopic) {
        _selectedSubject.value = topic.subject
        _activeTab.value = MainTab.AI_TEACHER
        val lang = language.value
        val prompt = if (lang == AppLanguage.BENGALI) {
            "আমাকে '${topic.title.bn}' বিষয়টি উদাহরণসহ ধাপে ধাপে সহজভাবে বোঝাও।"
        } else {
            "Please explain '${topic.title.en}' step by step with simple examples and 2 practice questions."
        }
        askAiTeacher(prompt)
    }

    fun clearTeacherChat() {
        teacherJob?.cancel()
        _isTeacherStreaming.value = false
        _teacherError.value = null
        _chatMessages.value = emptyList()
    }

    // --- AI Quiz ---

    fun updateQuizTopicInput(value: String) {
        _quizTopicInput.value = value
    }

    fun updateQuizQuestionCount(count: Int) {
        _quizQuestionCount.value = count
    }

    fun startQuiz() {
        val currentClass = selectedClass.value
        val currentSubject = _selectedSubject.value
        val currentLang = language.value
        val topicText = _quizTopicInput.value.trim()
        val count = _quizQuestionCount.value

        viewModelScope.launch {
            _quizUiState.value = QuizUiState.Loading
            try {
                val questions = aiService.generateQuiz(
                    classLevel = currentClass,
                    subject = currentSubject,
                    topic = topicText,
                    questionCount = count,
                    language = currentLang
                )
                val displayTopic = topicText.ifBlank { currentSubject.title.get(currentLang) }
                _quizUiState.value = QuizUiState.Active(
                    subject = currentSubject,
                    classLevel = currentClass,
                    topicLabel = displayTopic,
                    questions = questions
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Quiz generation timed out", e)
                _quizUiState.value = QuizUiState.Error(
                    "Quiz generation timed out after 60 seconds. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Quiz generation failed", e)
                _quizUiState.value = QuizUiState.Error(
                    e.localizedMessage ?: "Failed to generate quiz questions."
                )
            }
        }
    }

    fun selectQuizOption(optionIndex: Int) {
        val state = _quizUiState.value
        if (state !is QuizUiState.Active || state.selectedOptionIndex != null) return

        val updatedAnswers = state.answers.toMutableMap()
        updatedAnswers[state.currentIndex] = optionIndex
        _quizUiState.value = state.copy(
            selectedOptionIndex = optionIndex,
            answers = updatedAnswers
        )
    }

    fun advanceQuiz() {
        val state = _quizUiState.value
        if (state !is QuizUiState.Active) return

        if (state.currentIndex + 1 < state.questions.size) {
            _quizUiState.value = state.copy(
                currentIndex = state.currentIndex + 1,
                selectedOptionIndex = null
            )
        } else {
            val score = state.questions.indices.count { idx ->
                state.answers[idx] == state.questions[idx].correctIndex
            }
            _quizUiState.value = QuizUiState.Completed(
                subject = state.subject,
                classLevel = state.classLevel,
                topicLabel = state.topicLabel,
                questions = state.questions,
                answers = state.answers,
                score = score
            )
            viewModelScope.launch {
                repository.saveQuizResult(
                    subject = state.subject,
                    classLevel = state.classLevel,
                    topicLabel = state.topicLabel,
                    score = score,
                    totalQuestions = state.questions.size
                )
            }
        }
    }

    fun resetQuizToSetup() {
        _quizUiState.value = QuizUiState.Setup
    }

    // --- Mathematics Solver ---

    fun updateMathProblemInput(input: String) {
        _mathProblemInput.value = input
    }

    fun solveMathProblem(overrideProblem: String? = null) {
        val problem = (overrideProblem ?: _mathProblemInput.value).trim()
        if (problem.isEmpty()) return
        if (overrideProblem != null) {
            _mathProblemInput.value = problem
        }

        val currentClass = selectedClass.value
        val currentLang = language.value

        viewModelScope.launch {
            _mathSolverUiState.value = MathSolverUiState.Loading
            try {
                val solution = aiService.solveMathProblem(
                    classLevel = currentClass,
                    problem = problem,
                    language = currentLang
                )
                _mathSolverUiState.value = MathSolverUiState.Success(solution)
                repository.recordMathSolved(currentClass, problem)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Math solver timed out", e)
                _mathSolverUiState.value = MathSolverUiState.Error(
                    "Math solver timed out after 60 seconds. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Math solver failed", e)
                _mathSolverUiState.value = MathSolverUiState.Error(
                    e.localizedMessage ?: "Failed to solve math problem."
                )
            }
        }
    }

    // --- Learning Section & Lessons ---

    fun openLessonTopic(topic: LessonTopic) {
        _activeLessonTopic.value = topic
        loadLessonStudyContent(topic, LessonStudyMode.EXPLANATION)
    }

    fun closeLessonTopic() {
        lessonJob?.cancel()
        _activeLessonTopic.value = null
        _lessonStudyUiState.value = LessonStudyUiState.Idle
    }

    fun loadLessonStudyContent(topic: LessonTopic, mode: LessonStudyMode) {
        lessonJob?.cancel()
        val currentClass = selectedClass.value
        val currentLang = language.value

        lessonJob = viewModelScope.launch {
            _lessonStudyUiState.value = LessonStudyUiState.Loading
            val builder = StringBuilder()
            try {
                withTimeout(STREAM_TIMEOUT_MS) {
                    aiService.generateLessonGuideStream(
                        classLevel = currentClass,
                        subject = topic.subject,
                        topicTitle = topic.title.get(currentLang),
                        mode = mode,
                        language = currentLang
                    ).collect { chunk ->
                        if (chunk.isNotEmpty()) {
                            builder.append(chunk)
                            _lessonStudyUiState.value = LessonStudyUiState.Streaming(
                                text = builder.toString(),
                                mode = mode
                            )
                        }
                    }
                }
                val finalContent = builder.toString().trim()
                if (finalContent.isEmpty()) {
                    _lessonStudyUiState.value = LessonStudyUiState.Error(
                        message = "Study guide returned empty content. Please try again.",
                        mode = mode
                    )
                } else {
                    _lessonStudyUiState.value = LessonStudyUiState.Success(
                        text = finalContent,
                        mode = mode
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Lesson study guide timed out", e)
                _lessonStudyUiState.value = LessonStudyUiState.Error(
                    message = "Lesson generation timed out after 60 seconds. Please try again.",
                    mode = mode
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Lesson study guide failed", e)
                _lessonStudyUiState.value = LessonStudyUiState.Error(
                    message = e.localizedMessage ?: "Failed to generate lesson study guide.",
                    mode = mode
                )
            }
        }
    }

    fun toggleLessonCompleted(topic: LessonTopic) {
        val isDone = completedLessons.value.any { it.topicId == topic.id }
        viewModelScope.launch {
            repository.toggleLessonCompleted(
                topic = topic,
                classLevel = selectedClass.value,
                currentlyCompleted = isDone
            )
        }
    }

    // --- Progress ---

    fun resetLocalProgress() {
        viewModelScope.launch {
            repository.resetAllLocalProgress()
        }
    }

    class Factory(
        private val repository: SmartShikkhaRepository,
        private val aiService: GeminiEducationService
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SmartShikkhaViewModel(repository, aiService) as T
        }
    }
}
