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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SavingsCircleProgress(
    progress: Float,          // Значение от 0.0f до 1.0f (например 0.72f)
    percentageText: String,   // Текст "72%"
    modifier: Modifier = Modifier,
    size: Dp = 80.dp,         // Размер всего круга
    strokeWidth: Dp = 6.5.dp  // Толщина кольца
) {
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
                color = Color(0xFF1E2230),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(width = strokePx)
            )

            val gradientBrush = Brush.sweepGradient(
                listOf(
                    Color(0xFFA67FEF),
                    Color(0xFF0091A5),
                    Color(0xFF03D68C),
                    Color(0xFF03D68C),
                    Color(0xFFB191E7),

                    )
            )

            drawArc(
                brush = gradientBrush,
                startAngle = -90f,              // Начинаем строго сверху (12 часов)
                sweepAngle = 360f * progress,   // Длина дуги пропорциональна прогрессу
                useCenter = false,              // Оставляем кольцом, а не пирогом
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(
                    width = strokePx,
                    cap = StrokeCap.Round       // Мягкие скругленные концы линии
                )
            )
        }

        // СЛОЙ 2: ТЕКСТ ПО ЦЕНТРУ
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = percentageText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "SAVED",
                fontSize = 8.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF7A7E8D),
                letterSpacing = 0.5.sp
            )
        }
    }
}
@Preview()
@Composable
fun CirclePreview(){
    SavingsCircleProgress(
        progress = 0.72f,
        percentageText = "72%"
    )

}