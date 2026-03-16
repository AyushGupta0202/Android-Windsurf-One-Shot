package spog.krsna.repforge.ui.screens.builder

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import spog.krsna.repforge.ui.components.RepForgePrimaryButton
import spog.krsna.repforge.ui.components.RepForgeTextField
import spog.krsna.repforge.ui.components.RepForgeTopBar
import spog.krsna.repforge.ui.theme.BackgroundBase
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.LevelAdvanced
import spog.krsna.repforge.ui.theme.SectionTitleStyle
import spog.krsna.repforge.ui.theme.TextPrimary

@Composable
fun ProgramBuilderScreen(
    onNavigateBack: () -> Unit,
    onProgramCreated: (Long) -> Unit,
    viewModel: ProgramBuilderViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProgramBuilderEffect.NavigateToProgramDetail -> onProgramCreated(effect.programId)
                ProgramBuilderEffect.NavigateBack               -> onNavigateBack()
            }
        }
    }

    Scaffold(
        topBar = {
            RepForgeTopBar(title = "New Program", onNavigateBack = onNavigateBack)
        },
        containerColor = BackgroundBase,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundBase)
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Program Details", style = SectionTitleStyle, color = TextPrimary)
            Spacer(modifier = Modifier.height(16.dp))

            RepForgeTextField(
                value         = state.name,
                onValueChange = { viewModel.onEvent(ProgramBuilderEvent.NameChanged(it)) },
                placeholder   = "e.g. Push Day A",
                label         = "Program Name *",
            )
            if (state.nameError != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = state.nameError!!, style = BodyStyle, color = LevelAdvanced)
            }

            Spacer(modifier = Modifier.height(16.dp))

            RepForgeTextField(
                value         = state.description,
                onValueChange = { viewModel.onEvent(ProgramBuilderEvent.DescriptionChanged(it)) },
                placeholder   = "Optional notes about this program",
                label         = "Description",
                singleLine    = false,
            )

            Spacer(modifier = Modifier.height(32.dp))

            RepForgePrimaryButton(
                text      = "Create Program",
                onClick   = { viewModel.onEvent(ProgramBuilderEvent.Save) },
                isLoading = state.isLoading,
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
