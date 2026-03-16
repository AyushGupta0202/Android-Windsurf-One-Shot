package spog.krsna.repforge.domain.usecase.exercise

import spog.krsna.repforge.domain.repository.ExerciseRepository
import javax.inject.Inject

class GetEquipmentsUseCase @Inject constructor(
    private val repository: ExerciseRepository,
) {
    suspend operator fun invoke(): List<String> = repository.getEquipments()
}
