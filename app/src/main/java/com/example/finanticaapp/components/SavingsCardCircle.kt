package com.example.finanticaapp.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme

@Composable
fun SavingsCircleProgress(
    progress: Float,
    percentageText: String,
    modifier: Modifier = Modifier,
    size: Dp = 80.dp,
    strokeWidth: Dp = 6.5.dp
) {
    val colors = AppTheme.colors

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(size)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = strokeWidth.toPx()

            val arcTopLeft = Offset(strokePx / 2, strokePx / 2)
            val arcSize = Size(
                width = this.size.width - strokePx,
                height = this.size.height - strokePx
            )

            drawArc(
                color = colors.trackBg,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(width = strokePx)
            )

            val gradientBrush = Brush.sweepGradient(
                listOf(
                    colors.accentSecondary,
                    colors.accentPrimary,
                    colors.accentPrimary,
                    colors.accentSecondary
                )
            )

            drawArc(
                brush = gradientBrush,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(
                    width = strokePx,
                    cap = StrokeCap.Round
                )
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = percentageText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = AppLocalization.strings.savedBadge,
                fontSize = 8.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textSecondary,
                letterSpacing = 0.5.sp
            )
        }
    }
}

@Preview
@Composable
fun CirclePreview() {
    SavingsCircleProgress(
        progress = 0.72f,
        percentageText = "72%"
    )
}
