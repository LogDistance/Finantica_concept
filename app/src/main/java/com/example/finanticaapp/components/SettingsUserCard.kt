package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode
import com.example.finanticaapp.ui.theme.cardBrush

data class UserInitials(
    val userInitials: String,
    val fullName: String,
    val subtitle: String = "Personal account"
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
fun SettingsUserCard(
    initials: UserInitials,
    modifier: Modifier = Modifier,
    onProfileClick: () -> Unit = {}
) {
    val colors = AppTheme.colors
    val isLight = colors.mode == AppThemeMode.LIGHT
    val avatarBrush = if (isLight) lightFlowzaAvatarGradient else darkAvatarGradient
    val cardShape = RoundedCornerShape(24.dp)
    val profileInteraction = remember { MutableInteractionSource() }
    val isPressed by profileInteraction.collectIsPressedAsState()
    val pressOverlay by animateColorAsState(
        targetValue = if (isPressed) colors.pressOverlay.copy(alpha = 0.7f) else Color.Transparent,
        animationSpec = tween(120),
        label = "settingsUserCardBg"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(colors.cardBrush())
            .background(pressOverlay)
            .border(width = colors.cardBorderWidthDp.dp, color = colors.cardBorder, shape = cardShape)
            .clickable(
                interactionSource = profileInteraction,
                indication = null
            ) { onProfileClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(avatarBrush),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials.userInitials,
                color = if (isLight) Color.White else Color(0xFF102042),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = initials.fullName,
                color = colors.textPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = initials.subtitle,
                color = colors.textSecondary,
                fontSize = 12.sp
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(colors.accentPrimary)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = AppLocalization.strings.statusActive,
                color = colors.accentPrimary,
                fontSize = 12.sp,
                letterSpacing = 0.5.sp
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun ShowCard() {
    Box(
        modifier = Modifier
            .background(Color(0xFF0F131D))
            .padding(16.dp)
    ) {
        SettingsUserCard(initials = UserInitials("MK", "Max K."))
    }
}
