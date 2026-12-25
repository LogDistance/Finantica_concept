package com.example.finanticaapp.screens.cards_screen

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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.R
import com.example.finanticaapp.components.AppBackground
import com.example.finanticaapp.components.BankCard
import com.example.finanticaapp.components.CardCredentials
import com.example.finanticaapp.components.CardIndicator
import com.example.finanticaapp.components.CardIndicators
import com.example.finanticaapp.components.CardOptions
import com.example.finanticaapp.components.CardSettingsItem
import com.example.finanticaapp.components.LimitCardData
import com.example.finanticaapp.components.MonthlyLimitCard
import com.example.finanticaapp.components.SecurityCard
import com.example.finanticaapp.components.UserHeader
import com.example.finanticaapp.components.UserInfo
import com.example.finanticaapp.naviagtion.Routes
import com.example.finanticaapp.naviagtion.navigateSingleTop
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode

@Composable
fun CardsScreen(navController: NavHostController) {
    AppBackground {
        val colors = AppTheme.colors
        val strings = AppLocalization.strings
        var selectedCardIndex by remember { mutableIntStateOf(0) }
        val selectedIconColor = colors.accentPrimary
        val selectedPillColor = colors.accentPrimarySurface

        var isFrozen by remember { mutableStateOf(false) }
        var showDetails by remember { mutableStateOf(false) }
        var settingsOn by remember { mutableStateOf(false) }
        var moreExpand by remember { mutableStateOf(false) }
        var onlinePaymentsEnabled by remember { mutableStateOf(true) }

        val items = listOf(CardSettingsItem(
                label = if (isFrozen) strings.unfreezeCard else strings.freezeCard,
            isActive = isFrozen, onClick = {isFrozen =!isFrozen},
                icon = painterResource(R.drawable.snowflake)), CardSettingsItem(
                label = strings.showDetails,
                icon = painterResource(R.drawable.scanface),
                isActive = showDetails, onClick = {showDetails = !showDetails}), CardSettingsItem(
                label = strings.settingsLabel,
                icon = painterResource(R.drawable.settings2),isActive = settingsOn, onClick = {settingsOn = !settingsOn}), CardSettingsItem(
                label = strings.moreLabel,
                icon = painterResource(R.drawable.ellipsis),isActive = moreExpand, onClick = {moreExpand = !moreExpand}
            )
        )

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
                    text = strings.yourCards,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    letterSpacing = 0.5.sp

                )

                val addCardInteraction = remember { MutableInteractionSource() }
                val isAddCardPressed by addCardInteraction.collectIsPressedAsState()
                val addCardScale by animateFloatAsState(
                    targetValue = if (isAddCardPressed) 0.92f else 1f,
                    animationSpec = tween(120),
                    label = "addCardScale"
                )

                val isLight = colors.mode == AppThemeMode.LIGHT
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .graphicsLayer {
                            scaleX = addCardScale
                            scaleY = addCardScale
                        }
                        .clip(shape = CircleShape)
                        .background(if (isLight) colors.iconBgSecondary else selectedPillColor)
                        .border(
                            width = 1.dp,
                            color = if (isLight) colors.accentSecondary else colors.accentPrimaryBorder,
                            shape = CircleShape
                        )
                        .clickable(
                            interactionSource = addCardInteraction,
                            indication = null
                        ) { navController.navigateSingleTop(Routes.ADD_CARD_SCREEN) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Card",
                        tint = if (isLight) colors.iconTintSecondary else selectedIconColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            BankCard(
                credentials = CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 8842",
                    debitOrCredit = strings.platinumDebit,
                    bankingName = "aura"
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(shape = CircleShape)
                        .background(if (isFrozen) colors.textMuted else selectedIconColor)
                        .size(8.dp)
                ){}
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isFrozen) strings.cardFrozen else strings.cardActive,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = if (isFrozen) colors.textMuted else selectedIconColor,
                    letterSpacing = 0.5.sp

                )


            }
            Spacer(modifier = Modifier.height(16.dp))
            CardOptions(
                items = items
            )
            Spacer(modifier = Modifier.height(12.dp))
            MonthlyLimitCard(
                modifier = Modifier.padding(horizontal = 16.dp),
                cardLimit = LimitCardData(
                    availableCash = 5000,
                    spentCash = 1400,
                    availablePercentage = 0.73f,
                    availableUntilText = strings.availableUntil31Dec
                )
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.youAreInControl,
                    color = colors.textSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp

                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            SecurityCard(
                modifier = Modifier.padding(horizontal = 16.dp),
                onlinePaymentsEnabled = onlinePaymentsEnabled,
                onOnlinePaymentsToggle = { onlinePaymentsEnabled = it },
                onSecurityPinClick = { navController.navigateSingleTop(Routes.SECURITY_PIN) }
            )

            Spacer(modifier = Modifier.height(110.dp))


        }
    }
}


@Preview(showBackground = true)
@Composable
fun CardsScreenPreview() {
    CardsScreen(navController = rememberNavController())
}
