package spog.krsna.repforge.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_exercises")
data class CachedExerciseEntity(
    @PrimaryKey val exerciseId: String,
    val name: String,
    val gifUrl: String,
    val targetMusclesJson: String,
    val bodyPartsJson: String,
    val equipmentsJson: String,
    val secondaryMusclesJson: String,
    val instructionsJson: String,
    val cachedAt: Long = System.currentTimeMillis(),
)
