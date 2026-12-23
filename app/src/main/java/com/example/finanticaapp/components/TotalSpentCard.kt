package com.example.finanticaapp.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

data class WeeklySpendBar(
    val label: String,
    val amount: Int
)

data class TotalSpentData(
    val title: String = "TOTAL SPENT THIS MONTH",
    val totalAmount: Double = 2480.00,
    val percentageText: String = "12.4%",
    val isLessThanPrevious: Boolean = true,
    val comparisonText: String = "Less than September. Keep it up.",
    val bars: List<WeeklySpendBar> = listOf(
        WeeklySpendBar("1–7", 410),
        WeeklySpendBar("8–14", 620),
        WeeklySpendBar("15–21", 500),
        WeeklySpendBar("22–31", 950)
    )
)

@Composable
fun TotalSpentCard(
    data: TotalSpentData = TotalSpentData(),
    modifier: Modifier = Modifier
) {
    val cardBg = Color(0xFF11121C)
    val cardBorder = Color(0xFF1E2030)
    val cardShape = RoundedCornerShape(24.dp)

    val amountGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFFC4B4FB),
            Color(0xFF9EEAD8),
            Color(0xFF7CECC5)
        )
    )

    val barGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFFC4B4FB),
            Color(0xFF8BEFC9)
        )
    )

    var selectedBarIndex by remember(data.bars) {
        mutableIntStateOf((data.bars.lastIndex).coerceAtLeast(0))
    }

    val maxBarAmount = remember(data.bars) {
        (data.bars.maxOfOrNull { it.amount } ?: 1).coerceAtLeast(1)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(cardBg)
            .border(width = 1.dp, color = cardBorder, shape = cardShape)
            .padding(18.dp)
    ) {
        // 1. Верхний заголовок
        Text(
            text = data.title,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF7A7E8D),
            letterSpacing = 0.6.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        // 2. Сумма с градиентом слева + бейдж процента справа
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = formatSpentCurrency(data.totalAmount),
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                style = TextStyle(brush = amountGradient)
            )

            TrendBadge(
                percentageText = data.percentageText,
                isLess = data.isLessThanPrevious
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // 3. Подзаголовок сравнения
        Text(
            text = data.comparisonText,
            fontSize = 13.sp,
            color = Color(0xFF8C90A0)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 4. График с 3 горизонтальными линиями и 4 столбцами
        if (data.bars.isNotEmpty()) {
            val chartHeight = 132.dp
            val maxBarHeight = 100.dp
            val barShape = RoundedCornerShape(
                topStart = 12.dp,
                topEnd = 12.dp,
                bottomStart = 4.dp,
                bottomEnd = 4.dp
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(chartHeight)
            ) {
                // Фоновые горизонтальные направляющие линии
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val lineColor = Color(0xFF1F2232)
                    val strokePx = 1.dp.toPx()
                    listOf(0.24f, 0.56f, 0.88f).forEach { fraction ->
                        val y = size.height * fraction
                        drawLine(
                            color = lineColor,
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = strokePx
                        )
                    }
                }

                // Столбцы графика
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    data.bars.forEachIndexed { index, bar ->
                        val isSelected = index == selectedBarIndex
                        val heightFraction = (bar.amount.toFloat() / maxBarAmount).coerceIn(0.15f, 1f)
                        val barHeight = maxBarHeight * heightFraction
                        val interactionSource = remember { MutableInteractionSource() }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clickable(
                                    interactionSource = interactionSource,
                                    indication = null
                                ) { selectedBarIndex = index },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Bottom
                        ) {
                            if (isSelected) {
                                Text(
                                    text = formatWholeSpent(bar.amount),
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }

                            Box(
                                modifier = Modifier
                                    .width(46.dp)
                                    .height(barHeight)
                                    .clip(barShape)
                                    .then(
                                        if (isSelected) {
                                            Modifier.background(barGradient)
                                        } else {
                                            Modifier
                                                .background(Color(0xFF28273B))
                                                .border(1.dp, Color(0xFF33324A), barShape)
                                        }
                                    )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Подписи периодов под столбцами
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                data.bars.forEachIndexed { index, bar ->
                    val isSelected = index == selectedBarIndex
                    Text(
                        text = bar.label,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp,
                        color = if (isSelected) Color(0xFFD0D3E2) else Color(0xFF7A7E8D),
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
private fun TrendBadge(
    percentageText: String,
    isLess: Boolean
) {
    val bgColor = if (isLess) Color(0xFF112922) else Color(0xFF2B1822)
    val borderColor = if (isLess) Color(0xFF21523E) else Color(0xFF5A293F)
    val contentColor = if (isLess) Color(0xFF3BE092) else Color(0xFFFF6B8A)

    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(bgColor)
            .border(1.dp, borderColor, CircleShape)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.ArrowOutward,
            contentDescription = null,
            tint = contentColor,
            // ArrowOutward смотрит вверх-вправо (↗); поворот на 90° делает ↘ при снижении трат
            modifier = Modifier
                .size(13.dp)
                .rotate(if (isLess) 90f else 0f)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = percentageText,
            color = contentColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

private fun formatSpentCurrency(amount: Double): String {
    val formatter = NumberFormat.getNumberInstance(Locale.US).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }
    return "$${formatter.format(amount)}"
}

private fun formatWholeSpent(amount: Int): String {
    return "$" + NumberFormat.getNumberInstance(Locale.US).format(amount)
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun TotalSpentCardPreview() {
    Box(
        modifier = Modifier
            .background(Color(0xFF0F131D))
            .padding(16.dp)
    ) {
        TotalSpentCard()
    }
}
