package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Entity(tableName = "quiz_records")
data class QuizRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectId: String,
    val classLevel: Int,
    val topicLabel: String,
    val score: Int,
    val totalQuestions: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "completed_lessons")
data class CompletedLessonEntity(
    @PrimaryKey val topicId: String,
    val subjectId: String,
    val classLevel: Int,
    val titleEn: String,
    val titleBn: String,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "math_solved_records")
data class MathSolvedEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val classLevel: Int,
    val problemPreview: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface SmartShikkhaDao {
    @Query("SELECT * FROM quiz_records ORDER BY timestamp DESC")
    fun getAllQuizRecords(): Flow<List<QuizRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizRecord(record: QuizRecordEntity)

    @Query("DELETE FROM quiz_records")
    suspend fun clearQuizRecords()

    @Query("SELECT * FROM completed_lessons ORDER BY completedAt DESC")
    fun getAllCompletedLessons(): Flow<List<CompletedLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markLessonCompleted(lesson: CompletedLessonEntity)

    @Query("DELETE FROM completed_lessons WHERE topicId = :topicId")
    suspend fun unmarkLessonCompleted(topicId: String)

    @Query("DELETE FROM completed_lessons")
    suspend fun clearCompletedLessons()

    @Query("SELECT * FROM math_solved_records ORDER BY timestamp DESC")
    fun getAllMathSolved(): Flow<List<MathSolvedEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMathSolved(record: MathSolvedEntity)

    @Query("DELETE FROM math_solved_records")
    suspend fun clearMathSolved()
}

@Database(
    entities = [
        QuizRecordEntity::class,
        CompletedLessonEntity::class,
        MathSolvedEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SmartShikkhaDatabase : RoomDatabase() {
    abstract fun smartShikkhaDao(): SmartShikkhaDao

    companion object {
        @Volatile
        private var INSTANCE: SmartShikkhaDatabase? = null

        fun getInstance(context: Context): SmartShikkhaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SmartShikkhaDatabase::class.java,
                    "smart_shikkha_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

private val Context.studentPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "smart_shikkha_prefs"
)

class StudentPreferencesStore(private val context: Context) {
    private object Keys {
        val SELECTED_CLASS = intPreferencesKey("selected_class")
        val LANGUAGE_CODE = stringPreferencesKey("language_code")
    }

    val selectedClass: Flow<Int> = context.studentPreferencesDataStore.data.map { prefs ->
        (prefs[Keys.SELECTED_CLASS] ?: 5).coerceIn(1, 10)
    }

    val language: Flow<AppLanguage> = context.studentPreferencesDataStore.data.map { prefs ->
        if (prefs[Keys.LANGUAGE_CODE] == AppLanguage.BENGALI.code) {
            AppLanguage.BENGALI
        } else {
            AppLanguage.ENGLISH
        }
    }

    suspend fun setSelectedClass(classLevel: Int) {
        context.studentPreferencesDataStore.edit { prefs ->
            prefs[Keys.SELECTED_CLASS] = classLevel.coerceIn(1, 10)
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.studentPreferencesDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE_CODE] = language.code
        }
    }
}
