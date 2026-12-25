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
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.cardBrush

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
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val currency = AppLocalization.currency
    val cardShape = RoundedCornerShape(24.dp)

    val safeProgress = cardLimit.availablePercentage.coerceIn(0f, 1f)
    val totalLimit = cardLimit.availableCash + cardLimit.spentCash
    val availableFormatted = currency.formatFromUsd(cardLimit.availableCash.toDouble(), forceNoDecimals = true)
    val spentFormatted = currency.formatFromUsd(cardLimit.spentCash.toDouble(), forceNoDecimals = true)
    val totalLimitFormatted = currency.formatFromUsd(totalLimit.toDouble(), forceNoDecimals = true)

    val progressBrush = Brush.horizontalGradient(
        colors = listOf(
            colors.accentSecondary,
            colors.accentPrimary
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(colors.cardBrush())
            .border(colors.cardBorderWidthDp.dp, colors.cardBorder, cardShape)
            .padding(16.dp)
    ) {
        // 1. Шапка: заголовок и процент остатка
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.monthlyLimit,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textSecondary,
                letterSpacing = 0.5.sp
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.accentPrimarySurface)
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = strings.percentLeft((safeProgress * 100).toInt()),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.accentPrimary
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
                    text = availableFormatted,
                    color = colors.textPrimary,
                    fontSize = if (availableFormatted.length > 9) 20.sp else 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.availableWord,
                    color = colors.textSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 3.dp)
                )
            }

            Text(
                text = strings.spentSuffix(spentFormatted),
                color = colors.textSecondary,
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
                .background(colors.trackBg)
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
                color = colors.textSecondary,
                fontSize = 11.sp
            )

            Text(
                text = strings.limitPrefix(totalLimitFormatted),
                color = colors.textSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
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
                spentCash = 1200,
                availablePercentage = 0.76f,
                availableUntilText = "Available until 31 Dec"
            )
        )
    }
}
