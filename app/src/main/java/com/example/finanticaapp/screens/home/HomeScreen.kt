package com.example.finanticaapp.screens.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.R
import com.example.finanticaapp.components.AppBackground
import com.example.finanticaapp.components.BillCard
import com.example.finanticaapp.components.BillItem
import com.example.finanticaapp.components.CardCredentials
import com.example.finanticaapp.components.CardIndicators
import com.example.finanticaapp.components.SavingsCard
import com.example.finanticaapp.components.SwipeableBankCards
import com.example.finanticaapp.components.TrackingCard
import com.example.finanticaapp.components.UserHeader
import com.example.finanticaapp.components.UserInfo
import com.example.finanticaapp.naviagtion.Routes
import com.example.finanticaapp.naviagtion.navigateSingleTop
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode

@Composable
fun HomeScreen(navController: NavHostController) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val currency = AppLocalization.currency
    var isBalanceVisible by remember { mutableStateOf(true) }
    var selectedCardIndex by remember { mutableIntStateOf(0) }
    val cards = remember(colors.mode, strings) {
        if (colors.mode == AppThemeMode.LIGHT) {
            listOf(
                CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 8842",
                    debitOrCredit = strings.platinumDebit,
                    bankingName = "aura"
                ),
                CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 4419",
                    debitOrCredit = strings.midnightIndigo,
                    bankingName = "aura",
                    gradientColors = listOf(Color(0xFF1E1B4B), Color(0xFF2D2A6E), Color(0xFF4338CA)),
                    textColor = Color.White,
                    networkColor = Color(0xFFC7D2FE)
                ),
                CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 1094",
                    debitOrCredit = strings.mintSky,
                    bankingName = "aura",
                    gradientColors = listOf(Color(0xFF2CC5A3), Color(0xFF4BA8F5), Color(0xFF6B6FF5)),
                    textColor = Color.White,
                    networkColor = Color.White.copy(alpha = 0.92f)
                )
            )
        } else {
            listOf(
                CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 8842",
                    debitOrCredit = strings.platinumDebit,
                    bankingName = "aura"
                ),
                CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 4419",
                    debitOrCredit = strings.blackCredit,
                    bankingName = "aura",
                    gradientColors = listOf(Color(0xFF282545), Color(0xFF1D1F33), Color(0xFF5D3FD3)),
                    textColor = Color.White,
                    networkColor = Color(0xFFC4B5FD)
                ),
                CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 1094",
                    debitOrCredit = strings.virtualSavings,
                    bankingName = "aura",
                    gradientColors = listOf(Color(0xFF0D3B36), Color(0xFF0F594F), Color(0xFF03D68C)),
                    textColor = Color.White,
                    networkColor = Color(0xFFB2F0D9)
                )
            )
        }
    }
    var rentAutoPay by remember { mutableStateOf(true) }
    var wifiAutoPay by remember { mutableStateOf(false) }
    val bills = listOf(
        BillItem(
            title = strings.rent,
            dueDate = strings.nov01,
            amount = currency.formatFromUsd(1200.0),
            iconRes = R.drawable.house,
            iconTint = colors.iconTintSecondary,
            iconBg = colors.iconBgSecondary,
            isAutoPay = rentAutoPay
        ),
        BillItem(
            title = "Wi-Fi",
            dueDate = strings.nov03,
            amount = currency.formatFromUsd(55.0),
            iconVector = Icons.Default.Wifi,
            iconTint = colors.iconTintPrimary,
            iconBg = colors.iconBgPrimary,
            isAutoPay = wifiAutoPay
        )
    )

    val balanceGradient = Brush.horizontalGradient(
        colors = listOf(
            colors.gradientStart,
            colors.gradientMiddle,
            colors.gradientEnd
        )
    )

    AppBackground {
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
                    text = strings.totalBalance,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = colors.textSecondary,
                    letterSpacing = 0.5.sp
                )

                val eyeInteraction = remember { MutableInteractionSource() }
                val isEyePressed by eyeInteraction.collectIsPressedAsState()
                val eyeScale by animateFloatAsState(
                    targetValue = if (isEyePressed) 0.90f else 1f,
                    animationSpec = tween(120),
                    label = "eyeScale"
                )

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .graphicsLayer {
                            scaleX = eyeScale
                            scaleY = eyeScale
                        }
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = eyeInteraction,
                            indication = null
                        ) { isBalanceVisible = !isBalanceVisible },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.view),
                        contentDescription = "Toggle balance visibility",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Text(
                text = if (isBalanceVisible) currency.formatFromUsd(12450.0) else "****",
                style = TextStyle(brush = balanceGradient),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            SwipeableBankCards(
                cards = cards,
                selectedIndex = selectedCardIndex,
                onSelectedIndexChange = { selectedCardIndex = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            CardIndicators(
                totalCount = cards.size,
                selectedIndex = selectedCardIndex,
                onIndicatorClick = { selectedCardIndex = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TrackingCard(
                    modifier = Modifier.weight(1f),
                    onSeeAllClick = { navController.navigateSingleTop(Routes.TRANSACTION) }
                )
                SavingsCard(
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = strings.upcomingBills,
                    fontSize = 11.sp,
                    color = colors.textSecondary,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )

                TextButton(onClick = { navController.navigateSingleTop(Routes.ALL_BILLS) }) {
                    Text(
                        text = strings.viewAll,
                        fontSize = 11.sp,
                        color = colors.accentPrimary,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                bills.forEachIndexed { index, bill ->
                    BillCard(
                        bill = bill,
                        onAutoPayToggle = { enabled ->
                            if (index == 0) rentAutoPay = enabled else wifiAutoPay = enabled
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Отступ снизу, чтобы плавающий BottomBar не перекрывал карточки счетов
            Spacer(modifier = Modifier.height(110.dp))

        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    HomeScreen(navController = rememberNavController())
}
