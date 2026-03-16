package spog.krsna.repforge.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import spog.krsna.repforge.ui.screens.active.ActiveSessionScreen
import spog.krsna.repforge.ui.screens.browser.ExerciseBrowserScreen
import spog.krsna.repforge.ui.screens.builder.ProgramBuilderScreen
import spog.krsna.repforge.ui.screens.detail.ProgramDetailScreen
import spog.krsna.repforge.ui.screens.home.HomeScreen
import spog.krsna.repforge.ui.screens.programs.ProgramsListScreen
import spog.krsna.repforge.ui.screens.splash.SplashScreen

private const val TRANSITION_MS = 300

@Composable
fun RepForgeNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController    = navController,
        startDestination = Screen.Splash.route,
        modifier         = modifier,
        enterTransition  = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Start,
                tween(TRANSITION_MS),
            ) + fadeIn(tween(TRANSITION_MS))
        },
        exitTransition   = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Start,
                tween(TRANSITION_MS),
            ) + fadeOut(tween(TRANSITION_MS))
        },
        popEnterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.End,
                tween(TRANSITION_MS),
            ) + fadeIn(tween(TRANSITION_MS))
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.End,
                tween(TRANSITION_MS),
            ) + fadeOut(tween(TRANSITION_MS))
        },
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToPrograms = { navController.navigate(Screen.ProgramsList.route) },
                onNavigateToBrowser  = {
                    navController.navigate(Screen.ExerciseBrowser.createRoute(0L, 0))
                },
            )
        }

        composable(Screen.ProgramsList.route) {
            ProgramsListScreen(
                onProgramClick      = { programId ->
                    navController.navigate(Screen.ProgramDetail.createRoute(programId))
                },
                onCreateNewProgram  = { navController.navigate(Screen.ProgramBuilder.route) },
                onNavigateBack      = { navController.popBackStack() },
            )
        }

        composable(Screen.ProgramBuilder.route) {
            ProgramBuilderScreen(
                onNavigateBack = { navController.popBackStack() },
                onProgramCreated = { programId ->
                    navController.navigate(Screen.ProgramDetail.createRoute(programId)) {
                        popUpTo(Screen.ProgramBuilder.route) { inclusive = true }
                    }
                },
            )
        }

        composable(
            route     = Screen.ExerciseBrowser.route,
            arguments = listOf(
                navArgument("programId")     { type = NavType.LongType },
                navArgument("currentCount")  { type = NavType.IntType },
            ),
        ) { backStack ->
            val programId    = backStack.arguments?.getLong("programId") ?: 0L
            val currentCount = backStack.arguments?.getInt("currentCount") ?: 0
            ExerciseBrowserScreen(
                programId    = programId,
                currentCount = currentCount,
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable(
            route     = Screen.ProgramDetail.route,
            arguments = listOf(navArgument("programId") { type = NavType.LongType }),
        ) { backStack ->
            val programId = backStack.arguments?.getLong("programId") ?: 0L
            ProgramDetailScreen(
                programId      = programId,
                onNavigateBack = { navController.popBackStack() },
                onStartSession = { sessionId ->
                    navController.navigate(
                        Screen.ActiveSession.createRoute(sessionId, programId)
                    )
                },
                onAddExercise  = { count ->
                    navController.navigate(
                        Screen.ExerciseBrowser.createRoute(programId, count)
                    )
                },
            )
        }

        composable(
            route     = Screen.ActiveSession.route,
            arguments = listOf(
                navArgument("sessionId")  { type = NavType.LongType },
                navArgument("programId")  { type = NavType.LongType },
            ),
        ) { backStack ->
            val sessionId = backStack.arguments?.getLong("sessionId") ?: 0L
            val programId = backStack.arguments?.getLong("programId") ?: 0L
            ActiveSessionScreen(
                sessionId      = sessionId,
                programId      = programId,
                onSessionDone  = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() },
            )
        }
    }
}
