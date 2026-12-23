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
import java.text.NumberFormat
import java.util.Locale

data class Budget(
    val available: Double,
    val expenses: Int,
    val income: Int
)

private val ExpenseDotColor = Color(0xFFA78BFA)
private val IncomeDotColor = Color(0xFF5BF59B)
private val SelectedIconColor = Color(0xFF03D68C)
private val SelectedPillColor = Color(0xFF0F282A)

private val AvailableMain = Color(0xFFE6FFF4)
private val AvailableSecondary = Color(0xFF8BEFC0)
private val AvailableColorBrush = Brush.horizontalGradient(
    colors = listOf(AvailableMain, AvailableSecondary)
)

@Composable
fun BudgetCard(
    budget: Budget,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(24.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(cardShape)
            .background(SelectedPillColor)
            .border(width = 1.dp, color = SelectedIconColor, shape = cardShape)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "AVAILABLE BUDGET",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = SelectedIconColor,
            letterSpacing = 0.5.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = formatBudgetAmount(budget.available),
            fontSize = 44.sp,
            fontWeight = FontWeight.ExtraBold,
            style = TextStyle(brush = AvailableColorBrush),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally)
        ) {
            BudgetMetricItem(
                dotColor = ExpenseDotColor,
                label = "Expenses",
                amount = budget.expenses
            )
            BudgetMetricItem(
                dotColor = IncomeDotColor,
                label = "Income",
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
            color = Color(0xFF8C969E),
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = formatWholeCurrency(amount),
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

private fun formatBudgetAmount(amount: Double): String {
    val formatter = NumberFormat.getNumberInstance(Locale.US).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }
    return "$${formatter.format(amount)}"
}

private fun formatWholeCurrency(amount: Int): String {
    return "$" + NumberFormat.getNumberInstance(Locale.US).format(amount)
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
