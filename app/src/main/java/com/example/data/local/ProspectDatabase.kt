package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: Int,
    val conversationDone: Boolean = false,
    val vocabDone: Boolean = false,
    val grammarDone: Boolean = false,
    val exercisesDone: Boolean = false,
    val quizBestScore: Int = 0,
    val quizTotalQuestions: Int = 0,
    val quizAttempts: Int = 0,
    val lastUpdatedAt: Long = System.currentTimeMillis()
) {
    val completionPercent: Int
        get() {
            val doneCount = listOf(
                conversationDone,
                vocabDone,
                grammarDone,
                exercisesDone,
                quizAttempts > 0
            ).count { it }
            return (doneCount * 100) / 5
        }
}

@Entity(tableName = "word_mastery")
data class WordMasteryEntity(
    @PrimaryKey val wordId: String,
    val lessonId: Int,
    val masteryLevel: Int = 0,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val lastReviewedAt: Long = 0L,
    val nextReviewAt: Long = 0L
)

@Entity(tableName = "exercise_attempts")
data class ExerciseAttemptEntity(
    @PrimaryKey val exerciseId: String,
    val lessonId: Int,
    val solved: Boolean = false,
    val attemptsUsed: Int = 0,
    val hintsUsed: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mistake_logs")
data class MistakeLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val lessonId: Int,
    val topicTag: String,
    val itemTitle: String,
    val userAnswer: String,
    val correctAnswer: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface ProspectDao {
    @Query("SELECT * FROM word_mastery")
    fun observeAllWordMastery(): Flow<List<WordMasteryEntity>>

    @Query("SELECT * FROM lesson_progress")
    fun observeAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM exercise_attempts")
    fun observeAllExerciseAttempts(): Flow<List<ExerciseAttemptEntity>>

    @Query("SELECT * FROM mistake_logs ORDER BY timestamp DESC")
    fun observeRecentMistakes(): Flow<List<MistakeLogEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getLessonProgress(lessonId: Int): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(entity: LessonProgressEntity)

    @Query("SELECT * FROM word_mastery WHERE wordId = :wordId LIMIT 1")
    suspend fun getWordMastery(wordId: String): WordMasteryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWordMastery(entity: WordMasteryEntity)

    @Query("SELECT * FROM exercise_attempts WHERE exerciseId = :exerciseId LIMIT 1")
    suspend fun getExerciseAttempt(exerciseId: String): ExerciseAttemptEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertExerciseAttempt(entity: ExerciseAttemptEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistake(entity: MistakeLogEntity)

    @Query("DELETE FROM word_mastery")
    suspend fun clearWordMastery()

    @Query("DELETE FROM lesson_progress")
    suspend fun clearLessonProgress()

    @Query("DELETE FROM exercise_attempts")
    suspend fun clearExerciseAttempts()

    @Query("DELETE FROM mistake_logs")
    suspend fun clearAllMistakes()
}

@Database(
    entities = [
        LessonProgressEntity::class,
        WordMasteryEntity::class,
        ExerciseAttemptEntity::class,
        MistakeLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ProspectDatabase : RoomDatabase() {
    abstract fun prospectDao(): ProspectDao

    companion object {
        @Volatile
        private var INSTANCE: ProspectDatabase? = null

        fun getInstance(context: Context): ProspectDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ProspectDatabase::class.java,
                    "moallem_hashtom.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
