package com.example.zebracoffeeboss

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun AppTheme (
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalColors provides appColors,
        LocalType provides appType
    ) {
        content()
    }
}

data class TextColors(
    val transparent: Color,
    val background: Color,
    val selectedBackgroundColor: Color,
    val onBackground: Color,
    val main: Color,
    val icon: Color,
    val border: Color,
    val gray45: Color,
    val gray33: Color,
    val gray9A: Color,
    val black23: Color,
    val gray2F: Color,
    val gray8D: Color,
    val whiteE6: Color,
    val gray72: Color,
)

val appColors = TextColors(
    transparent = Color.Transparent,
    background = Color(0xFFFFFFFF),
    selectedBackgroundColor = Color(0xFFBE9B5F),
    onBackground = Color(0xFF1E1E1E),
    main = Color(0xFF4EB9C9),
    icon = Color(0xFF9AA4A5),
    border = Color(0xFF838383),
    gray45 = Color(0xFF454545),
    gray33 = Color(0xFF333333),
    gray9A = Color(0xFF9AA4A5),
    black23 = Color(0xFF232323),
    gray2F = Color(0xFFF2F2F2),
    gray8D = Color(0xFF8D9096),
    whiteE6 = Color(0xFFE6EFF5),
    gray72 = Color(0xFF727272),
)

val interFontFamily = FontFamily(
    Font(R.font.inter_light, FontWeight.Light),
    Font(R.font.inter, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_bold, FontWeight.Bold),
)

val appType = TextType(
    labelLarge = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 32.sp,
        lineHeight = 38.sp,
        fontWeight = FontWeight.SemiBold
    ),
    labelMedium = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 24.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Bold
    ),
    standard = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 12.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Light
    ),
    standardBold = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 12.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Bold
    ),
    standardSM = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 14.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.Normal
    ),
    standardMedium = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 16.sp,
        lineHeight = 19.sp,
        fontWeight = FontWeight.Normal
    ),
    standardMediumBold = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 16.sp,
        lineHeight = 19.sp,
        fontWeight = FontWeight.Bold
    ),
    standardLarge = TextStyle(
        fontFamily = interFontFamily,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Bold
    )
)

internal val LocalColors = staticCompositionLocalOf { appColors }
internal val LocalType = staticCompositionLocalOf { appType }



data class TextType(
    val labelLarge: TextStyle,
    val labelMedium: TextStyle,
    val standard: TextStyle,
    val standardBold: TextStyle,
    val standardSM: TextStyle,
    val standardMedium: TextStyle,
    val standardMediumBold: TextStyle,
    val standardLarge: TextStyle,
)

