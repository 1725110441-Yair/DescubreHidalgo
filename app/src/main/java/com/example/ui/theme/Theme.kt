package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = ForestGreenDark,
    onPrimary = OnForestGreenDark,
    primaryContainer = ForestContainerDark,
    onPrimaryContainer = OnForestContainerDark,
    secondary = TerracottaDark,
    onSecondary = OnTerracottaDark,
    secondaryContainer = TerracottaContainerDark,
    onSecondaryContainer = OnTerracottaContainerDark,
    tertiary = ThermalTurquoiseDark,
    onTertiary = OnThermalTurquoiseDark,
    tertiaryContainer = ThermalContainerDark,
    onTertiaryContainer = OnThermalContainerDark,
    background = SilverBackgroundDark,
    onBackground = OnSilverBackgroundDark,
    surface = SilverSurfaceDark,
    onSurface = OnSilverSurfaceDark,
    surfaceVariant = SilverSurfaceVariantDark,
    onSurfaceVariant = OnSilverSurfaceVariantDark,
    outline = SilverOutlineDark,
    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreenLight,
    onPrimary = OnForestGreenLight,
    primaryContainer = ForestContainerLight,
    onPrimaryContainer = OnForestContainerLight,
    secondary = TerracottaLight,
    onSecondary = OnTerracottaLight,
    secondaryContainer = TerracottaContainerLight,
    onSecondaryContainer = OnTerracottaContainerLight,
    tertiary = ThermalTurquoiseLight,
    onTertiary = OnThermalTurquoiseLight,
    tertiaryContainer = ThermalContainerLight,
    onTertiaryContainer = OnThermalContainerLight,
    background = SilverBackgroundLight,
    onBackground = OnSilverBackgroundLight,
    surface = SilverSurfaceLight,
    onSurface = OnSilverSurfaceLight,
    surfaceVariant = SilverSurfaceVariantLight,
    onSurfaceVariant = OnSilverSurfaceVariantLight,
    outline = SilverOutlineLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight
)

val HidalgoShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DescubreHidalgoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = HidalgoShapes,
        content = content
    )
}
