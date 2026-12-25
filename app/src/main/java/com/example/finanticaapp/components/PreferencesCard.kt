package com.example.finanticaapp.components

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.finanticaapp.ui.localization.AppCurrency
import com.example.finanticaapp.ui.localization.AppLanguage
import com.example.finanticaapp.ui.localization.AppLocalization
import com.example.finanticaapp.ui.localization.AppStrings
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.cardBrush
import java.util.Locale

object AppLocales {
    val languages: List<Locale> = AppLanguage.entries.map { it.locale }

    val currencies: List<Locale> = AppCurrency.entries.map { it.locale }

    fun formatLanguageName(locale: Locale): String = AppLanguage.fromLocale(locale).nativeName

    fun formatCurrencyShort(locale: Locale): String {
        val currency = AppCurrency.fromLocale(locale)
        return "${currency.code} (${currency.symbol})"
    }

    fun formatCurrencyFull(locale: Locale, strings: AppStrings? = null): String {
        val currency = AppCurrency.fromLocale(locale)
        val displayName = when (currency) {
            AppCurrency.USD -> strings?.currencyNameUsd ?: "US Dollar"
            AppCurrency.EUR -> strings?.currencyNameEur ?: "Euro"
            AppCurrency.RUB -> strings?.currencyNameRub ?: "Russian Ruble"
            AppCurrency.AMD -> strings?.currencyNameAmd ?: "Armenian Dram"
        }
        return "${currency.code} (${currency.symbol}) • $displayName"
    }
}

@Composable
fun PreferencesCard(
    languageLocale: Locale = Locale.US,
    currencyLocale: Locale = Locale.US,
    onLanguageClick: () -> Unit = {},
    onCurrencyClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors
    val strings = AppLocalization.strings
    val cardShape = RoundedCornerShape(24.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(colors.cardBrush())
            .border(width = colors.cardBorderWidthDp.dp, color = colors.cardBorder, shape = cardShape)
    ) {
        PreferenceRow(
            icon = Icons.Outlined.Translate,
            iconBg = colors.iconBgSecondary,
            iconColor = colors.iconTintSecondary,
            title = strings.languageTitle,
            subtitle = strings.languageSubtitle,
            selectedValue = AppLocales.formatLanguageName(languageLocale),
            onClick = onLanguageClick
        )

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 1.dp,
            color = colors.divider
        )

        PreferenceRow(
            icon = Icons.Outlined.AttachMoney,
            iconBg = colors.iconBgPrimary,
            iconColor = colors.iconTintPrimary,
            title = strings.currencyTitle,
            subtitle = strings.currencySubtitle,
            selectedValue = AppLocales.formatCurrencyShort(currencyLocale),
            onClick = onCurrencyClick
        )
    }
}

@Composable
private fun PreferenceRow(
    icon: ImageVector,
    iconBg: Color,
    iconColor: Color,
    title: String,
    subtitle: String,
    selectedValue: String,
    onClick: () -> Unit
) {
    val colors = AppTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val rowBg by animateColorAsState(
        targetValue = if (isPressed) colors.pressOverlay else Color.Transparent,
        animationSpec = tween(120),
        label = "preferenceRowBg"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(rowBg)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconColor,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = colors.textSecondary
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = selectedValue,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = colors.accentPrimary
        )

        Spacer(modifier = Modifier.width(4.dp))

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = colors.textSecondary,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun LocalePickerDialog(
    title: String,
    options: List<Locale>,
    selectedLocale: Locale,
    optionLabel: (Locale) -> String,
    onSelect: (Locale) -> Unit,
    onDismiss: () -> Unit
) {
    val colors = AppTheme.colors
    val dialogShape = RoundedCornerShape(24.dp)

    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(dialogShape)
                .background(colors.cardBg)
                .border(colors.cardBorderWidthDp.dp, colors.cardBorder, dialogShape)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                color = colors.textPrimary,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            options.forEach { locale ->
                val isSelected = locale == selectedLocale
                val itemShape = RoundedCornerShape(14.dp)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(itemShape)
                        .background(if (isSelected) colors.accentPrimarySurface else colors.cardElevatedBg)
                        .border(
                            width = 1.dp,
                            color = if (isSelected) colors.accentPrimaryBorder else Color.Transparent,
                            shape = itemShape
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            onSelect(locale)
                            onDismiss()
                        }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = optionLabel(locale),
                        color = if (isSelected) colors.accentPrimary else colors.textPrimary,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )

                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Selected",
                            tint = colors.accentPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun PreferencesCardPreview() {
    var selectedLanguage by remember { mutableStateOf(Locale.US) }
    var selectedCurrency by remember { mutableStateOf(Locale.US) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .background(Color(0xFF0F131D))
            .padding(16.dp)
    ) {
        PreferencesCard(
            languageLocale = selectedLanguage,
            currencyLocale = selectedCurrency,
            onLanguageClick = { showLanguageDialog = true },
            onCurrencyClick = { showCurrencyDialog = true }
        )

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
                optionLabel = { AppLocales.formatCurrencyFull(it) },
                onSelect = { selectedCurrency = it },
                onDismiss = { showCurrencyDialog = false }
            )
        }
    }
}
