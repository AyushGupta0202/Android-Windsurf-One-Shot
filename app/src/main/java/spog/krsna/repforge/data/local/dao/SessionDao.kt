package spog.krsna.repforge.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import spog.krsna.repforge.data.local.entity.SessionSetEntity
import spog.krsna.repforge.data.local.entity.WorkoutSessionEntity

@Dao
interface SessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: WorkoutSessionEntity): Long

    @Update
    suspend fun updateSession(session: WorkoutSessionEntity)

    @Query("SELECT * FROM workout_sessions WHERE id = :id")
    suspend fun getSessionById(id: Long): WorkoutSessionEntity?

    @Query("SELECT * FROM workout_sessions WHERE programId = :programId ORDER BY startedAt DESC")
    fun getSessionsForProgram(programId: Long): Flow<List<WorkoutSessionEntity>>

    @Query("SELECT * FROM workout_sessions WHERE isCompleted = 0 ORDER BY startedAt DESC LIMIT 1")
    suspend fun getActiveSession(): WorkoutSessionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSet(set: SessionSetEntity): Long

    @Query("SELECT * FROM session_sets WHERE sessionId = :sessionId ORDER BY exerciseId, setNumber")
    suspend fun getSetsForSession(sessionId: Long): List<SessionSetEntity>

    @Query("SELECT * FROM session_sets WHERE sessionId = :sessionId AND exerciseId = :exerciseId ORDER BY setNumber")
    suspend fun getSetsForExercise(sessionId: Long, exerciseId: String): List<SessionSetEntity>

    @Query("SELECT COUNT(*) FROM session_sets WHERE sessionId = :sessionId AND exerciseId = :exerciseId")
    suspend fun completedSetCount(sessionId: Long, exerciseId: String): Int
}
