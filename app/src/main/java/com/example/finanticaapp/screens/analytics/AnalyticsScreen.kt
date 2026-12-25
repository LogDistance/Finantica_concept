package com.example.finanticaapp.screens.analytics

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cached
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.components.AnalyticsPeriod
import com.example.finanticaapp.components.AppBackground
import com.example.finanticaapp.components.Budget
import com.example.finanticaapp.components.BudgetCard
import com.example.finanticaapp.components.DatepickerRow
import com.example.finanticaapp.components.TotalSpentCard
import com.example.finanticaapp.components.UserHeader
import com.example.finanticaapp.components.UserInfo
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme

@Composable
fun AnalyticsScreen(navController: NavHostController) {
    AppBackground {
        val colors = AppTheme.colors
        val strings = AppLocalization.strings
        var selectedPeriod by remember { mutableStateOf(AnalyticsPeriod.MONTH) }
        val selectedIconColor = colors.accentPrimary
        val selectedPillColor = colors.accentPrimarySurface
        val iconColor = colors.accentSecondary

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
        ) {
            UserHeader(
                userInfo = UserInfo(
                    userInitials = "MK",
                    fullName = "Max K."
                ),
                navController = navController,
                onProfileClick = { },
                onSearchClick = { },
                onNotificationClick = { }
            )
            Spacer(modifier = Modifier.height(22.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.analyticsTitle,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    letterSpacing = 0.5.sp
                )
                Box(
                    modifier = Modifier
                        .height(40.dp)
                        .clip(shape = RoundedCornerShape(24.dp))
                        .border(
                            width = 1.dp,
                            color = colors.accentPrimaryBorder,
                            shape = RoundedCornerShape(24.dp)
                        )
                        .background(selectedPillColor)
                ) {
                    TextButton(
                        onClick = { /* TODO: Handle export */ }
                    ) {
                        Text(
                            text = strings.exportToCsvUpper,
                            color = selectedIconColor,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Filled.Cached,
                            contentDescription = "Export icon",
                            tint = selectedIconColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(22.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarMonth,
                        contentDescription = "Calendar",
                        modifier = Modifier.size(20.dp),
                        tint = iconColor
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (selectedPeriod) {
                            AnalyticsPeriod.WEEK -> strings.periodWeekRange
                            AnalyticsPeriod.MONTH -> strings.periodMonthRange
                            AnalyticsPeriod.YEAR -> "2026"
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textSecondary
                    )
                }

                DatepickerRow(
                    selectedPeriod = selectedPeriod,
                    onPeriodSelected = { selectedPeriod = it },
                    modifier = Modifier.width(136.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            BudgetCard(budget = Budget(5400.00, 2480, 7880))

            Spacer(modifier = Modifier.height(16.dp))
            TotalSpentCard(modifier = Modifier.padding(horizontal = 16.dp))

            Spacer(modifier = Modifier.height(110.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnalyticsScreenPreview() {
    AnalyticsScreen(navController = rememberNavController())
}
