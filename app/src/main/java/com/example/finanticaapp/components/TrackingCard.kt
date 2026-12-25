package com.example.finanticaapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.cardBrush

// Модель элемента операции
data class OperationItem(
    val title: String,
    val status: String,
    val statusColor: Color,
    val statusBg: Color,
    val amount: String,
    val icon: ImageVector,
    val iconColor: Color,
    val iconBg: Color
)


 
@Composable
fun TrackingCard(
    modifier: Modifier = Modifier,
    onSeeAllClick: () -> Unit = {}
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val currency = AppLocalization.currency
    val cardBg = colors.cardBg
    val cardBorder = colors.cardBorder

    // Операции из макета (цвета адаптируются под Dark / Light / Colorblind Inverse)
    val operations = listOf(
        OperationItem(
            title = "Spotify",
            status = strings.recurring,
            statusColor = colors.accentPrimary,
            statusBg = colors.accentPrimarySurface,
            amount = currency.formatFromUsd(-14.99),
            icon = Icons.Default.GraphicEq,
            iconColor = colors.iconTintPrimary,
            iconBg = colors.iconBgPrimary
        ),
        OperationItem(
            title = "Uber",
            status = strings.completed,
            statusColor = colors.accentSecondary,
            statusBg = colors.accentSecondarySurface,
            amount = currency.formatFromUsd(-23.50),
            icon = Icons.Default.DirectionsCar,
            iconColor = colors.iconTintSecondary,
            iconBg = colors.iconBgSecondary
        ),
        OperationItem(
            title = strings.coffee,
            status = strings.completed,
            statusColor = colors.accentTertiary,
            statusBg = colors.accentTertiarySurface,
            amount = currency.formatFromUsd(-6.80),
            icon = Icons.Default.LocalCafe,
            iconColor = colors.iconTintTertiary,
            iconBg = colors.iconBgTertiary
        )
    )

    Column(
        modifier = modifier
            .aspectRatio(0.82f) // Вытянутая пропорция под 3 операции
            .clip(RoundedCornerShape(24.dp))
            .background(colors.cardBrush())
            .border(width = colors.cardBorderWidthDp.dp, color = cardBorder, shape = RoundedCornerShape(24.dp))
            .clickable { onSeeAllClick() }
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Шапка: заголовок и стрелка перехода
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.allOperationsUpper,
                color = colors.textSecondary,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.4.sp,
                maxLines = 1,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = onSeeAllClick,
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowOutward,
                    contentDescription = strings.allOperationsTitle,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(14.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Список операций
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            operations.forEach { item ->
                OperationRow(item = item)
            }
        }
    }
}

@Composable
private fun OperationRow(item: OperationItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Иконка в цветном кружке
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(item.iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = item.iconColor,
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    text = item.title,
                    color = AppTheme.colors.textPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                // Бейдж статуса (RECURRING / COMPLETED)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(item.statusBg)
                        .padding(horizontal = 4.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = item.status,
                        color = item.statusColor,
                        fontSize = 7.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Сумма операции
        Text(
            text = item.amount,
            color = AppTheme.colors.textPrimary,
            fontSize = if (item.amount.length > 8) 10.sp else 12.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun CardPreview() {
    TrackingCard()
}
