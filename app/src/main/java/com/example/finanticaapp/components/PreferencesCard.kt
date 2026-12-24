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
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.finanticaapp.R
import java.util.Currency
import java.util.Locale

object AppLocales {
    val languages: List<Locale> = listOf(
        Locale.US,
        Locale.forLanguageTag("ru-RU"),
        Locale.forLanguageTag("hy-AM")
    )

    val currencies: List<Locale> = listOf(
        Locale.US,
        Locale.GERMANY,
        Locale.forLanguageTag("ru-RU"),
        Locale.forLanguageTag("hy-AM")
    )

    fun formatLanguageName(locale: Locale): String {
        val raw = locale.getDisplayLanguage(locale)
        return raw.replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase(locale) else char.toString()
        }
    }

    fun formatCurrencyShort(locale: Locale): String {
        val currency = runCatching { Currency.getInstance(locale) }.getOrNull()
            ?: Currency.getInstance(Locale.US)
        return "${currency.currencyCode} (${currency.symbol})"
    }

    fun formatCurrencyFull(locale: Locale): String {
        val currency = runCatching { Currency.getInstance(locale) }.getOrNull()
            ?: Currency.getInstance(Locale.US)
        return "${currency.currencyCode} (${currency.symbol}) • ${currency.displayName}"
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
    val cardBg = Color(0xFF11121C)
    val cardBorder = Color(0xFF1E2030)
    val cardShape = RoundedCornerShape(24.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(cardBg)
            .border(width = 1.dp, color = cardBorder, shape = cardShape)
    ) {
        PreferenceRow(
            icon = painterResource(R.drawable.languages),
            iconBg = Color(0xFF1E1D2F),
            iconColor = Color(0xFFA78BFA),
            title = "Language",
            subtitle = "App display language",
            selectedValue = AppLocales.formatLanguageName(languageLocale),
            onClick = onLanguageClick
        )

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 1.dp,
            color = cardBorder
        )

        PreferenceRow(
            icon = painterResource(R.drawable.coins),
            iconBg = Color(0xFF1E1D2F),
            iconColor = Color(0xFFA68AF8),
            title = "Currency",
            subtitle = "Primary account currency",
            selectedValue = AppLocales.formatCurrencyShort(currencyLocale),
            onClick = onCurrencyClick
        )
    }
}

@Composable
private fun PreferenceRow(
    icon: Painter,
    iconBg: Color,
    iconColor: Color,
    title: String,
    subtitle: String,
    selectedValue: String,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val rowBg by animateColorAsState(
        targetValue = if (isPressed) Color(0xFF191B2A) else Color.Transparent,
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
                painter = icon,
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
                color = Color.White
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color(0xFF7A7E8D)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = selectedValue,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF03D68C)
        )

        Spacer(modifier = Modifier.width(4.dp))

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFF7A7E8D),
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
    val dialogShape = RoundedCornerShape(24.dp)

    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(dialogShape)
                .background(Color(0xFF11121C))
                .border(1.dp, Color(0xFF1E2030), dialogShape)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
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
                        .background(if (isSelected) Color(0xFF0F282A) else Color(0xFF181926))
                        .border(
                            width = 1.dp,
                            color = if (isSelected) Color(0xFF03D68C).copy(alpha = 0.5f) else Color.Transparent,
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
                        color = if (isSelected) Color(0xFF03D68C) else Color.White,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )

                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Selected",
                            tint = Color(0xFF03D68C),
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
                optionLabel = AppLocales::formatCurrencyFull,
                onSelect = { selectedCurrency = it },
                onDismiss = { showCurrencyDialog = false }
            )
        }
    }
}
