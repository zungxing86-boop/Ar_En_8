package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.SmartTutorRepository
import com.example.ai.TutorStreamState
import com.example.audio.PlaybackState
import com.example.audio.PronunciationResult
import com.example.audio.SpeechTutorEngine
import com.example.data.curriculum.UnifiedCurriculumCatalog
import com.example.data.local.*
import com.example.data.model.ConversationLine
import com.example.data.model.CurriculumUnit
import com.example.data.model.SubjectBook
import com.example.data.model.VocabWord
import com.example.data.repository.LearningProgressRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ChatMessage(
    val id: Long = System.nanoTime(),
    val isStudent: Boolean,
    val text: String,
    val isOfflineFallback: Boolean = false,
    val isError: Boolean = false
)

data class TutorDashboardState(
    val preferences: StudentPreferences = StudentPreferences(),
    val lessonProgressMap: Map<Int, LessonProgressEntity> = emptyMap(),
    val wordMasteryMap: Map<String, WordMasteryEntity> = emptyMap(),
    val exerciseAttemptMap: Map<String, ExerciseAttemptEntity> = emptyMap(),
    val recentMistakes: List<MistakeLogEntity> = emptyList(),
    val overallBookPercent: Int = 0,
    val arabicBookPercent: Int = 0,
    val englishBookPercent: Int = 0,
    val masteredWordsCount: Int = 0,
    val totalSubjectWordsCount: Int = 0,
    val weakWords: List<VocabWord> = emptyList()
)

class TutorViewModel(application: Application) : AndroidViewModel(application) {

    private val database = ProspectDatabase.getInstance(application)
    private val prefsStore = UserPrefsStore(application)
    private val repository = LearningProgressRepository(database.prospectDao(), prefsStore)
    private val speechEngine = SpeechTutorEngine(application)
    private val smartTutor = SmartTutorRepository()

    private var activeTutorJob: Job? = null

    val playbackState: StateFlow<PlaybackState> = speechEngine.playbackState
    val pronunciationResult: StateFlow<PronunciationResult> = speechEngine.pronunciationResult

    private fun welcomeMessageFor(subject: SubjectBook): ChatMessage = when (subject) {
        SubjectBook.ARABIC_8 -> ChatMessage(
            isStudent = false,
            text = "سلام! من معلم هوشمند عربی پایه هشتم (کشف کدهای زبان قرآن — گام دوم) هستم. می‌توانی از من بخواهی رادار اشاره، شناسه‌های ماضی و مضارع یا جمله عربی را کلمه‌به‌کلمه رمزگشایی کنم!",
            isOfflineFallback = true
        )
        SubjectBook.ENGLISH_8 -> ChatMessage(
            isStudent = false,
            text = "سلام! من معلم هوشمند کتاب انگلیسی پایه هشتم (Prospect 2) هستم. می‌توانی از من بخواهی گرامر را ساده‌تر توضیح دهم، مثال‌های جدید خارج از کتاب بسازم، یا نقاط ضعف تو را با هم تمرین کنیم!",
            isOfflineFallback = true
        )
    }

    private val _chatMessages = MutableStateFlow(listOf(welcomeMessageFor(SubjectBook.ARABIC_8)))
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _tutorStreamState = MutableStateFlow<TutorStreamState>(TutorStreamState.Idle)
    val tutorStreamState: StateFlow<TutorStreamState> = _tutorStreamState.asStateFlow()

    val dashboardState: StateFlow<TutorDashboardState> = combine(
        repository.preferences,
        repository.lessonProgresses,
        repository.wordMasteries,
        repository.exerciseAttempts,
        repository.recentMistakes
    ) { prefs, lessons, words, exercises, mistakes ->
        val subject = prefs.activeSubject
        val subjectUnits = UnifiedCurriculumCatalog.unitsFor(subject)
        val subjectWords = UnifiedCurriculumCatalog.wordsFor(subject)
        val subjectWordIds = subjectWords.map { it.id }.toSet()

        val lessonMap = lessons.associateBy { it.lessonId }
        val wordMap = words.associateBy { it.wordId }
        val exerciseMap = exercises.associateBy { it.exerciseId }

        val arabicUnits = UnifiedCurriculumCatalog.unitsFor(SubjectBook.ARABIC_8)
        val englishUnits = UnifiedCurriculumCatalog.unitsFor(SubjectBook.ENGLISH_8)
        val arabicPercent = if (arabicUnits.isNotEmpty()) {
            arabicUnits.sumOf { lessonMap[it.id]?.completionPercent ?: 0 } / arabicUnits.size
        } else 0
        val englishPercent = if (englishUnits.isNotEmpty()) {
            englishUnits.sumOf { lessonMap[it.id]?.completionPercent ?: 0 } / englishUnits.size
        } else 0

        val totalUnits = subjectUnits.size
        val sumPercent = subjectUnits.sumOf { unit ->
            lessonMap[unit.id]?.completionPercent ?: 0
        }
        val overallPercent = if (totalUnits > 0) sumPercent / totalUnits else 0
        val masteredCount = words.count { it.wordId in subjectWordIds && it.masteryLevel >= 3 }

        val weakIds = words.filter {
            it.wordId in subjectWordIds && it.wrongCount > 0 && (it.masteryLevel < 3 || it.wrongCount >= it.correctCount)
        }.map { it.wordId }.toSet()
        val weakWordObjects = subjectWords.filter { it.id in weakIds }

        val filteredMistakes = when (subject) {
            SubjectBook.ARABIC_8 -> mistakes.filter { it.lessonId >= 200 }
            SubjectBook.ENGLISH_8 -> mistakes.filter { it.lessonId < 200 }
        }

        TutorDashboardState(
            preferences = prefs,
            lessonProgressMap = lessonMap,
            wordMasteryMap = wordMap,
            exerciseAttemptMap = exerciseMap,
            recentMistakes = filteredMistakes,
            overallBookPercent = overallPercent,
            arabicBookPercent = arabicPercent,
            englishBookPercent = englishPercent,
            masteredWordsCount = masteredCount,
            totalSubjectWordsCount = subjectWords.size,
            weakWords = weakWordObjects
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TutorDashboardState()
    )

    init {
        viewModelScope.launch {
            repository.preferences.collect { prefs ->
                speechEngine.setSpeechRate(prefs.speechRate)
            }
        }
    }

    // ---- Book Switcher ----

    fun setActiveSubject(subject: SubjectBook) {
        speechEngine.stopSpeaking()
        viewModelScope.launch {
            repository.setActiveSubject(subject)
            if (_chatMessages.value.size <= 1) {
                _chatMessages.value = listOf(welcomeMessageFor(subject))
            }
        }
    }

    // ---- Speech & Pronunciation ----

    fun speakText(text: String, tag: String = text, lineIndex: Int = -1, isArabic: Boolean = false) {
        speechEngine.speakText(text, tag, lineIndex, isArabic = isArabic)
    }

    fun playConversation(lines: List<ConversationLine>, startIndex: Int = 0, isArabic: Boolean = false) {
        speechEngine.playConversation(lines, startIndex, isArabic = isArabic)
    }

    fun stopSpeaking() {
        speechEngine.stopSpeaking()
    }

    fun setSpeechRate(rate: Float) {
        speechEngine.setSpeechRate(rate)
        viewModelScope.launch {
            repository.setSpeechRate(rate)
        }
    }

    fun setShowPersianTranslation(show: Boolean) {
        viewModelScope.launch {
            repository.setShowPersianTranslation(show)
        }
    }

    fun setStudentName(name: String) {
        viewModelScope.launch {
            repository.setStudentName(name)
        }
    }

    fun isSpeechRecognitionAvailable(): Boolean = speechEngine.isSpeechRecognitionAvailable()

    fun startPronunciationPractice(targetText: String, isArabic: Boolean = false) {
        speechEngine.startPronunciationPractice(targetText, isArabic = isArabic)
    }

    fun clearPronunciationResult() {
        speechEngine.clearPronunciationResult()
    }

    // ---- Progress & Spaced Repetition ----

    fun saveLastLocation(unitId: Int, stageIndex: Int) {
        viewModelScope.launch {
            repository.saveLastLocation(unitId, stageIndex)
        }
    }

    fun markStageDone(unitId: Int, stageIndex: Int) {
        viewModelScope.launch {
            repository.markStageDone(unitId, stageIndex)
        }
    }

    fun recordWordReview(word: VocabWord, isCorrect: Boolean) {
        viewModelScope.launch {
            repository.recordWordReview(word.id, word.lessonId, isCorrect)
        }
    }

    fun recordGrammarMistake(lessonId: Int, topicTitle: String, userAnswer: String, correct: String) {
        viewModelScope.launch {
            repository.recordGrammarMistake(lessonId, topicTitle, userAnswer, correct)
        }
    }

    fun recordExerciseResult(
        exerciseId: String,
        lessonId: Int,
        solved: Boolean,
        hintsUsed: Int,
        userAnswer: String,
        correctAnswer: String,
        titleFa: String
    ) {
        viewModelScope.launch {
            repository.recordExerciseResult(
                exerciseId = exerciseId,
                lessonId = lessonId,
                solved = solved,
                hintsUsed = hintsUsed,
                userAnswer = userAnswer,
                correctAnswer = correctAnswer,
                titleFa = titleFa
            )
        }
    }

    fun recordQuizCompletion(
        unitId: Int,
        score: Int,
        total: Int,
        mistakes: List<Triple<String, String, String>>
    ) {
        viewModelScope.launch {
            repository.recordQuizCompletion(unitId, score, total, mistakes)
        }
    }

    fun clearAllProgress() {
        viewModelScope.launch {
            repository.clearAllProgress()
        }
    }

    fun buildSmartReviewQueue(subject: SubjectBook, lessonFilter: Int? = null): List<VocabWord> {
        val state = dashboardState.value
        val now = System.currentTimeMillis()
        val pool = if (lessonFilter == null) {
            UnifiedCurriculumCatalog.wordsFor(subject)
        } else {
            UnifiedCurriculumCatalog.wordsForUnit(lessonFilter)
        }
        return pool.sortedWith(compareBy<VocabWord> { word ->
            val mastery = state.wordMasteryMap[word.id]
            when {
                mastery == null -> 1
                mastery.wrongCount > mastery.correctCount -> 0
                mastery.nextReviewAt <= now && mastery.masteryLevel < 5 -> 0
                else -> 2 + mastery.masteryLevel
            }
        }.thenByDescending { word ->
            state.wordMasteryMap[word.id]?.wrongCount ?: 0
        })
    }

    // ---- Smart AI Tutor ----

    fun askTutor(
        questionFa: String,
        unit: CurriculumUnit?,
        forceOffline: Boolean = true
    ) {
        val trimmed = questionFa.trim()
        if (trimmed.isEmpty()) return

        activeTutorJob?.cancel()
        _chatMessages.value = _chatMessages.value + ChatMessage(isStudent = true, text = trimmed)

        activeTutorJob = viewModelScope.launch {
            val weaknessSummary = repository.buildWeaknessSummary(unit?.subject)
            smartTutor.askTutorStream(trimmed, unit, weaknessSummary, forceOfflineMode = forceOffline)
                .collect { state ->
                    _tutorStreamState.value = state
                    when (state) {
                        is TutorStreamState.Success -> {
                            _chatMessages.value = _chatMessages.value + ChatMessage(
                                isStudent = false,
                                text = state.text,
                                isOfflineFallback = state.isOfflineFallback
                            )
                            _tutorStreamState.value = TutorStreamState.Idle
                        }
                        is TutorStreamState.Error -> {
                            _chatMessages.value = _chatMessages.value + ChatMessage(
                                isStudent = false,
                                text = state.message,
                                isError = true
                            )
                        }
                        else -> Unit
                    }
                }
        }
    }

    fun clearChat(subject: SubjectBook = dashboardState.value.preferences.activeSubject) {
        activeTutorJob?.cancel()
        _tutorStreamState.value = TutorStreamState.Idle
        _chatMessages.value = listOf(welcomeMessageFor(subject))
    }

    override fun onCleared() {
        super.onCleared()
        speechEngine.release()
    }
}
