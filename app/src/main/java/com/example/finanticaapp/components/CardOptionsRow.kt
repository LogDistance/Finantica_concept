package com.example.finanticaapp.components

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Mood
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finanticaapp.R
import kotlinx.coroutines.NonCancellable.isActive

private val ActionBtnBg = Color(0xFF131318)
private val ActionBtnBorder = Color(0xFF202024)
private val ActionIconTint = Color(0xFFF2F3F7)

private val ActionActiveBg = Color(0xFF091D1D)
private val ActionActiveBorder = Color(0xFF083A2E)
private val ActionActiveIcon = Color(0xFF00FFA3)

private val ActionLabelColor = Color(0xFF8080A0)

data class CardSettingsItem(
    val label: String,
    val icon: Painter,
    val isActive: Boolean = false,
    val iconColor: Color = if (isActive) ActionActiveIcon else ActionIconTint,
    val iconBgColor: Color = if (isActive) ActionActiveBg else ActionBtnBg,
    val borderColor: Color = if (isActive) ActionActiveBorder else ActionBtnBorder,
    val onClick: () -> Unit = {}
)

@Composable
fun CardOptions(
    items: List<CardSettingsItem>,
    modifier: Modifier = Modifier
) {
    val buttonShape = RoundedCornerShape(18.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        items.forEach { item ->
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .clip(buttonShape)
                        .background(item.iconBgColor)
                        .border(1.dp, item.borderColor, buttonShape)
                        .clickable { item.onClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = item.icon,
                        contentDescription = item.label,
                        tint = item.iconColor,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = item.label,
                    color = if (item.isActive) ActionActiveIcon else ActionLabelColor,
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
    val items = listOf(
        CardSettingsItem(
            label = "Freeze card",
            icon = painterResource(R.drawable.snowflake)
        ),
        CardSettingsItem(
            label = "Show details",
            icon = painterResource(R.drawable.scanface),
            isActive = true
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
