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
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode
import com.example.finanticaapp.ui.theme.cardBrush

data class WeeklySpendBar(
    val label: String,
    val amount: Int
)

data class TotalSpentData(
    val title: String? = null,
    val totalAmount: Double = 2480.00,
    val percentageText: String = "12.4%",
    val isLessThanPrevious: Boolean = true,
    val comparisonText: String? = null,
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
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val currency = AppLocalization.currency
    val cardShape = RoundedCornerShape(24.dp)
    val totalSpentText = currency.formatFromUsd(data.totalAmount)

    val amountGradient = Brush.horizontalGradient(
        colors = listOf(
            colors.gradientStart,
            colors.gradientMiddle,
            colors.gradientEnd
        )
    )

    val barGradient = if (colors.mode == AppThemeMode.LIGHT) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF34D3B4),
                Color(0xFF4BA8F5),
                Color(0xFF6B6FF5)
            )
        )
    } else {
        Brush.horizontalGradient(
            colors = listOf(
                colors.accentSecondary,
                colors.accentPrimary
            )
        )
    }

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
            .background(colors.cardBrush())
            .border(width = colors.cardBorderWidthDp.dp, color = colors.cardBorder, shape = cardShape)
            .padding(18.dp)
    ) {
        // 1. Верхний заголовок
        Text(
            text = data.title ?: strings.totalSpentThisMonth,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.textSecondary,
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
                text = totalSpentText,
                fontSize = if (totalSpentText.length > 10) 26.sp else 34.sp,
                fontWeight = FontWeight.Bold,
                style = TextStyle(brush = amountGradient),
                maxLines = 1
            )

            TrendBadge(
                percentageText = data.percentageText,
                isLess = data.isLessThanPrevious
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // 3. Подзаголовок сравнения
        Text(
            text = data.comparisonText ?: strings.lessThanSeptember,
            fontSize = 13.sp,
            color = colors.textSecondary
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
                    val lineColor = colors.divider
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
                                val barAmountText = currency.formatFromUsd(bar.amount.toDouble(), forceNoDecimals = true)
                                Text(
                                    text = barAmountText,
                                    color = colors.textPrimary,
                                    fontSize = if (barAmountText.length > 8) 10.sp else 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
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
                                        } else if (colors.mode == AppThemeMode.LIGHT) {
                                            Modifier.background(
                                                Brush.verticalGradient(
                                                    colors = listOf(Color(0xFF9C96F8), Color(0xFF7B74F2))
                                                )
                                            )
                                        } else {
                                            Modifier
                                                .background(colors.trackBg)
                                                .border(1.dp, colors.divider, barShape)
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
                        color = if (isSelected) colors.textPrimary else colors.textSecondary,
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
    val colors = AppTheme.colors
    val bgColor = if (isLess) colors.accentPrimarySurface else colors.dangerSurface
    val borderColor = if (isLess) colors.accentPrimaryBorder else colors.dangerBorder
    val contentColor = if (isLess) colors.accentPrimary else colors.danger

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
