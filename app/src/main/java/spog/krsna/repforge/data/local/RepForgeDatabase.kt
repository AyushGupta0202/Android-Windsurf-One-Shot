package spog.krsna.repforge.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import spog.krsna.repforge.data.local.dao.ExerciseDao
import spog.krsna.repforge.data.local.dao.SessionDao
import spog.krsna.repforge.data.local.dao.WorkoutProgramDao
import spog.krsna.repforge.data.local.entity.CachedExerciseEntity
import spog.krsna.repforge.data.local.entity.ProgramExerciseEntity
import spog.krsna.repforge.data.local.entity.SessionSetEntity
import spog.krsna.repforge.data.local.entity.WorkoutProgramEntity
import spog.krsna.repforge.data.local.entity.WorkoutSessionEntity

@Database(
    entities = [
        CachedExerciseEntity::class,
        WorkoutProgramEntity::class,
        ProgramExerciseEntity::class,
        WorkoutSessionEntity::class,
        SessionSetEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class RepForgeDatabase : RoomDatabase() {
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutProgramDao(): WorkoutProgramDao
    abstract fun sessionDao(): SessionDao
}
