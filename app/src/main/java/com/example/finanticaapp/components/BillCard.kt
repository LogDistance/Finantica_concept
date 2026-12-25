package com.example.finanticaapp.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.R
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.cardBrush

data class BillItem(
    val title: String,
    val dueDate: String,
    val amount: String,
    @DrawableRes val iconRes: Int? = null,
    val iconVector: ImageVector? = null,
    val iconTint: Color? = null,
    val iconBg: Color? = null,
    val isAutoPay: Boolean = true
)

@Composable
fun BillCard(
    bill: BillItem,
    onAutoPayToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val cardShape = RoundedCornerShape(24.dp)
    val resolvedIconBg = bill.iconBg ?: colors.iconBgSecondary
    val resolvedIconTint = bill.iconTint ?: colors.iconTintSecondary

    // Без жесткого aspectRatio высота подстраивается под контент и ничего не обрезается
    Column(
        modifier = modifier
            .clip(cardShape)
            .background(colors.cardBrush())
            .border(width = colors.cardBorderWidthDp.dp, color = colors.cardBorder, shape = cardShape)
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // 1. Шапка: иконка + название + дата
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(resolvedIconBg),
                contentAlignment = Alignment.Center
            ) {
                when {
                    bill.iconRes != null -> {
                        Icon(
                            painter = painterResource(bill.iconRes),
                            contentDescription = bill.title,
                            tint = resolvedIconTint,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    bill.iconVector != null -> {
                        Icon(
                            imageVector = bill.iconVector,
                            contentDescription = bill.title,
                            tint = resolvedIconTint,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = bill.title,
                color = colors.textPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(
                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                ),
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = bill.dueDate,
                color = colors.textSecondary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. Низ: сумма + статус Auto-Pay слева и компактный тумблер справа
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f, fill = false)) {
                Text(
                    text = bill.amount,
                    color = colors.textPrimary,
                    fontSize = if (bill.amount.length > 9) 14.sp else 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (bill.isAutoPay) strings.autoPayOn else strings.autoPayOff,
                    color = if (bill.isAutoPay) colors.accentPrimary else colors.textSecondary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            CompactAutoPaySwitch(
                checked = bill.isAutoPay,
                onCheckedChange = onAutoPayToggle
            )
        }
    }
}

@Composable
private fun CompactAutoPaySwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val trackColor by animateColorAsState(
        targetValue = if (checked) colors.accentPrimary else colors.trackBg,
        label = "billSwitchTrack"
    )
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 18.dp else 2.dp,
        label = "billSwitchThumb"
    )

    Box(
        modifier = Modifier
            .width(36.dp)
            .height(20.dp)
            .clip(CircleShape)
            .background(trackColor)
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .offset(x = thumbOffset)
                .size(16.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun Carddd() {
    var rentAutoPay by remember { mutableStateOf(true) }
    var wifiAutoPay by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BillCard(
            bill = BillItem(
                title = "Rent",
                dueDate = "NOV 01",
                amount = "$1,200.00",
                iconRes = R.drawable.house,
                iconTint = Color(0xFFB48EFA),
                iconBg = Color(0xFF261D3B),
                isAutoPay = rentAutoPay
            ),
            onAutoPayToggle = { rentAutoPay = it },
            modifier = Modifier.weight(1f)
        )
        BillCard(
            bill = BillItem(
                title = "Wi-Fi",
                dueDate = "NOV 03",
                amount = "$55.00",
                iconVector = Icons.Default.Wifi,
                iconTint = Color(0xFF03D68C),
                iconBg = Color(0xFF0F2D27),
                isAutoPay = wifiAutoPay
            ),
            onAutoPayToggle = { wifiAutoPay = it },
            modifier = Modifier.weight(1f)
        )
    }
}
