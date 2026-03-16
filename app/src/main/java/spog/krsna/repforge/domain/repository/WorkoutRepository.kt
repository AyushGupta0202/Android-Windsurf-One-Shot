package spog.krsna.repforge.domain.repository

import kotlinx.coroutines.flow.Flow
import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.domain.model.SessionSet
import spog.krsna.repforge.domain.model.WorkoutProgram
import spog.krsna.repforge.domain.model.WorkoutSession

interface WorkoutRepository {
    fun getPrograms(): Flow<List<WorkoutProgram>>
    suspend fun getProgramById(id: Long): WorkoutProgram?
    suspend fun createProgram(program: WorkoutProgram): Long
    suspend fun updateProgram(program: WorkoutProgram)
    suspend fun deleteProgram(program: WorkoutProgram)

    suspend fun getExercisesForProgram(programId: Long): List<ProgramExercise>
    fun observeExercisesForProgram(programId: Long): Flow<List<ProgramExercise>>
    suspend fun addExerciseToProgram(programExercise: ProgramExercise): Long
    suspend fun updateProgramExercise(programExercise: ProgramExercise)
    suspend fun removeExerciseFromProgram(programExerciseId: Long)
    suspend fun reorderProgramExercises(programId: Long, ordered: List<ProgramExercise>)

    suspend fun startSession(programId: Long): Long
    suspend fun getSessionById(id: Long): WorkoutSession?
    suspend fun completeSet(set: SessionSet): Long
    suspend fun completedSetCount(sessionId: Long, exerciseId: String): Int
    suspend fun finishSession(sessionId: Long)
    suspend fun getSetsForSession(sessionId: Long): List<SessionSet>
}
