package spog.krsna.repforge.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import spog.krsna.repforge.ui.components.EmptyState
import spog.krsna.repforge.ui.components.ExerciseListItem
import spog.krsna.repforge.ui.components.LoadingIndicator
import spog.krsna.repforge.ui.components.RepForgePrimaryButton
import spog.krsna.repforge.ui.components.RepForgeSecondaryButton
import spog.krsna.repforge.ui.components.RepForgeTopBar
import spog.krsna.repforge.ui.theme.BackgroundBase
import spog.krsna.repforge.ui.theme.BackgroundSurface
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.LevelAdvanced
import spog.krsna.repforge.ui.theme.TextSecondary

@Composable
fun ProgramDetailScreen(
    programId: Long,
    onNavigateBack: () -> Unit,
    onStartSession: (Long) -> Unit,
    onAddExercise: (Int) -> Unit,
    viewModel: ProgramDetailViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(programId) {
        viewModel.onEvent(ProgramDetailEvent.Load(programId))
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProgramDetailEffect.NavigateToSession         -> onStartSession(effect.sessionId)
                is ProgramDetailEffect.NavigateToExerciseBrowser -> onAddExercise(effect.count)
                ProgramDetailEffect.NavigateBack                  -> onNavigateBack()
            }
        }
    }

    Scaffold(
        topBar = {
            RepForgeTopBar(
                title          = state.program?.name ?: "Program",
                onNavigateBack = onNavigateBack,
                actions        = {
                    IconButton(
                        onClick = {
                            viewModel.onEvent(
                                ProgramDetailEvent.AddExercise(state.exercises.size)
                            )
                        }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add exercise")
                    }
                },
            )
        },
        containerColor = BackgroundBase,
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundBase)
                .padding(padding),
        ) {
            when {
                state.isLoading -> LoadingIndicator()
                else -> Column(modifier = Modifier.fillMaxSize()) {
                    if (state.exercises.isEmpty()) {
                        EmptyState(
                            icon     = Icons.Default.List,
                            title    = "No exercises yet",
                            subtitle = "Tap + to add exercises to this program.",
                            modifier = Modifier.weight(1f),
                        )
                    } else {
                        LazyColumn(
                            modifier       = Modifier.weight(1f),
                            contentPadding = PaddingValues(vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            itemsIndexed(
                                state.exercises,
                                key = { _, pe -> pe.id },
                            ) { _, pe ->
                                val ex = state.exerciseDetails[pe.exerciseId]
                                ExerciseListItem(
                                    programExercise = pe,
                                    exerciseName    = ex?.name ?: pe.exerciseId,
                                    gifUrl          = ex?.gifUrl ?: "",
                                    trailingContent = {
                                        IconButton(
                                            onClick = {
                                                viewModel.onEvent(
                                                    ProgramDetailEvent.RemoveExercise(pe.id)
                                                )
                                            }
                                        ) {
                                            Icon(
                                                Icons.Default.Delete,
                                                contentDescription = "Remove",
                                                tint = LevelAdvanced,
                                            )
                                        }
                                    },
                                )
                                HorizontalDivider(color = BackgroundSurface, thickness = 1.dp)
                            }
                        }
                    }

                    if (state.program?.description?.isNotBlank() == true) {
                        Text(
                            text     = state.program!!.description,
                            style    = BodyStyle,
                            color    = TextSecondary,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        RepForgePrimaryButton(
                            text    = "Start Workout",
                            onClick = { viewModel.onEvent(ProgramDetailEvent.StartSession) },
                            enabled = state.exercises.isNotEmpty(),
                        )
                        RepForgeSecondaryButton(
                            text    = "Add Exercises",
                            onClick = {
                                viewModel.onEvent(
                                    ProgramDetailEvent.AddExercise(state.exercises.size)
                                )
                            },
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}
