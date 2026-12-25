package com.example.finanticaapp.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode

@Composable
fun AppBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val colors = AppTheme.colors

    val baseModifier = if (colors.mode == AppThemeMode.LIGHT) {
        modifier
            .fillMaxSize()
            .clipToBounds()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFC0CFE5), // Dark cool grey-slate
                        Color(0xFFE3DBE3), // Soft muted lavender
                        Color(0xFFF5F6FC)  // Crisp airy white
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(900f, 1900f)
                )
            )
    } else {
        modifier
            .fillMaxSize()
            .clipToBounds()
            .background(color = colors.screenBg)
    }

    Box(modifier = baseModifier) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(scaleX = 1.25f, scaleY = 1.25f)
        ) {
            val height = size.height
            val width = size.width

            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        colors.glowPrimary,
                        colors.glowPrimary.copy(alpha = colors.glowPrimary.alpha * 0.45f),
                        Color.Transparent
                    ),
                    center = Offset(x = 0f, y = height * 0.85f)
                )
            )

            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        colors.glowSecondary,
                        colors.glowSecondary.copy(alpha = colors.glowSecondary.alpha * 0.5f),
                        Color.Transparent
                    ),
                    center = Offset(x = width, y = height * 0.15f)
                )
            )
        }
        content()
    }
}

@Preview(showBackground = true)
@Composable
fun BackgroundPreview() {
    AppBackground { }
}
