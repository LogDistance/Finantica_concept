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

data class UserInfo(
    val userInitials: String,
    val fullName: String
)

private val avatarGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFFC4B4FB),
        Color(0xFF7CECC5)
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
    val profileInteraction = remember { MutableInteractionSource() }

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
                    .background(avatarGradient),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userInfo.userInitials,
                    color = Color(0xFF12202B),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = userInfo.fullName,
                color = Color(0xFFF2F3F7),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Правая часть: Поиск, Уведомления и Настройки
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            HeaderIconButton(onClick = onSearchClick) {
                Icon(
                    painter = painterResource(R.drawable.search),
                    contentDescription = "Search",
                    tint = Color(0xFFB4B6BC),
                    modifier = Modifier.size(22.dp)
                )
            }
            HeaderIconButton(onClick = onNotificationClick) {
                Icon(
                    painter = painterResource(R.drawable.notification_bell),
                    contentDescription = "Notifications",
                    tint = Color(0xFFB4B6BC),
                    modifier = Modifier.size(22.dp)
                )
            }
            HeaderIconButton(onClick = onSettingsClick) {
                Icon(
                    painter = painterResource(R.drawable.settings_icon),
                    contentDescription = "Settings",
                    tint = Color(0xFFB4B6BC),
                    modifier = Modifier.size(22.dp)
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
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.90f else 1f,
        animationSpec = tween(120),
        label = "headerIconScale"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isPressed) Color.White.copy(alpha = 0.08f) else Color.Transparent,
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
