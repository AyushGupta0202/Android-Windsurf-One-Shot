package spog.krsna.repforge.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import spog.krsna.repforge.data.local.dao.SessionDao
import spog.krsna.repforge.data.local.dao.WorkoutProgramDao
import spog.krsna.repforge.data.local.entity.ProgramExerciseEntity
import spog.krsna.repforge.data.local.entity.SessionSetEntity
import spog.krsna.repforge.data.local.entity.WorkoutProgramEntity
import spog.krsna.repforge.data.local.entity.WorkoutSessionEntity
import spog.krsna.repforge.domain.model.ProgramExercise
import spog.krsna.repforge.domain.model.SessionSet
import spog.krsna.repforge.domain.model.WorkoutProgram
import spog.krsna.repforge.domain.model.WorkoutSession
import spog.krsna.repforge.domain.repository.WorkoutRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkoutRepositoryImpl @Inject constructor(
    private val programDao: WorkoutProgramDao,
    private val sessionDao: SessionDao,
) : WorkoutRepository {

    override fun getPrograms(): Flow<List<WorkoutProgram>> =
        programDao.getAllPrograms().map { list -> list.map { it.toDomain() } }

    override suspend fun getProgramById(id: Long): WorkoutProgram? =
        programDao.getProgramById(id)?.toDomain()

    override suspend fun createProgram(program: WorkoutProgram): Long =
        programDao.insertProgram(program.toEntity())

    override suspend fun updateProgram(program: WorkoutProgram) =
        programDao.updateProgram(program.toEntity())

    override suspend fun deleteProgram(program: WorkoutProgram) =
        programDao.deleteProgram(program.toEntity())

    override suspend fun getExercisesForProgram(programId: Long): List<ProgramExercise> =
        programDao.getExercisesForProgram(programId).map { it.toDomain() }

    override fun observeExercisesForProgram(programId: Long): Flow<List<ProgramExercise>> =
        programDao.observeExercisesForProgram(programId).map { list -> list.map { it.toDomain() } }

    override suspend fun addExerciseToProgram(programExercise: ProgramExercise): Long =
        programDao.insertProgramExercise(programExercise.toEntity())

    override suspend fun updateProgramExercise(programExercise: ProgramExercise) =
        programDao.updateProgramExercise(programExercise.toEntity())

    override suspend fun removeExerciseFromProgram(programExerciseId: Long) =
        programDao.deleteProgramExerciseById(programExerciseId)

    override suspend fun reorderProgramExercises(programId: Long, ordered: List<ProgramExercise>) {
        ordered.forEachIndexed { index, exercise ->
            programDao.updateProgramExercise(exercise.copy(orderIndex = index).toEntity())
        }
    }

    override suspend fun startSession(programId: Long): Long =
        sessionDao.insertSession(WorkoutSessionEntity(programId = programId))

    override suspend fun getSessionById(id: Long): WorkoutSession? =
        sessionDao.getSessionById(id)?.toDomain()

    override suspend fun completeSet(set: SessionSet): Long =
        sessionDao.insertSet(set.toEntity())

    override suspend fun completedSetCount(sessionId: Long, exerciseId: String): Int =
        sessionDao.completedSetCount(sessionId, exerciseId)

    override suspend fun finishSession(sessionId: Long) {
        val session = sessionDao.getSessionById(sessionId) ?: return
        sessionDao.updateSession(
            session.copy(completedAt = System.currentTimeMillis(), isCompleted = true)
        )
    }

    override suspend fun getSetsForSession(sessionId: Long): List<SessionSet> =
        sessionDao.getSetsForSession(sessionId).map { it.toDomain() }

    // ── Mappers ───────────────────────────────────────────────────────────────

    private fun WorkoutProgramEntity.toDomain() = WorkoutProgram(
        id = id, name = name, description = description,
        createdAt = createdAt, updatedAt = updatedAt,
    )

    private fun WorkoutProgram.toEntity() = WorkoutProgramEntity(
        id = id, name = name, description = description,
        createdAt = createdAt, updatedAt = updatedAt,
    )

    private fun ProgramExerciseEntity.toDomain() = ProgramExercise(
        id = id, programId = programId, exerciseId = exerciseId,
        sets = sets, reps = reps, restSeconds = restSeconds, orderIndex = orderIndex,
    )

    private fun ProgramExercise.toEntity() = ProgramExerciseEntity(
        id = id, programId = programId, exerciseId = exerciseId,
        sets = sets, reps = reps, restSeconds = restSeconds, orderIndex = orderIndex,
    )

    private fun WorkoutSessionEntity.toDomain() = WorkoutSession(
        id = id, programId = programId,
        startedAt = startedAt, completedAt = completedAt, isCompleted = isCompleted,
    )

    private fun SessionSetEntity.toDomain() = SessionSet(
        id = id, sessionId = sessionId, exerciseId = exerciseId,
        setNumber = setNumber, repsCompleted = repsCompleted,
        weightKg = weightKg, completedAt = completedAt,
    )

    private fun SessionSet.toEntity() = SessionSetEntity(
        id = id, sessionId = sessionId, exerciseId = exerciseId,
        setNumber = setNumber, repsCompleted = repsCompleted,
        weightKg = weightKg, completedAt = completedAt,
    )
}
