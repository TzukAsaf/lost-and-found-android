package com.tzukasaf.lostfound.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// The only file that writes Color(0x...). Green is for actions; the yellow tertiaryContainer is only for id tags.

val LightColors = lightColorScheme(
    primary = Color(0xFF1F5C43),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFC4E8D3),
    onPrimaryContainer = Color(0xFF062A1B),
    secondaryContainer = Color(0xFFD5E5DA),
    onSecondaryContainer = Color(0xFF173F2F),
    tertiaryContainer = Color(0xFFF6CF5B),
    onTertiaryContainer = Color(0xFF332600),
    background = Color(0xFFF8FAF8),
    onBackground = Color(0xFF18201C),
    surface = Color(0xFFF8FAF8),
    onSurface = Color(0xFF18201C),
    surfaceContainerLow = Color(0xFFF0F4F1),
    surfaceContainer = Color(0xFFEAF0EC),
    surfaceContainerHigh = Color(0xFFE4EBE6),
    surfaceContainerHighest = Color(0xFFDDE5E0),
    onSurfaceVariant = Color(0xFF47534C),
    outline = Color(0xFF727E77),
    outlineVariant = Color(0xFFCBD5CE),
    error = Color(0xFFB3261E),
)

val DarkColors = darkColorScheme(
    primary = Color(0xFF93D5B3),
    onPrimary = Color(0xFF003824),
    primaryContainer = Color(0xFF1B4F39),
    onPrimaryContainer = Color(0xFFC4E8D3),
    secondaryContainer = Color(0xFF2B4236),
    onSecondaryContainer = Color(0xFFD5E5DA),
    tertiaryContainer = Color(0xFFE0B83F),
    onTertiaryContainer = Color(0xFF2B2000),
    background = Color(0xFF121815),
    onBackground = Color(0xFFDFE5E1),
    surface = Color(0xFF121815),
    onSurface = Color(0xFFDFE5E1),
    surfaceContainerLow = Color(0xFF19211D),
    surfaceContainer = Color(0xFF1E2622),
    surfaceContainerHigh = Color(0xFF28312C),
    surfaceContainerHighest = Color(0xFF323C37),
    onSurfaceVariant = Color(0xFFBECAC2),
    outline = Color(0xFF88948D),
    outlineVariant = Color(0xFF3D4942),
    error = Color(0xFFFFB4AB),
)
