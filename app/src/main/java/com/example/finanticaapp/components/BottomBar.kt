package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.R
import com.example.finanticaapp.naviagtion.Routes
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode

data class BottomBarItem(
    val title: String,
    val iconRes: Int,
    val route: String
)

@Composable
fun BottomBar(navController: NavController) {

    val strings = AppLocalization.strings
    val items = listOf(
        BottomBarItem(strings.navHome, R.drawable.house, Routes.HOME),
        BottomBarItem(strings.navCards, R.drawable.credit_card, Routes.CARD),
        BottomBarItem(strings.navAnalytics, R.drawable.chart, Routes.ANALYTICS)
    )

    val themeColors = AppTheme.colors
    val isLight = themeColors.mode == AppThemeMode.LIGHT
    val barColor = if (isLight) Color(0xFCFFFFFF) else themeColors.cardBg
    val barBorderColor = themeColors.cardBorder
    val selectedIconColor = if (isLight) themeColors.accentSecondary else themeColors.accentPrimary
    val selectedPillColor = if (isLight) themeColors.accentSecondarySurface else themeColors.accentPrimarySurface
    val unselectedColor = themeColors.textMuted

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 12.dp),
        color = barColor,
        border = BorderStroke(themeColors.cardBorderWidthDp.dp, barBorderColor),
        tonalElevation = 0.dp,
        shadowElevation = if (isLight) 6.dp else 0.dp,
        shape = RoundedCornerShape(32.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = currentRoute == item.route || (currentRoute == null && item.route == Routes.HOME)
                val interactionSource = remember { MutableInteractionSource() }

                // Плавная анимация цвета иконки и фона плашки
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) selectedIconColor else unselectedColor,
                    label = "contentColor"
                )
                val pillBackground by animateColorAsState(
                    targetValue = if (isSelected) selectedPillColor else Color.Transparent,
                    label = "pillBackground"
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(32.dp))
                        .background(pillBackground)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null // Без стандартного серого блика
                        ) {
                            if (navController.currentDestination?.route != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(item.iconRes),
                            contentDescription = item.title,
                            tint = contentColor,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = item.title,
                            color = contentColor,
                            fontSize = if (item.title.length > 10) 11.sp else 13.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun BottomBarPreview() {
    val navController = rememberNavController()
    BottomBar(navController = navController)
}
