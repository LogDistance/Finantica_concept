package com.example.finanticaapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

data class LimitCardData(
    val availableCash: Int,
    val spentCash: Int,
    val availablePercentage: Float,
    val availableUntilText: String
)

@Composable
fun MonthlyLimitCard(
    cardLimit: LimitCardData,
    modifier: Modifier = Modifier
) {
    val cardBg = Color(0xFF11121C)
    val cardBorder = Color(0xFF1E2030)
    val cardShape = RoundedCornerShape(24.dp)

    val safeProgress = cardLimit.availablePercentage.coerceIn(0f, 1f)
    val totalLimit = cardLimit.availableCash + cardLimit.spentCash

    val progressBrush = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF0091A5),
            Color(0xFF03D68C),
            Color(0xFF9570FC)
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(cardBg)
            .border(1.dp, cardBorder, cardShape)
            .padding(16.dp)
    ) {
        // 1. Шапка: заголовок и процент остатка
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "MONTHLY LIMIT",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF7A7E8D),
                letterSpacing = 0.5.sp
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0F2D27))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "${(safeProgress * 100).toInt()}% left",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF03D68C)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 2. Доступная сумма крупно и потрачено справа
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = formatLimitCurrency(cardLimit.availableCash),
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "available",
                    color = Color(0xFF7A7E8D),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 3.dp)
                )
            }

            Text(
                text = "${formatLimitCurrency(cardLimit.spentCash)} spent",
                color = Color(0xFFA0A4B8),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 3. Градиентный прогресс-бар
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape)
                .background(Color(0xFF1E2230))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(safeProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(progressBrush)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 4. Нижняя строка: срок действия и общий лимит
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = cardLimit.availableUntilText,
                color = Color(0xFF7A7E8D),
                fontSize = 11.sp
            )

            Text(
                text = "Limit: ${formatLimitCurrency(totalLimit)}",
                color = Color(0xFF7A7E8D),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

private fun formatLimitCurrency(amount: Int): String {
    return "$" + NumberFormat.getNumberInstance(Locale.US).format(amount)
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A11)
@Composable
fun MonthlyLimitCardPreview() {
    Box(
        modifier = Modifier
            .background(Color(0xFF0A0A11))
            .padding(16.dp)
    ) {
        MonthlyLimitCard(
            cardLimit = LimitCardData(
                availableCash = 5000,
                spentCash = 1400,
                availablePercentage = 0.73f,
                availableUntilText = "Available until 31 Dec"
            )
        )
    }
}
