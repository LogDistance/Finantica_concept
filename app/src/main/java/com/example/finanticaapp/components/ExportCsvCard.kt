package com.example.finanticaapp.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme

import com.example.finanticaapp.ui.theme.AppThemeMode
import com.example.finanticaapp.ui.theme.cardBrush

@Composable
fun ExportCSV(
    modifier: Modifier = Modifier,
    onExportClick: () -> Unit = {}
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val cardShape = RoundedCornerShape(24.dp)
    val buttonShape = RoundedCornerShape(16.dp)

    val buttonGradient = when (colors.mode) {
        AppThemeMode.INVERSE -> Brush.horizontalGradient(
            colors = listOf(colors.accentPrimary, Color(0xFF004099))
        )
        AppThemeMode.LIGHT -> Brush.horizontalGradient(
            colors = listOf(Color(0xFF4F46E5), Color(0xFF6B63F6))
        )
        AppThemeMode.DARK -> Brush.horizontalGradient(
            colors = listOf(
                Color(0xFFC4B4FB),
                Color(0xFFB3D5EA),
                Color(0xFFA7F3D0)
            )
        )
    }
    val buttonTextColor = colors.buttonContent

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val buttonScale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = tween(120),
        label = "exportButtonScale"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(colors.cardBrush())
            .border(width = colors.cardBorderWidthDp.dp, color = colors.cardBorder, shape = cardShape)
            .padding(16.dp)
    ) {
        Text(
            text = strings.exportCardTitle,
            fontSize = 16.sp,
            color = colors.textPrimary,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = strings.exportCardSubtitle,
            fontSize = 13.sp,
            color = colors.textSecondary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .graphicsLayer {
                    scaleX = buttonScale
                    scaleY = buttonScale
                }
                .clip(buttonShape)
                .background(brush = buttonGradient)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null
                ) { onExportClick() },
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.exportToCsvButton,
                color = buttonTextColor,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                imageVector = Icons.Outlined.FileDownload,
                contentDescription = strings.exportToCsvUpper,
                tint = buttonTextColor,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun ShowExport() {
    Box(
        modifier = Modifier
            .background(Color(0xFF0F131D))
            .padding(16.dp)
    ) {
        ExportCSV {}
    }
}
