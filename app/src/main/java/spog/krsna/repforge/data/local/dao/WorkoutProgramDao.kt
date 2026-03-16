package spog.krsna.repforge.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import spog.krsna.repforge.data.local.entity.ProgramExerciseEntity
import spog.krsna.repforge.data.local.entity.WorkoutProgramEntity

@Dao
interface WorkoutProgramDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgram(program: WorkoutProgramEntity): Long

    @Update
    suspend fun updateProgram(program: WorkoutProgramEntity)

    @Delete
    suspend fun deleteProgram(program: WorkoutProgramEntity)

    @Query("SELECT * FROM workout_programs ORDER BY updatedAt DESC")
    fun getAllPrograms(): Flow<List<WorkoutProgramEntity>>

    @Query("SELECT * FROM workout_programs WHERE id = :id")
    suspend fun getProgramById(id: Long): WorkoutProgramEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgramExercise(exercise: ProgramExerciseEntity): Long

    @Update
    suspend fun updateProgramExercise(exercise: ProgramExerciseEntity)

    @Query("DELETE FROM program_exercises WHERE id = :id")
    suspend fun deleteProgramExerciseById(id: Long)

    @Query("SELECT * FROM program_exercises WHERE programId = :programId ORDER BY orderIndex ASC")
    suspend fun getExercisesForProgram(programId: Long): List<ProgramExerciseEntity>

    @Query("SELECT * FROM program_exercises WHERE programId = :programId ORDER BY orderIndex ASC")
    fun observeExercisesForProgram(programId: Long): Flow<List<ProgramExerciseEntity>>

    @Query("DELETE FROM program_exercises WHERE programId = :programId")
    suspend fun deleteAllExercisesForProgram(programId: Long)

    @Query("SELECT COUNT(*) FROM program_exercises WHERE programId = :programId")
    suspend fun exerciseCountForProgram(programId: Long): Int
}
