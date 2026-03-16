package spog.krsna.repforge.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import spog.krsna.repforge.data.local.entity.CachedExerciseEntity

@Dao
interface ExerciseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(exercises: List<CachedExerciseEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(exercise: CachedExerciseEntity)

    @Query("SELECT * FROM cached_exercises WHERE exerciseId = :id")
    suspend fun getById(id: String): CachedExerciseEntity?

    @Query("SELECT * FROM cached_exercises ORDER BY name ASC LIMIT :limit OFFSET :offset")
    suspend fun getAll(limit: Int, offset: Int): List<CachedExerciseEntity>

    @Query("SELECT * FROM cached_exercises WHERE exerciseId IN (:ids)")
    suspend fun getByIds(ids: List<String>): List<CachedExerciseEntity>

    @Query("DELETE FROM cached_exercises WHERE cachedAt < :expiryTime")
    suspend fun deleteExpired(expiryTime: Long)

    @Query("SELECT COUNT(*) FROM cached_exercises")
    suspend fun count(): Int
}
