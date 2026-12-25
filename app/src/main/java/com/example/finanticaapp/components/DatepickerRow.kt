package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.cardBrush

enum class AnalyticsPeriod(val label: String) {
    WEEK("W"),
    MONTH("M"),
    YEAR("Y")
}

@Composable
fun DatepickerRow(
    selectedPeriod: AnalyticsPeriod,
    onPeriodSelected: (AnalyticsPeriod) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val periods = AnalyticsPeriod.entries
    val containerShape = RoundedCornerShape(16.dp)
    val pillShape = RoundedCornerShape(12.dp)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .clip(containerShape)
            .background(colors.cardBrush())
            .border(colors.cardBorderWidthDp.dp, colors.cardBorder, containerShape)
            .padding(4.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        val tabWidth = maxWidth / periods.size
        val indicatorOffset by animateDpAsState(
            targetValue = tabWidth * selectedPeriod.ordinal,
            animationSpec = tween(durationMillis = 220),
            label = "datePickerIndicatorOffset"
        )

        // Слой 1: скользящая активная плашка под текстом
        Box(
            modifier = Modifier
                .offset(x = indicatorOffset)
                .width(tabWidth)
                .height(36.dp)
                .clip(pillShape)
                .background(colors.accentSecondarySurface)
                .border(1.dp, colors.accentSecondary.copy(alpha = 0.55f), pillShape)
        )

        // Слой 2: кликабельные пункты (W / M / Y)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            periods.forEach { period ->
                val isSelected = period == selectedPeriod
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) colors.accentSecondary else colors.textSecondary,
                    animationSpec = tween(durationMillis = 180),
                    label = "datePickerTextColor"
                )
                val interactionSource = remember { MutableInteractionSource() }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp)
                        .clip(pillShape)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null
                        ) { onPeriodSelected(period) },
                    contentAlignment = Alignment.Center
                ) {
                    val periodLabel = when (period) {
                        AnalyticsPeriod.WEEK -> strings.periodWeekShort
                        AnalyticsPeriod.MONTH -> strings.periodMonthShort
                        AnalyticsPeriod.YEAR -> strings.periodYearShort
                    }
                    Text(
                        text = periodLabel,
                        color = textColor,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun DatepickerRowPreview() {
    var selectedPeriod by remember { mutableStateOf(AnalyticsPeriod.MONTH) }

    Box(
        modifier = Modifier
            .background(Color(0xFF0F131D))
            .padding(16.dp)
    ) {
        DatepickerRow(
            selectedPeriod = selectedPeriod,
            onPeriodSelected = { selectedPeriod = it }
        )
    }
}
