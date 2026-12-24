package com.example.finanticaapp.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.components.AppBackground
import com.example.finanticaapp.components.AppLocales
import com.example.finanticaapp.components.LocalePickerDialog
import com.example.finanticaapp.components.PreferencesCard
import com.example.finanticaapp.components.SettingsUserCard
import com.example.finanticaapp.components.UserInitials
import com.example.finanticaapp.naviagtion.safePopBackStack
import java.util.Locale

@Composable
fun SettingsScreen(navController: NavHostController) {
    var selectedLanguage by remember { mutableStateOf(Locale.US) }
    var selectedCurrency by remember { mutableStateOf(Locale.US) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }

    AppBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.safePopBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Settings",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            SettingsUserCard(
                initials = UserInitials("MK", "Max K.")
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "PREFERENCES",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            PreferencesCard(
                languageLocale = selectedLanguage,
                currencyLocale = selectedCurrency,
                onLanguageClick = { showLanguageDialog = true },
                onCurrencyClick = { showCurrencyDialog = true }
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "DATA",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray,
                letterSpacing = 0.5.sp
            )
        }

        if (showLanguageDialog) {
            LocalePickerDialog(
                title = "Choose language",
                options = AppLocales.languages,
                selectedLocale = selectedLanguage,
                optionLabel = AppLocales::formatLanguageName,
                onSelect = { selectedLanguage = it },
                onDismiss = { showLanguageDialog = false }
            )
        }

        if (showCurrencyDialog) {
            LocalePickerDialog(
                title = "Choose currency",
                options = AppLocales.currencies,
                selectedLocale = selectedCurrency,
                optionLabel = AppLocales::formatCurrencyFull,
                onSelect = { selectedCurrency = it },
                onDismiss = { showCurrencyDialog = false }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    SettingsScreen(navController = rememberNavController())
}
