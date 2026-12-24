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

data class UserInitials(
    val userInitials: String,
    val fullName: String,
    val subtitle: String = "Personal account"
)

private val avatarGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFFC4B4FB),
        Color(0xFF7CECC5)
    ),
    start = Offset.Zero,
    end = Offset.Infinite
)

private val CardBg = Color(0xFF11121C)
private val CardBorder = Color(0xFF1E2030)
private val IncomeDotColor = Color(0xFF5BF59B)

@Composable
fun SettingsUserCard(
    initials: UserInitials,
    modifier: Modifier = Modifier,
    onProfileClick: () -> Unit = {}
) {
    val cardShape = RoundedCornerShape(24.dp)
    val profileInteraction = remember { MutableInteractionSource() }
    val isPressed by profileInteraction.collectIsPressedAsState()
    val containerColor by animateColorAsState(
        targetValue = if (isPressed) Color(0xFF191B2A) else CardBg,
        animationSpec = tween(120),
        label = "settingsUserCardBg"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(cardShape)
            .background(containerColor)
            .border(width = 1.dp, color = CardBorder, shape = cardShape)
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
                .background(avatarGradient),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials.userInitials,
                color = Color(0xFF12202B),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = initials.fullName,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = initials.subtitle,
                color = Color(0xFF7A7E8D),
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
                    .background(IncomeDotColor)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Active",
                color = IncomeDotColor,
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
            .padding(vertical = 16.dp)
    ) {
        SettingsUserCard(initials = UserInitials("MK", "Max K."))
    }
}
