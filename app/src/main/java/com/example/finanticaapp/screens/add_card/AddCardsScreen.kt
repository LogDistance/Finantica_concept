package com.example.finanticaapp.screens.add_card

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.components.AppBackground

@Composable
fun AddCards(navController: NavHostController) {
    AppBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            Text(text = "Add New Card")
            // Add form fields for card details here
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardAdd(){
    AddCards(navController = rememberNavController())
}