package spog.krsna.repforge.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import spog.krsna.repforge.data.local.RepForgeDatabase
import spog.krsna.repforge.data.local.dao.ExerciseDao
import spog.krsna.repforge.data.local.dao.SessionDao
import spog.krsna.repforge.data.local.dao.WorkoutProgramDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RepForgeDatabase =
        Room.databaseBuilder(
            context,
            RepForgeDatabase::class.java,
            "repforge.db",
        ).build()

    @Provides
    fun provideExerciseDao(db: RepForgeDatabase): ExerciseDao = db.exerciseDao()

    @Provides
    fun provideWorkoutProgramDao(db: RepForgeDatabase): WorkoutProgramDao = db.workoutProgramDao()

    @Provides
    fun provideSessionDao(db: RepForgeDatabase): SessionDao = db.sessionDao()
}
