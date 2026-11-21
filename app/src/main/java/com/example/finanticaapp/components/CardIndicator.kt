package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val IndicatorActive = Color(0xFF03D68C)
val IndicatorInactive = Color(0xFF2C3242)

@Composable
fun CardIndicator(
    selectedCard: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val width by animateDpAsState(targetValue = if (selectedCard) 18.dp else 6.dp, label = "width")
    val color by animateColorAsState(targetValue = if (selectedCard) IndicatorActive else IndicatorInactive, label = "color")

    Box(
        modifier = modifier
            .width(width)
            .height(6.dp)
            .clip(CircleShape)
            .background(color)
            .then(
                if (onClick != null) Modifier.clickable { onClick() } else Modifier
            )
    )
}

@Composable
fun CardIndicators(
    totalCount: Int,
    selectedIndex: Int,
    modifier: Modifier = Modifier,
    onIndicatorClick: ((Int) -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(totalCount) { index ->
            CardIndicator(
                selectedCard = index == selectedIndex,
                onClick = onIndicatorClick?.let { { it(index) } }
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun CardIndicatorPreview() {
    CardIndicators(
        totalCount = 3,
        selectedIndex = 0
    )
}
