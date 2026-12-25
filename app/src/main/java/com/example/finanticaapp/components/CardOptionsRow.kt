package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.R
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode

data class CardSettingsItem(
    val label: String,
    val icon: Painter,
    val isActive: Boolean = false,
    val iconColor: Color? = null,
    val iconBgColor: Color? = null,
    val borderColor: Color? = null,
    val onClick: () -> Unit = {}
)

@Composable
fun CardOptions(
    items: List<CardSettingsItem>,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val buttonShape = RoundedCornerShape(18.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        items.forEach { item ->
            val interactionSource = remember { MutableInteractionSource() }
            val isPressed by interactionSource.collectIsPressedAsState()

            val isLight = colors.mode == AppThemeMode.LIGHT
            val targetBg = item.iconBgColor ?: when {
                isLight && item.isActive -> colors.iconBgPrimary
                isLight -> colors.iconBgSecondary
                item.isActive -> colors.accentPrimarySurface
                else -> colors.cardBg
            }
            val targetBorder = item.borderColor ?: when {
                isLight && item.isActive -> colors.iconBgPrimary
                isLight -> colors.iconBgSecondary
                item.isActive -> colors.accentPrimaryBorder
                else -> colors.cardBorder
            }
            val targetIcon = item.iconColor ?: when {
                isLight && item.isActive -> colors.iconTintPrimary
                isLight -> colors.iconTintSecondary
                item.isActive -> colors.accentPrimary
                else -> colors.textPrimary
            }

            val pressScale by animateFloatAsState(
                targetValue = if (isPressed) 0.92f else 1f,
                animationSpec = tween(120),
                label = "optionScale"
            )
            val bgColor by animateColorAsState(
                targetValue = targetBg,
                animationSpec = tween(180),
                label = "optionBg"
            )
            val borderColor by animateColorAsState(
                targetValue = targetBorder,
                animationSpec = tween(180),
                label = "optionBorder"
            )
            val iconColor by animateColorAsState(
                targetValue = targetIcon,
                animationSpec = tween(180),
                label = "optionIcon"
            )
            val labelColor by animateColorAsState(
                targetValue = if (item.isActive) colors.accentPrimary else colors.textSecondary,
                animationSpec = tween(180),
                label = "optionLabel"
            )

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .graphicsLayer {
                            scaleX = pressScale
                            scaleY = pressScale
                        }
                        .clip(buttonShape)
                        .background(bgColor)
                        .border(colors.cardBorderWidthDp.dp, borderColor, buttonShape)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null // Убирает пиксельный sparkle-ripple Android на темном фоне
                        ) { item.onClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = item.icon,
                        contentDescription = item.label,
                        tint = iconColor,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = item.label,
                    color = labelColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A0A11)
@Composable
fun RowShowcase() {
    var showDetails by remember { mutableStateOf(true) }

    val items = listOf(
        CardSettingsItem(
            label = "Freeze card",
            icon = painterResource(R.drawable.snowflake)
        ),
        CardSettingsItem(
            label = "Show details",
            icon = painterResource(R.drawable.scanface),
            isActive = showDetails,
            onClick = { showDetails = !showDetails }
        ),
        CardSettingsItem(
            label = "Settings",
            icon = painterResource(R.drawable.settings2)
        ),
        CardSettingsItem(
            label = "More",
            icon = painterResource(R.drawable.ellipsis)
        )
    )

    Box(modifier = Modifier.background(Color(0xFF0A0A11))) {
        CardOptions(items = items)
    }
}
