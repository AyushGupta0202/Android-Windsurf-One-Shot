package spog.krsna.repforge.ui.screens.browser

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import spog.krsna.repforge.ui.components.ExerciseCard
import spog.krsna.repforge.ui.components.LoadingIndicator
import spog.krsna.repforge.ui.components.RepForgeChip
import spog.krsna.repforge.ui.components.RepForgeTextField
import spog.krsna.repforge.ui.components.RepForgeTopBar
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.BackgroundBase
import spog.krsna.repforge.ui.theme.SageGreen

@Composable
fun ExerciseBrowserScreen(
    programId: Long,
    currentCount: Int,
    onNavigateBack: () -> Unit,
    viewModel: ExerciseBrowserViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ExerciseBrowserEvent.Load(programId, currentCount))
        viewModel.effect.collect { effect ->
            when (effect) {
                ExerciseBrowserEffect.NavigateBack -> onNavigateBack()
            }
        }
    }

    val listState = rememberLazyListState()
    val shouldLoadMore by remember {
        derivedStateOf {
            val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisible >= listState.layoutInfo.totalItemsCount - 4
        }
    }
    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore) viewModel.onEvent(ExerciseBrowserEvent.LoadMore)
    }

    Scaffold(
        topBar = {
            RepForgeTopBar(
                title          = if (programId > 0) "Add Exercises" else "Exercise Library",
                onNavigateBack = onNavigateBack,
            )
        },
        containerColor = BackgroundBase,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundBase)
                .padding(padding),
        ) {
            RepForgeTextField(
                value         = state.searchQuery,
                onValueChange = { viewModel.onEvent(ExerciseBrowserEvent.SearchChanged(it)) },
                placeholder   = "Search exercises…",
                leadingIcon   = { Icon(Icons.Default.Search, null, tint = Amber) },
                modifier      = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )

            if (state.bodyParts.isNotEmpty()) {
                LazyRow(
                    contentPadding      = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier            = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                ) {
                    items(state.bodyParts) { bp ->
                        RepForgeChip(
                            label    = bp.lowercase().replaceFirstChar { it.uppercase() },
                            selected = state.selectedBodyPart == bp,
                            onClick  = {
                                viewModel.onEvent(
                                    ExerciseBrowserEvent.FilterBodyPart(
                                        if (state.selectedBodyPart == bp) null else bp
                                    )
                                )
                            },
                        )
                    }
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when {
                    state.isLoading -> LoadingIndicator()
                    else -> LazyColumn(
                        state               = listState,
                        contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(state.exercises, key = { it.exerciseId }) { exercise ->
                            val added = exercise.exerciseId in state.addedExerciseIds
                            ExerciseCard(
                                exercise = exercise,
                                onClick  = {},
                                trailingContent = if (programId > 0) ({
                                    IconButton(
                                        onClick  = {
                                            viewModel.onEvent(
                                                ExerciseBrowserEvent.AddExercise(exercise)
                                            )
                                        },
                                        enabled = !added,
                                    ) {
                                        Icon(
                                            imageVector = if (added) Icons.Default.Check
                                                          else Icons.Default.Add,
                                            contentDescription = null,
                                            tint = if (added) SageGreen else Amber,
                                        )
                                    }
                                }) else null,
                            )
                        }
                        if (state.isLoadingMore) {
                            item {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier         = Modifier.fillMaxWidth().padding(16.dp),
                                ) {
                                    CircularProgressIndicator(color = Amber, strokeWidth = 2.dp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
