package spog.krsna.repforge.ui.screens.programs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import spog.krsna.repforge.ui.components.EmptyState
import spog.krsna.repforge.ui.components.LoadingIndicator
import spog.krsna.repforge.ui.components.ProgramCard
import spog.krsna.repforge.ui.components.RepForgePrimaryButton
import spog.krsna.repforge.ui.components.RepForgeTopBar
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.BackgroundBase
import spog.krsna.repforge.ui.theme.CtaPrimaryLabel

@Composable
fun ProgramsListScreen(
    onProgramClick: (Long) -> Unit,
    onCreateNewProgram: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: ProgramsListViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProgramsListEffect.NavigateToDetail  -> onProgramClick(effect.programId)
                ProgramsListEffect.NavigateToBuilder    -> onCreateNewProgram()
                ProgramsListEffect.NavigateBack         -> onNavigateBack()
            }
        }
    }

    Scaffold(
        topBar = {
            RepForgeTopBar(
                title          = "My Programs",
                onNavigateBack = onNavigateBack,
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick           = { viewModel.onEvent(ProgramsListEvent.CreateNew) },
                containerColor    = Amber,
                contentColor      = CtaPrimaryLabel,
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "New Program")
            }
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
                state.programs.isEmpty() -> EmptyState(
                    icon     = Icons.Default.List,
                    title    = "No programs yet",
                    subtitle = "Create your first workout program to get started.",
                    action   = {
                        RepForgePrimaryButton(
                            text    = "Create Program",
                            onClick = { viewModel.onEvent(ProgramsListEvent.CreateNew) },
                            modifier = Modifier.padding(horizontal = 32.dp),
                        )
                    },
                )
                else -> LazyColumn(
                    contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(state.programs, key = { it.id }) { program ->
                        ProgramCard(
                            program       = program,
                            exerciseCount = state.exerciseCounts[program.id] ?: 0,
                            onClick       = {
                                viewModel.onEvent(ProgramsListEvent.ProgramClick(program.id))
                            },
                        )
                    }
                }
            }
        }
    }
}
