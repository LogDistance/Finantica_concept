package com.example.finanticaapp.screens.settings

import android.widget.Toast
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.components.AppBackground
import com.example.finanticaapp.components.AppLocales
import com.example.finanticaapp.components.AppearanceCard
import com.example.finanticaapp.components.ExportCSV
import com.example.finanticaapp.components.LocalePickerDialog
import com.example.finanticaapp.components.PreferencesCard
import com.example.finanticaapp.components.SettingsUserCard
import com.example.finanticaapp.components.UserInitials
import com.example.finanticaapp.naviagtion.safePopBackStack
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.localization.LocalCurrencyLocale
import com.example.finanticaapp.ui.localization.LocalLanguageLocale
import com.example.finanticaapp.ui.localization.LocalOnCurrencyChange
import com.example.finanticaapp.ui.localization.LocalOnLanguageChange
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode
import com.example.finanticaapp.ui.theme.FinanticaAppTheme
import com.example.finanticaapp.ui.theme.LocalOnThemeModeChange
import com.example.finanticaapp.ui.theme.LocalThemeMode
import java.util.Locale

@Composable
fun SettingsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val themeMode = LocalThemeMode.current
    val onThemeModeChange = LocalOnThemeModeChange.current

    val selectedLanguage = LocalLanguageLocale.current
    val onLanguageChange = LocalOnLanguageChange.current
    val selectedCurrency = LocalCurrencyLocale.current
    val onCurrencyChange = LocalOnCurrencyChange.current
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
                        tint = colors.textPrimary
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.settingsTitle,
                    color = colors.textPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            SettingsUserCard(
                initials = UserInitials("MK", "Max K.", subtitle = strings.personalAccount)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.appearanceSection,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textSecondary,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppearanceCard(
                selectedMode = themeMode,
                onModeSelect = onThemeModeChange
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.preferencesSection,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textSecondary,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            PreferencesCard(
                languageLocale = selectedLanguage,
                currencyLocale = selectedCurrency,
                onLanguageClick = { showLanguageDialog = true },
                onCurrencyClick = { showCurrencyDialog = true }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.dataSection,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textSecondary,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            ExportCSV(
                onExportClick = {
                    Toast.makeText(context, strings.exportToastMessage, Toast.LENGTH_SHORT).show()
                }
            )

            Spacer(modifier = Modifier.height(32.dp))
        }

        if (showLanguageDialog) {
            LocalePickerDialog(
                title = strings.chooseLanguage,
                options = AppLocales.languages,
                selectedLocale = selectedLanguage,
                optionLabel = AppLocales::formatLanguageName,
                onSelect = onLanguageChange,
                onDismiss = { showLanguageDialog = false }
            )
        }

        if (showCurrencyDialog) {
            LocalePickerDialog(
                title = strings.chooseCurrency,
                options = AppLocales.currencies,
                selectedLocale = selectedCurrency,
                optionLabel = { locale -> AppLocales.formatCurrencyFull(locale, strings) },
                onSelect = onCurrencyChange,
                onDismiss = { showCurrencyDialog = false }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    var previewMode by remember { mutableStateOf(AppThemeMode.DARK) }
    FinanticaAppTheme(
        themeMode = previewMode,
        onThemeModeChange = { previewMode = it }
    ) {
        SettingsScreen(navController = rememberNavController())
    }
}
