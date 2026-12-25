package com.example.finanticaapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

data class Budget(
    val available: Double,
    val expenses: Int,
    val income: Int
)

@Composable
fun BudgetCard(
    budget: Budget,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val currency = AppLocalization.currency
    val availableFormatted = currency.formatFromUsd(budget.available)
    val cardShape = RoundedCornerShape(24.dp)
    val amountBrush = Brush.horizontalGradient(
        colors = listOf(colors.budgetAmountStart, colors.budgetAmountEnd)
    )

    val budgetCardBrush = if (colors.mode == AppThemeMode.LIGHT) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFFFFFFFF),
                Color(0xFFEAFBF4),
                Color(0xFFD9F5EA)
            )
        )
    } else {
        Brush.linearGradient(
            colors = listOf(colors.accentPrimarySurface, colors.accentPrimarySurface)
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(cardShape)
            .background(budgetCardBrush)
            .border(width = colors.cardBorderWidthDp.dp, color = colors.accentPrimaryBorder, shape = cardShape)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = strings.availableBudget,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.accentPrimary,
            letterSpacing = 0.5.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = availableFormatted,
            fontSize = if (availableFormatted.length > 10) 34.sp else 44.sp,
            fontWeight = FontWeight.ExtraBold,
            style = TextStyle(brush = amountBrush),
            textAlign = TextAlign.Center,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally)
        ) {
            BudgetMetricItem(
                dotColor = colors.accentSecondary,
                label = strings.expenses,
                amount = budget.expenses
            )
            BudgetMetricItem(
                dotColor = colors.accentPrimary,
                label = strings.income,
                amount = budget.income
            )
        }
    }
}

@Composable
private fun BudgetMetricItem(
    dotColor: Color,
    label: String,
    amount: Int
) {
    val colors = AppTheme.colors

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            color = colors.textSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = AppLocalization.currency.formatFromUsd(amount.toDouble(), forceNoDecimals = true),
            color = colors.textPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun ShowBudget() {
    Box(
        modifier = Modifier
            .background(Color(0xFF0F131D))
            .padding(vertical = 16.dp)
    ) {
        BudgetCard(budget = Budget(5400.00, 2480, 7880))
    }
}
