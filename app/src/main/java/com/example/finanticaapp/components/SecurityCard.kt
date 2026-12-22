package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SecurityCard(
    onlinePaymentsEnabled: Boolean,
    onOnlinePaymentsToggle: (Boolean) -> Unit,
    onSecurityPinClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardBg = Color(0xFF11121C)
    val cardBorder = Color(0xFF1E2030)
    val cardShape = RoundedCornerShape(24.dp)

    val iconBg = Color(0xFF1E1D2F)
    val iconColor = Color(0xFFA78BFA)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(cardBg)
            .border(width = 1.dp, color = cardBorder, shape = cardShape)
    ) {
        // 1. Строка с переключателем (Online payments)
        SecurityOptionRow(
            icon = Icons.Outlined.Language,
            iconBg = iconBg,
            iconColor = iconColor,
            title = "Online payments",
            subtitle = "Shop securely, anywhere",
            onClick = { onOnlinePaymentsToggle(!onlinePaymentsEnabled) },
            trailing = {
                SecuritySwitch(
                    checked = onlinePaymentsEnabled,
                    onCheckedChange = onOnlinePaymentsToggle
                )
            }
        )

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 1.dp,
            color = cardBorder
        )

        // 2. Строка со стрелкой и переходом (Security & PIN)
        SecurityOptionRow(
            icon = Icons.Outlined.VerifiedUser,
            iconBg = iconBg,
            iconColor = iconColor,
            title = "Security & PIN",
            subtitle = "Your card, protected 24/7",
            onClick = onSecurityPinClick,
            trailing = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Open Security & PIN",
                    tint = Color(0xFF7A7E8D),
                    modifier = Modifier.size(20.dp)
                )
            }
        )
    }
}

@Composable
private fun SecurityOptionRow(
    icon: ImageVector,
    iconBg: Color,
    iconColor: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    trailing: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val rowBg by animateColorAsState(
        targetValue = if (isPressed) Color(0xFF191B2A) else Color.Transparent,
        animationSpec = tween(120),
        label = "securityRowBg"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(rowBg)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconColor,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        // weight(1f) растягивает текст и прижимает правый слот (Switch / стрелку) к правому краю
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color(0xFF7A7E8D)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        trailing()
    }
}

@Composable
private fun SecuritySwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val trackBg by animateColorAsState(
        targetValue = if (checked) Color(0xFF133B31) else Color(0xFF1E2030),
        animationSpec = tween(180),
        label = "securitySwitchBg"
    )
    val trackBorder by animateColorAsState(
        targetValue = if (checked) Color(0xFF288262) else Color(0xFF323548),
        animationSpec = tween(180),
        label = "securitySwitchBorder"
    )
    val thumbColor by animateColorAsState(
        targetValue = if (checked) Color(0xFF66F2A8) else Color(0xFF7A7E8D),
        animationSpec = tween(180),
        label = "securitySwitchThumb"
    )
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 22.dp else 4.dp,
        animationSpec = tween(180),
        label = "securitySwitchOffset"
    )
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val switchScale by animateFloatAsState(
        targetValue = if (isPressed) 0.93f else 1f,
        animationSpec = tween(120),
        label = "securitySwitchScale"
    )

    Box(
        modifier = Modifier
            .width(44.dp)
            .height(24.dp)
            .graphicsLayer {
                scaleX = switchScale
                scaleY = switchScale
            }
            .clip(CircleShape)
            .background(trackBg)
            .border(width = 1.5.dp, color = trackBorder, shape = CircleShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { onCheckedChange(!checked) },
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .offset(x = thumbOffset)
                .size(16.dp)
                .clip(CircleShape)
                .background(thumbColor)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A11)
@Composable
fun SecurityCardPreview() {
    var onlinePayments by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .background(Color(0xFF0A0A11))
            .padding(16.dp)
    ) {
        SecurityCard(
            onlinePaymentsEnabled = onlinePayments,
            onOnlinePaymentsToggle = { onlinePayments = it },
            onSecurityPinClick = {}
        )
    }
}
