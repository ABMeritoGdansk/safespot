package pl.safespot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import pl.safespot.data.IntroStore
import pl.safespot.ui.MapScreen
import pl.safespot.ui.MapViewModel
import pl.safespot.ui.StartScreen
import pl.safespot.ui.theme.SafeSpotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SafeSpotTheme {
                val intro = remember { IntroStore(this@MainActivity) }
                val mapViewModel: MapViewModel = viewModel()
                val mapState by mapViewModel.state.collectAsStateWithLifecycle()
                var showIntro by rememberSaveable { mutableStateOf(!intro.seen()) }
                if (showIntro) {
                    if (intro.seen()) {
                        BackHandler { showIntro = false }
                    }
                    StartScreen(
                        continueLabel = if (intro.seen()) R.string.start_back else R.string.start_open_map,
                        grantName = mapState.grantName,
                        onContinue = {
                            intro.markSeen()
                            showIntro = false
                        },
                    )
                } else {
                    MapScreen(viewModel = mapViewModel, onInfo = { showIntro = true })
                }
            }
        }
    }
}
