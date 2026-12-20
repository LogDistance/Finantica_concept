package com.example.finanticaapp.screens.cards_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.example.finanticaapp.components.UserHeader
import com.example.finanticaapp.components.UserInfo
import com.example.finanticaapp.naviagtion.Routes

@Composable
fun CardsScreen(navController: NavHostController) {
    AppBackground {
        var selectedCardIndex by remember { mutableIntStateOf(0) }
        val selectedIconColor = Color(0xFF03D68C)       // Неоново-мятный акцент
        val selectedPillColor = Color(0xFF0F282A)

        val items = listOf(CardSettingsItem(
                label = "Freeze card",
                icon = painterResource(R.drawable.snowflake)), CardSettingsItem(
                label = "Show details",
                icon = painterResource(R.drawable.scanface),
                isActive = true), CardSettingsItem(
                label = "Settings",
                icon = painterResource(R.drawable.settings2)), CardSettingsItem(
                label = "More",
                icon = painterResource(R.drawable.ellipsis)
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
                    text = "Your Cards",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    letterSpacing = 0.5.sp

                )

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(shape = CircleShape)
                        .background(selectedPillColor)
                        .border(width = 1.dp, color = selectedIconColor, shape = CircleShape)


                ){
                    IconButton(
                        onClick = { navController.navigate(Routes.ADD_CARD_SCREEN) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Card",
                            tint = selectedIconColor,
                            modifier = Modifier.size(24.dp)

                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            BankCard(
                credentials = CardCredentials(
                    cardHolderName = "Max K.",
                    cardNumber = "* 8842",
                    debitOrCredit = "Platinum debit",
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
                        .background(selectedIconColor)
                        .size(8.dp)
                ){}
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Card is active",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = selectedIconColor,
                    letterSpacing = 0.5.sp

                )


            }
            Spacer(modifier = Modifier.height(16.dp))
            CardOptions(
                items = items
            )




        }
    }
}


@Preview(showBackground = true)
@Composable
fun CardsScreenPreview() {
    CardsScreen(navController = rememberNavController())
}
