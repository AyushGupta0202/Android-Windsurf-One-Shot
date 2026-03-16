package spog.krsna.repforge.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import spog.krsna.repforge.ui.components.RepForgePrimaryButton
import spog.krsna.repforge.ui.components.RepForgeSecondaryButton
import spog.krsna.repforge.ui.components.StatChip
import spog.krsna.repforge.ui.theme.Amber
import spog.krsna.repforge.ui.theme.BackgroundBase
import spog.krsna.repforge.ui.theme.BackgroundCard
import spog.krsna.repforge.ui.theme.BodyStyle
import spog.krsna.repforge.ui.theme.DisplayStyle
import spog.krsna.repforge.ui.theme.HeroGradientStart
import spog.krsna.repforge.ui.theme.LabelStyle
import spog.krsna.repforge.ui.theme.SectionTitleStyle
import spog.krsna.repforge.ui.theme.ShapeCard
import spog.krsna.repforge.ui.theme.ShapeCardLarge
import spog.krsna.repforge.ui.theme.StatChipKcal
import spog.krsna.repforge.ui.theme.TextPrimary
import spog.krsna.repforge.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    onNavigateToPrograms: () -> Unit,
    onNavigateToBrowser: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                HomeEffect.GoToPrograms -> onNavigateToPrograms()
                HomeEffect.GoToBrowser  -> onNavigateToBrowser()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundBase)
            .verticalScroll(rememberScrollState()),
    ) {
        // ── Hero header ──────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(HeroGradientStart, ShapeCardLarge)
                .padding(horizontal = 24.dp, vertical = 36.dp),
        ) {
            Column {
                Text(text = "RepForge", style = DisplayStyle, color = Amber)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text  = "Forge your reps.\nOwn the session.",
                    style = BodyStyle,
                    color = TextSecondary,
                )
                Spacer(modifier = Modifier.height(16.dp))
                if (!state.isLoading) {
                    StatChip(
                        label           = "${state.programCount} programs",
                        backgroundColor = StatChipKcal,
                        textColor       = TextPrimary,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ── Quick actions ─────────────────────────────────────────────────────
        Text(
            text     = "Quick Actions",
            style    = SectionTitleStyle,
            color    = TextPrimary,
            modifier = Modifier.padding(horizontal = 20.dp),
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier              = Modifier.padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ActionCard(
                icon     = Icons.Default.PlayArrow,
                label    = "My Programs",
                subtitle = "Start or edit workouts",
                onClick  = { viewModel.onEvent(HomeEvent.NavigateToPrograms) },
                modifier = Modifier.weight(1f),
            )
            ActionCard(
                icon     = Icons.Default.Search,
                label    = "Browse Exercises",
                subtitle = "Explore the library",
                onClick  = { viewModel.onEvent(HomeEvent.NavigateToBrowser) },
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // ── CTA ──────────────────────────────────────────────────────────────
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            RepForgePrimaryButton(
                text    = "View All Programs",
                onClick = { viewModel.onEvent(HomeEvent.NavigateToPrograms) },
            )
            Spacer(modifier = Modifier.height(12.dp))
            RepForgeSecondaryButton(
                text    = "Browse Exercises",
                onClick = { viewModel.onEvent(HomeEvent.NavigateToBrowser) },
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun ActionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick   = onClick,
        shape     = ShapeCard,
        colors    = CardDefaults.cardColors(containerColor = BackgroundCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier  = modifier,
    ) {
        Column(
            modifier            = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector        = icon,
                contentDescription = null,
                tint               = Amber,
                modifier           = Modifier.size(28.dp),
            )
            Text(text = label,    style = LabelStyle,  color = TextPrimary)
            Text(text = subtitle, style = BodyStyle,   color = TextSecondary)
        }
    }
}
