package spog.krsna.repforge.ui.screens.active

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import spog.krsna.repforge.ui.components.LoadingIndicator
import spog.krsna.repforge.ui.components.RepForgePrimaryButton
import spog.krsna.repforge.ui.components.RepForgeOutlinedButton
import spog.krsna.repforge.ui.components.RepForgeTopBar
import spog.krsna.repforge.ui.components.StatChip
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.BackgroundBase
import spog.krsna.repforge.ui.theme.BackgroundCard
import spog.krsna.repforge.ui.theme.BackgroundSurface
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.CardTitleStyle
import spog.krsna.repforge.ui.theme.SageGreen
import spog.krsna.repforge.ui.theme.ShapeCardLarge
import spog.krsna.repforge.ui.theme.ShapeListThumb
import spog.krsna.repforge.ui.theme.StatChipLevel
import spog.krsna.repforge.ui.theme.TextPrimary
import spog.krsna.repforge.ui.theme.TextSecondary
import spog.krsna.repforge.ui.theme.TextTertiary

@Composable
fun ActiveSessionScreen(
    sessionId: Long,
    programId: Long,
    onSessionDone: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: ActiveSessionViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ActiveSessionEvent.Load(sessionId, programId))
        viewModel.effect.collect { effect ->
            when (effect) {
                ActiveSessionEffect.NavigateHome -> onSessionDone()
                ActiveSessionEffect.NavigateBack -> onNavigateBack()
            }
        }
    }

    Scaffold(
        topBar = {
            RepForgeTopBar(
                title          = "Workout",
                onNavigateBack = onNavigateBack,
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
                state.exercises.isEmpty() -> {
                    Text(
                        text     = "No exercises in this program.",
                        style    = BodyStyle,
                        color    = TextSecondary,
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
                else -> {
                    val pe  = state.exercises[state.currentIndex]
                    val ex  = state.exerciseDetails[pe.exerciseId]
                    val completedSetsCount = state.completedSets[pe.exerciseId] ?: 0
                    val progress = (state.currentIndex + 1).toFloat() / state.exercises.size

                    var reps   by remember(state.currentIndex) { mutableIntStateOf(pe.reps) }
                    var weight by remember(state.currentIndex) { mutableFloatStateOf(0f) }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                    ) {
                        // ── Progress bar ─────────────────────────────────────
                        LinearProgressIndicator(
                            progress     = { progress },
                            modifier     = Modifier.fillMaxWidth(),
                            color        = Amber,
                            trackColor   = BackgroundSurface,
                        )

                        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                            // Exercise counter
                            Row(
                                modifier              = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment     = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text  = "Exercise ${state.currentIndex + 1} / ${state.exercises.size}",
                                    style = BodyStyle,
                                    color = TextSecondary,
                                )
                                StatChip(
                                    label           = "$completedSetsCount / ${pe.sets} sets",
                                    backgroundColor = if (completedSetsCount >= pe.sets) SageGreen
                                                      else StatChipLevel,
                                    textColor       = TextPrimary,
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Exercise name
                            Text(
                                text  = ex?.name?.lowercase()?.replaceFirstChar { it.uppercase() }
                                    ?: pe.exerciseId,
                                style = CardTitleStyle,
                                color = TextPrimary,
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // GIF
                            if (!ex?.gifUrl.isNullOrBlank()) {
                                AsyncImage(
                                    model              = ex!!.gifUrl,
                                    contentDescription = ex.name,
                                    contentScale       = ContentScale.Fit,
                                    modifier           = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1.5f)
                                        .clip(ShapeCardLarge)
                                        .background(BackgroundSurface),
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                            }

                            // Set target chips
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                StatChip(label = "${pe.sets} sets")
                                StatChip(label = "${pe.reps} reps")
                                StatChip(label = "${pe.restSeconds}s rest")
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            // Input: reps + weight
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                OutlinedTextField(
                                    value         = reps.toString(),
                                    onValueChange = { reps = it.toIntOrNull() ?: 0 },
                                    label         = { Text("Reps", style = BodyStyle) },
                                    singleLine    = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    colors        = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor   = Amber,
                                        unfocusedBorderColor = TextTertiary,
                                        focusedTextColor     = TextPrimary,
                                        unfocusedTextColor   = TextPrimary,
                                        focusedContainerColor   = BackgroundCard,
                                        unfocusedContainerColor = BackgroundCard,
                                    ),
                                    shape    = ShapeListThumb,
                                    modifier = Modifier.weight(1f),
                                )
                                OutlinedTextField(
                                    value         = if (weight == 0f) "" else weight.toString(),
                                    onValueChange = { weight = it.toFloatOrNull() ?: 0f },
                                    label         = { Text("kg", style = BodyStyle) },
                                    singleLine    = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    colors        = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor   = Amber,
                                        unfocusedBorderColor = TextTertiary,
                                        focusedTextColor     = TextPrimary,
                                        unfocusedTextColor   = TextPrimary,
                                        focusedContainerColor   = BackgroundCard,
                                        unfocusedContainerColor = BackgroundCard,
                                    ),
                                    shape    = ShapeListThumb,
                                    modifier = Modifier.weight(1f),
                                )
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            // Complete set CTA
                            RepForgePrimaryButton(
                                text    = "Complete Set ${completedSetsCount + 1}",
                                onClick = {
                                    viewModel.onEvent(
                                        ActiveSessionEvent.CompleteSet(
                                            exerciseId = pe.exerciseId,
                                            setNumber  = completedSetsCount + 1,
                                            reps       = reps,
                                            weightKg   = weight,
                                        )
                                    )
                                },
                                enabled = completedSetsCount < pe.sets,
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Nav row
                            Row(
                                modifier              = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment     = Alignment.CenterVertically,
                            ) {
                                IconButton(
                                    onClick  = { viewModel.onEvent(ActiveSessionEvent.PreviousExercise) },
                                    enabled  = state.currentIndex > 0,
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Previous",
                                        tint = if (state.currentIndex > 0) Amber else TextTertiary,
                                    )
                                }
                                Text(
                                    text      = ex?.bodyParts?.firstOrNull()
                                        ?.lowercase()?.replaceFirstChar { it.uppercase() } ?: "",
                                    style     = BodyStyle,
                                    color     = TextSecondary,
                                    textAlign = TextAlign.Center,
                                    modifier  = Modifier.weight(1f),
                                )
                                IconButton(
                                    onClick  = { viewModel.onEvent(ActiveSessionEvent.NextExercise) },
                                    enabled  = state.currentIndex < state.exercises.size - 1,
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "Next",
                                        tint = if (state.currentIndex < state.exercises.size - 1)
                                            Amber else TextTertiary,
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            RepForgeOutlinedButton(
                                text    = "Finish Workout",
                                onClick = { viewModel.onEvent(ActiveSessionEvent.FinishSession) },
                            )

                            Spacer(modifier = Modifier.height(32.dp))
                        }
                    }
                }
            }
        }
    }
}
