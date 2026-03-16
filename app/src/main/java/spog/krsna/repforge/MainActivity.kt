package spog.krsna.repforge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import spog.krsna.repforge.ui.navigation.RepForgeNavGraph
import spog.krsna.repforge.ui.theme.RepForgeTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RepForgeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RepForgeNavGraph()
                }
            }
        }
    }
}