package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.R
import com.example.finanticaapp.naviagtion.Routes
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode

data class UserInfo(
    val userInitials: String,
    val fullName: String
)

private val darkAvatarGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFFC4B4FB),
        Color(0xFF7CECC5)
    ),
    start = Offset.Zero,
    end = Offset.Infinite
)

private val lightFlowzaAvatarGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFF5B52EE),
        Color(0xFF569AF8)
    ),
    start = Offset.Zero,
    end = Offset.Infinite
)

@Composable
fun UserHeader(
    userInfo: UserInfo,
    navController: NavController,
    modifier: Modifier = Modifier,
    onProfileClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {
        if (navController.currentDestination?.route != Routes.SETTINGS) {
            navController.navigate(Routes.SETTINGS) {
                launchSingleTop = true
            }
        }
    }
) {
    val colors = AppTheme.colors
    val isLight = colors.mode == AppThemeMode.LIGHT
    val profileInteraction = remember { MutableInteractionSource() }
    val headerIconTint = if (isLight) colors.iconTintSecondary else colors.textSecondary
    val avatarBrush = if (isLight) lightFlowzaAvatarGradient else darkAvatarGradient

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Левая часть: Аватарка + Имя
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(CircleShape)
                .clickable(
                    interactionSource = profileInteraction,
                    indication = null
                ) { onProfileClick() }
                .padding(end = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(avatarBrush),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userInfo.userInitials,
                    color = if (isLight) Color.White else Color(0xFF102042),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = userInfo.fullName,
                color = colors.textPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Правая часть: Поиск, Уведомления и Настройки
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            HeaderIconButton(onClick = onSearchClick) {
                Icon(
                    painter = painterResource(R.drawable.search),
                    contentDescription = "Search",
                    tint = headerIconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            HeaderIconButton(onClick = onNotificationClick) {
                Icon(
                    painter = painterResource(R.drawable.notification_bell),
                    contentDescription = "Notifications",
                    tint = headerIconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
            HeaderIconButton(onClick = onSettingsClick) {
                Icon(
                    painter = painterResource(R.drawable.settings_icon),
                    contentDescription = "Settings",
                    tint = headerIconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun HeaderIconButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val colors = AppTheme.colors
    val isLight = colors.mode == AppThemeMode.LIGHT
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.90f else 1f,
        animationSpec = tween(120),
        label = "headerIconScale"
    )
    val idleBg = if (isLight) colors.iconBgSecondary else Color.Transparent
    val pressedBg = if (isLight) Color(0xFF4338CA) else colors.pressOverlay
    val bgColor by animateColorAsState(
        targetValue = if (isPressed) pressedBg else idleBg,
        animationSpec = tween(120),
        label = "headerIconBg"
    )

    Box(
        modifier = Modifier
            .size(40.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(CircleShape)
            .background(bgColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun UserHeaderPreview() {
    UserHeader(
        navController = rememberNavController(),
        userInfo = UserInfo(
            userInitials = "MK",
            fullName = "Max K."
        )
    )
}
