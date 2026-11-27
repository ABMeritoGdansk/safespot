package pl.safespot.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Green = Color(0xFF1B5E20)
private val GreenContainer = Color(0xFFC8E6C9)

private val Colors = lightColorScheme(
    primary = Green,
    primaryContainer = GreenContainer,
    onPrimary = Color.White,
)

@Composable
fun SafeSpotTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Colors, content = content)
}
