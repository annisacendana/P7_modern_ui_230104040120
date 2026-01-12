package id.antasari.p7_modern_ui_230104040120.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = BluePrimary,
    onPrimary = SurfaceWhite,

    primaryContainer = BlueContainer,
    onPrimaryContainer = TextPrimary,

    secondary = PurpleAccent,
    onSecondary = SurfaceWhite,

    tertiary = GreenAccent,
    onTertiary = SurfaceWhite,

    error = RedError,
    onError = SurfaceWhite,

    background = SoftGray,
    onBackground = TextPrimary,

    surface = SurfaceWhite,
    onSurface = TextPrimary,

    surfaceVariant = SoftGray,
    onSurfaceVariant = TextSecondary,

    outline = BorderGray
)

private val DarkColors = darkColorScheme(
    primary = BlueLight,
    onPrimary = BackgroundDark,

    primaryContainer = BluePrimary,
    onPrimaryContainer = SurfaceWhite,

    secondary = PurpleAccent,
    onSecondary = BackgroundDark,

    tertiary = GreenAccent,
    onTertiary = BackgroundDark,

    error = RedError,
    onError = BackgroundDark,

    background = BackgroundDark,
    onBackground = OnSurfaceDark,

    surface = SurfaceDark,
    onSurface = OnSurfaceDark,

    surfaceVariant = SurfaceDark,
    onSurfaceVariant = OnSurfaceVariantDark,

    outline = BorderDark
)

@Composable
fun P7ModernUiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)

        darkTheme -> DarkColors
        else -> LightColors
    }

    val activity = context as? Activity
    if (activity != null) {
        val view = activity.window.decorView
        WindowCompat.getInsetsController(activity.window, view)
            .isAppearanceLightStatusBars = !darkTheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
