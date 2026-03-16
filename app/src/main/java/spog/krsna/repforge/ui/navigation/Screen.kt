package spog.krsna.repforge.ui.navigation

sealed class Screen(val route: String) {
    data object Splash         : Screen("splash")
    data object Home           : Screen("home")
    data object ProgramsList   : Screen("programs_list")
    data object ProgramBuilder : Screen("program_builder")
    data object ExerciseBrowser : Screen("exercise_browser/{programId}/{currentCount}") {
        fun createRoute(programId: Long, currentCount: Int) =
            "exercise_browser/$programId/$currentCount"
    }
    data object ProgramDetail  : Screen("program_detail/{programId}") {
        fun createRoute(programId: Long) = "program_detail/$programId"
    }
    data object ActiveSession  : Screen("active_session/{sessionId}/{programId}") {
        fun createRoute(sessionId: Long, programId: Long) =
            "active_session/$sessionId/$programId"
    }
}
