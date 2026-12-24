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

@Composable
fun HomeScreen(navController: NavHostController) {
    var isBalanceVisible by remember { mutableStateOf(true) }
    var selectedCardIndex by remember { mutableIntStateOf(0) }
    val cards = remember {
        listOf(
            CardCredentials(
                cardHolderName = "Max K.",
                cardNumber = "* 8842",
                debitOrCredit = "Platinum debit",
                bankingName = "aura"
            ),
            CardCredentials(
                cardHolderName = "Max K.",
                cardNumber = "* 4419",
                debitOrCredit = "Black credit",
                bankingName = "aura",
                gradientColors = listOf(Color(0xFF282545), Color(0xFF1D1F33), Color(0xFF5D3FD3)),
                textColor = Color.White,
                networkColor = Color(0xFFC4B5FD)
            ),
            CardCredentials(
                cardHolderName = "Max K.",
                cardNumber = "* 1094",
                debitOrCredit = "Virtual savings",
                bankingName = "aura",
                gradientColors = listOf(Color(0xFF0D3B36), Color(0xFF0F594F), Color(0xFF03D68C)),
                textColor = Color.White,
                networkColor = Color(0xFFB2F0D9)
            )
        )
    }
    val bills = remember {
        mutableStateListOf(
            BillItem(
                title = "Rent",
                dueDate = "NOV 01",
                amount = "$1,200.00",
                iconRes = R.drawable.house,
                iconTint = Color(0xFFB48EFA),
                iconBg = Color(0xFF261D3B),
                isAutoPay = true
            ),
            BillItem(
                title = "Wi-Fi",
                dueDate = "NOV 03",
                amount = "$55.00",
                iconVector = Icons.Default.Wifi,
                iconTint = Color(0xFF03D68C),
                iconBg = Color(0xFF0F2D27),
                isAutoPay = false
            )
        )
    }

    val balanceGradient = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFFB191E7),
            Color(0xFFA1E7D8),
            Color(0xFF7CECC5)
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
                    text = "TOTAL BALANCE",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Gray,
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
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Text(
                text = if (isBalanceVisible) "$12,450.00" else "****",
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
                    text = "UPCOMING BILLS",
                    fontSize = 11.sp,
                    color = Color(0xFF7A7E8D),
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )

                TextButton(onClick = { navController.navigateSingleTop(Routes.ALL_BILLS) }) {
                    Text(
                        text = "View All",
                        fontSize = 11.sp,
                        color = Color(0xFF03D28A),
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
                            bills[index] = bill.copy(isAutoPay = enabled)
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
