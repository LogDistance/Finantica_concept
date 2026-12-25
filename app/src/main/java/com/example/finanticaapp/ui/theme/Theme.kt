package com.example.finanticaapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.finanticaapp.ui.localization.AppCurrency
import com.example.finanticaapp.ui.localization.LocalAppCurrency
import com.example.finanticaapp.ui.localization.LocalAppStrings
import com.example.finanticaapp.ui.localization.LocalCurrencyLocale
import com.example.finanticaapp.ui.localization.LocalLanguageLocale
import com.example.finanticaapp.ui.localization.LocalOnCurrencyChange
import com.example.finanticaapp.ui.localization.LocalOnLanguageChange
import com.example.finanticaapp.ui.localization.stringsForLocale
import java.util.Locale

enum class AppThemeMode(val title: String, val subtitle: String) {
    DARK("Dark", "Deep fintech navy"),
    LIGHT("Light", "Clean daylight"),
    INVERSE("Inverse", "Colorblind high-contrast")
}

@Immutable
data class AppColors(
    val mode: AppThemeMode,
    val isDark: Boolean,
    val screenBg: Color,
    val glowPrimary: Color,
    val glowSecondary: Color,
    val cardBg: Color,
    val cardGradientColors: List<Color>,
    val cardElevatedBg: Color,
    val cardBorder: Color,
    val cardBorderWidthDp: Float,
    val divider: Color,
    val trackBg: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val accentPrimary: Color,
    val accentPrimarySurface: Color,
    val accentPrimaryBorder: Color,
    val accentSecondary: Color,
    val accentSecondarySurface: Color,
    val accentTertiary: Color,
    val accentTertiarySurface: Color,
    val iconBgPrimary: Color,
    val iconTintPrimary: Color,
    val iconBgSecondary: Color,
    val iconTintSecondary: Color,
    val iconBgTertiary: Color,
    val iconTintTertiary: Color,
    val danger: Color,
    val dangerSurface: Color,
    val dangerBorder: Color,
    val pressOverlay: Color,
    val switchThumb: Color,
    val gradientStart: Color,
    val gradientMiddle: Color,
    val gradientEnd: Color,
    val budgetAmountStart: Color,
    val budgetAmountEnd: Color,
    val buttonContent: Color
)

val DarkAppColors = AppColors(
    mode = AppThemeMode.DARK,
    isDark = true,
    screenBg = Color(0xFF0F131D),
    glowPrimary = Color(0xFF6E40C9).copy(alpha = 0.35f),
    glowSecondary = Color(0xFF3DA185).copy(alpha = 0.20f),
    cardBg = Color(0xFF11121C),
    cardGradientColors = listOf(Color(0xFF151624), Color(0xFF11121C)),
    cardElevatedBg = Color(0xFF181926),
    cardBorder = Color(0xFF1E2030),
    cardBorderWidthDp = 1f,
    divider = Color(0xFF1E2030),
    trackBg = Color(0xFF1E2230),
    textPrimary = Color(0xFFF8FAFC),
    textSecondary = Color(0xFF7A7E8D),
    textMuted = Color(0xFF52526A),
    accentPrimary = Color(0xFF03D68C),
    accentPrimarySurface = Color(0xFF0F282A),
    accentPrimaryBorder = Color(0xFF083A2E),
    accentSecondary = Color(0xFFA78BFA),
    accentSecondarySurface = Color(0xFF1E1D2F),
    accentTertiary = Color(0xFFE5A073),
    accentTertiarySurface = Color(0xFF2E221D),
    iconBgPrimary = Color(0xFF0F282A),
    iconTintPrimary = Color(0xFF03D68C),
    iconBgSecondary = Color(0xFF1E1D2F),
    iconTintSecondary = Color(0xFFA78BFA),
    iconBgTertiary = Color(0xFF2E221D),
    iconTintTertiary = Color(0xFFE5A073),
    danger = Color(0xFFFF6B8A),
    dangerSurface = Color(0xFF2B1822),
    dangerBorder = Color(0xFF5A293F),
    pressOverlay = Color(0xFF191B2A),
    switchThumb = Color(0xFF66F2A8),
    gradientStart = Color(0xFFC4B4FB),
    gradientMiddle = Color(0xFF9EEAD8),
    gradientEnd = Color(0xFF7CECC5),
    budgetAmountStart = Color(0xFFE6FFF4),
    budgetAmountEnd = Color(0xFF8BEFC0),
    buttonContent = Color(0xFF12202B)
)

val LightAppColors = AppColors(
    mode = AppThemeMode.LIGHT,
    isDark = false,
    screenBg = Color(0xFFD2D4E2),
    glowPrimary = Color(0xFF9C93E8).copy(alpha = 0.42f),
    glowSecondary = Color(0xFF7FD8CE).copy(alpha = 0.30f),
    cardBg = Color(0xFFF9F8FE),
    cardGradientColors = listOf(
        Color(0xFFFFFFFF),
        Color(0xFFF6F5FE),
        Color(0xFFECE9FB)
    ),
    cardElevatedBg = Color(0xFFF0EEFB),
    cardBorder = Color(0xFFE3E0F7),
    cardBorderWidthDp = 1f,
    divider = Color(0xFFEEEEF7),
    trackBg = Color(0xFFE9E9F5),
    textPrimary = Color(0xFF1A1B36),
    textSecondary = Color(0xFF7B7F9E),
    textMuted = Color(0xFF9B9EB8),
    accentPrimary = Color(0xFF10B981),         // Свежий мятно-изумрудный (Income / Growth / Active)
    accentPrimarySurface = Color(0xFFE6F8F1),
    accentPrimaryBorder = Color(0xFFBBEAD8),
    accentSecondary = Color(0xFF4F46E5),       // Фирменный индиго-синий (Flowza Indigo)
    accentSecondarySurface = Color(0xFFEEEEFC),
    accentTertiary = Color(0xFFE15B64),        // Мягкий коралловый (Expenses)
    accentTertiarySurface = Color(0xFFFDECEF),
    iconBgPrimary = Color(0xFF059669),         // Насыщенный изумрудный фон для зеленых иконок
    iconTintPrimary = Color(0xFFE6F8F1),       // Светлая мятная иконка
    iconBgSecondary = Color(0xFF4F46E5),       // Насыщенный индиго-фон для иконок
    iconTintSecondary = Color(0xFFEEEEFC),     // Светлая лавандовая иконка
    iconBgTertiary = Color(0xFFD94A54),        // Насыщенный коралловый фон
    iconTintTertiary = Color(0xFFFDECEF),      // Светлая розовая иконка
    danger = Color(0xFFE15B64),
    dangerSurface = Color(0xFFFDECEF),
    dangerBorder = Color(0xFFF9CBD0),
    pressOverlay = Color(0xFFECEBFA),
    switchThumb = Color(0xFFFFFFFF),
    gradientStart = Color(0xFF3E36C9),
    gradientMiddle = Color(0xFF566DF5),
    gradientEnd = Color(0xFF2CC5A3),
    budgetAmountStart = Color(0xFF0E8F64),
    budgetAmountEnd = Color(0xFF10B981),
    buttonContent = Color(0xFFFFFFFF)
)

/**
 * Инвертированная высококонтрастная палитра для дальтоников (Okabe-Ito: синий + янтарный, без красно-зеленой путаницы).
 */
val InverseAppColors = AppColors(
    mode = AppThemeMode.INVERSE,
    isDark = false,
    screenBg = Color(0xFFFAF9F5),
    glowPrimary = Color(0xFF005FCC).copy(alpha = 0.08f),
    glowSecondary = Color(0xFFD95F02).copy(alpha = 0.08f),
    cardBg = Color(0xFFFFFFFF),
    cardGradientColors = listOf(Color(0xFFFFFFFF), Color(0xFFFAF9F5)),
    cardElevatedBg = Color(0xFFF1F5F9),
    cardBorder = Color(0xFF0F172A),
    cardBorderWidthDp = 1.5f,
    divider = Color(0xFFCBD5E1),
    trackBg = Color(0xFFE2E8F0),
    textPrimary = Color(0xFF000000),
    textSecondary = Color(0xFF334155),
    textMuted = Color(0xFF475569),
    accentPrimary = Color(0xFF005FCC),         // Кобальтовый синий (безопасен при всех формах дальтонизма)
    accentPrimarySurface = Color(0xFFE0EEFF),
    accentPrimaryBorder = Color(0xFF005FCC),
    accentSecondary = Color(0xFFD95F02),       // Янтарно-оранжевый (максимальный контраст с синим)
    accentSecondarySurface = Color(0xFFFFEDE0),
    accentTertiary = Color(0xFF7C3AED),
    accentTertiarySurface = Color(0xFFF3E8FF),
    iconBgPrimary = Color(0xFFE0EEFF),
    iconTintPrimary = Color(0xFF005FCC),
    iconBgSecondary = Color(0xFFFFEDE0),
    iconTintSecondary = Color(0xFFD95F02),
    iconBgTertiary = Color(0xFFF3E8FF),
    iconTintTertiary = Color(0xFF7C3AED),
    danger = Color(0xFFC2410C),
    dangerSurface = Color(0xFFFFEDD5),
    dangerBorder = Color(0xFFC2410C),
    pressOverlay = Color(0xFFE2E8F0),
    switchThumb = Color(0xFFFFFFFF),
    gradientStart = Color(0xFF004099),
    gradientMiddle = Color(0xFF005FCC),
    gradientEnd = Color(0xFFD95F02),
    budgetAmountStart = Color(0xFF003B88),
    budgetAmountEnd = Color(0xFF005FCC),
    buttonContent = Color(0xFFFFFFFF)
)

val LocalAppColors = staticCompositionLocalOf { DarkAppColors }
val LocalThemeMode = staticCompositionLocalOf { AppThemeMode.DARK }
val LocalOnThemeModeChange = staticCompositionLocalOf<(AppThemeMode) -> Unit> { {} }

object AppTheme {
    val colors: AppColors
        @Composable get() = LocalAppColors.current
}

fun AppColors.cardBrush(): Brush = Brush.linearGradient(colors = cardGradientColors)

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

@Composable
fun FinanticaAppTheme(
    themeMode: AppThemeMode = AppThemeMode.DARK,
    onThemeModeChange: (AppThemeMode) -> Unit = {},
    languageLocale: Locale = Locale.US,
    onLanguageChange: (Locale) -> Unit = {},
    currencyLocale: Locale = Locale.US,
    onCurrencyChange: (Locale) -> Unit = {},
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val appColors = when (themeMode) {
        AppThemeMode.DARK -> DarkAppColors
        AppThemeMode.LIGHT -> LightAppColors
        AppThemeMode.INVERSE -> InverseAppColors
    }
    val appStrings = stringsForLocale(languageLocale)
    val appCurrency = AppCurrency.fromLocale(currencyLocale)

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (appColors.isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        appColors.isDark -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(
        LocalAppColors provides appColors,
        LocalThemeMode provides themeMode,
        LocalOnThemeModeChange provides onThemeModeChange,
        LocalLanguageLocale provides languageLocale,
        LocalOnLanguageChange provides onLanguageChange,
        LocalCurrencyLocale provides currencyLocale,
        LocalOnCurrencyChange provides onCurrencyChange,
        LocalAppStrings provides appStrings,
        LocalAppCurrency provides appCurrency
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
