package eu.clearsum.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** The color names of the calculator screen; the values come from the shared scheme in ClearScheme.kt. */
data class ClearColors(
    val page: Color,
    val raised: Color,
    val tint: Color,
    val soft: Color,
    val action: Color,
    val onAction: Color,
    val heading: Color,
    val body: Color,
    val mark: Color,
    val error: Color,
    /** Thin lines between the keys. */
    val line: Color,
)

private fun ColorScheme.toClearColors(raised: Color, line: Color) = ClearColors(
    page = background, raised = raised, tint = tertiaryContainer, soft = surfaceContainerHighest,
    action = primary, onAction = onPrimary, heading = onSurface, body = onSurfaceVariant,
    mark = tertiary, error = error, line = line,
)

private val Light = ClearLight.toClearColors(raised = ClearLight.surfaceContainerLowest, line = ClearLight.outlineVariant)
private val Dark = ClearDark.toClearColors(raised = ClearDark.surfaceContainerHigh, line = ClearDark.background)

val LocalClearColors = staticCompositionLocalOf { Light }

@Composable
fun ClearSumTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalClearColors provides if (darkTheme) Dark else Light) {
        MaterialTheme(colorScheme = if (darkTheme) ClearDark else ClearLight, content = content)
    }
}
