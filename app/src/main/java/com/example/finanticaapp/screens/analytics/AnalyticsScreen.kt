package com.example.finanticaapp.screens.analytics

import android.R.attr.fontWeight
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
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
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
import androidx.compose.ui.graphics.Color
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

@Composable
fun AnalyticsScreen(navController: NavHostController) {
    AppBackground {
        var selectedPeriod by remember { mutableStateOf(AnalyticsPeriod.MONTH) }
        val selectedIconColor = Color(0xFF03D68C)       // Неоново-мятный акцент
        val selectedPillColor = Color(0xFF0F282A)
        val iconColor = Color(0xFFA78BFA)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())) {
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
            ){
                Text(
                    text = "Analytics",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    letterSpacing = 0.5.sp)
                Box(modifier = Modifier
                    .width(150.dp)
                    .size(40.dp)
                    .clip(shape = RoundedCornerShape(24.dp))
                    .border(width = 1.dp, color = selectedIconColor, shape = RoundedCornerShape(24.dp))
                    .background(selectedPillColor)
                    ){
                    TextButton(
                        onClick = { /* TODO: Handle export */ }

                    ) {
                        Text(
                            text = "Export to CSV",
                            color = selectedIconColor,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(
                            imageVector = Icons.Filled.Cached,
                            contentDescription = "Export icon",
                            tint = selectedIconColor
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(22.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                    Icon(imageVector = Icons.Outlined.CalendarMonth, contentDescription = "",
                        modifier = Modifier.size(24.dp),
                        tint = iconColor)
                Spacer(modifier = Modifier.width(8.dp))

                Text("December 2026",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Gray)
                Spacer(modifier = Modifier.width(120.dp))

                DatepickerRow(selectedPeriod = selectedPeriod,
                    onPeriodSelected = { selectedPeriod = it },
                    modifier = Modifier.width(140.dp))
                }
            Spacer(modifier = Modifier.height(16.dp))

            BudgetCard(budget = Budget(5400.00, 2480, 7880))

            Spacer(modifier = Modifier.height(16.dp))
            TotalSpentCard(modifier = Modifier.padding(horizontal = 16.dp))




        }
    }
    }


@Preview(showBackground = true)
@Composable
fun AnalyticsScreenPreview() {
    AnalyticsScreen(navController = rememberNavController())
}
