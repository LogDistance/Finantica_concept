package com.example.finanticaapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.cardBrush

@Composable
fun SavingsCard(
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val currency = AppLocalization.currency

    Column(
        modifier = modifier
            .aspectRatio(0.82f)
            .clip(RoundedCornerShape(24.dp))
            .background(colors.cardBrush())
            .border(
                width = colors.cardBorderWidthDp.dp,
                color = colors.cardBorder,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // 1. Шапка (высота 24.dp для точного выравнивания по базовой линии с TrackingCard)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.savingsGoals,
                fontSize = 10.sp,
                color = colors.textSecondary,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.4.sp,
                maxLines = 1
            )
        }

        // 2. Круговой индикатор строго по центру
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            SavingsCircleProgress(
                progress = 0.72f,
                percentageText = "72%"
            )
        }

        // 3. Нижний информационный блок цели
        Column {
            Text(
                text = strings.tripToJapan,
                color = colors.textPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "${currency.formatFromUsd(3600.0, forceNoDecimals = true)} / ${currency.formatFromUsd(5000.0, forceNoDecimals = true)}",
                color = colors.textSecondary,
                fontSize = 11.sp,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = strings.savingsMotivation,
                color = colors.accentPrimary,
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview
@Composable
fun CardP() {
    SavingsCard()
}
