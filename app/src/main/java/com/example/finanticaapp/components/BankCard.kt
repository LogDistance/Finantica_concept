package com.example.finanticaapp.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.finanticaapp.ui.theme.AppTheme
import com.example.finanticaapp.ui.theme.AppThemeMode
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.launch
import kotlin.math.abs

///// Main Card Colors
val MainMintStart = Color(0xFFB2F0D9)
val MainMiddleEnd = Color(0xFF95D7D3)
val VioletEndMain = Color(0xFF9570FC)

///// Text & Icons
val TextPrimary = Color(0xFF12202B)
val VisaColor = Color(0xFF303359)

////// Chip
val ChipBackground = Color(0xFFCBEBD2)
val ChipBorder = Color(0xFFADCFB9)

///// BackCards Color
val BackCard1 = Color(0xFF3B3F52)
val BackCard2 = Color(0xFF302E41)

data class CardCredentials(
    val cardHolderName: String,
    val cardNumber: String,
    val debitOrCredit: String,
    val bankingName: String,
    val gradientColors: List<Color>? = null,
    val textColor: Color? = null,
    val networkColor: Color? = null
)

internal fun normalizeCardIndex(index: Int, totalCards: Int): Int {
    if (totalCards <= 0) return 0
    return ((index % totalCards) + totalCards) % totalCards
}

internal fun cardStackPosition(index: Int, selectedIndex: Int, totalCards: Int): Int {
    if (totalCards <= 0) return 0
    val safeSelected = normalizeCardIndex(selectedIndex, totalCards)
    return (index - safeSelected + totalCards) % totalCards
}

internal fun nextCardIndexAfterSwipe(
    currentIndex: Int,
    dragOffset: Float,
    threshold: Float,
    totalCards: Int
): Int {
    if (totalCards <= 1) return normalizeCardIndex(currentIndex, totalCards)
    val safeCurrent = normalizeCardIndex(currentIndex, totalCards)
    if (abs(dragOffset) <= threshold) return safeCurrent

    return if (dragOffset < 0f) {
        (safeCurrent + 1) % totalCards
    } else {
        (safeCurrent - 1 + totalCards) % totalCards
    }
}

@Composable
fun SwipeableBankCards(
    cards: List<CardCredentials>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (cards.isEmpty()) return

    val cardShape = RoundedCornerShape(24.dp)
    val cardWidth = 310.dp
    val cardHeight = 180.dp

    // Animatable управляет сдвигом передней карты: умеет и следовать за пальцем (snapTo), и долетать (animateTo)
    val dragOffsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val swipeThresholdPx = with(density) { 90.dp.toPx() }
    val exitOffsetPx = with(density) { 360.dp.toPx() }

    val safeSelectedIndex = normalizeCardIndex(selectedIndex, cards.size)
    // Индекс карты, которая сейчас участвует в жесте свайпа
    var activeDragCardIndex by remember { mutableIntStateOf(safeSelectedIndex) }
    var isSwitching by remember { mutableStateOf(false) }

    val currentSelectedIndex by rememberUpdatedState(safeSelectedIndex)
    val currentOnSelectedIndexChange by rememberUpdatedState(onSelectedIndexChange)

    LaunchedEffect(safeSelectedIndex) {
        dragOffsetX.snapTo(0f)
        activeDragCardIndex = safeSelectedIndex
        isSwitching = false
    }

    // Если родитель уже переключил selectedIndex, сразу обнуляем визуальный сдвиг без ожидания LaunchedEffect
    val effectiveDragOffsetX = if (safeSelectedIndex == activeDragCardIndex) dragOffsetX.value else 0f
    val dragProgress = (abs(effectiveDragOffsetX) / exitOffsetPx).coerceIn(0f, 1f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(cardWidth + 24.dp)
                .height(cardHeight)
                .testTag("swipeable_card_stack")
                .pointerInput(cards.size) {
                    detectHorizontalDragGestures(
                        onDragStart = {
                            if (!isSwitching) {
                                activeDragCardIndex = currentSelectedIndex
                            }
                        },
                        onHorizontalDrag = { change, dragAmount ->
                            if (isSwitching) return@detectHorizontalDragGestures
                            change.consume()
                            scope.launch(start = CoroutineStart.UNDISPATCHED) {
                                dragOffsetX.snapTo(dragOffsetX.value + dragAmount)
                            }
                        },
                        onDragCancel = {
                            if (isSwitching) return@detectHorizontalDragGestures
                            scope.launch {
                                dragOffsetX.animateTo(
                                    targetValue = 0f,
                                    animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                                )
                            }
                        },
                        onDragEnd = {
                            if (isSwitching) return@detectHorizontalDragGestures
                            scope.launch {
                                val currentDrag = dragOffsetX.value
                                if (abs(currentDrag) > swipeThresholdPx && cards.size > 1) {
                                    isSwitching = true
                                    val targetOut = if (currentDrag > 0f) exitOffsetPx else -exitOffsetPx
                                    dragOffsetX.animateTo(targetOut, tween(durationMillis = 180))

                                    val nextIndex = nextCardIndexAfterSwipe(
                                        currentIndex = currentSelectedIndex,
                                        dragOffset = currentDrag,
                                        threshold = swipeThresholdPx,
                                        totalCards = cards.size
                                    )
                                    currentOnSelectedIndexChange(nextIndex)
                                } else {
                                    // Недотянули — возвращаем пружиной обратно
                                    dragOffsetX.animateTo(
                                        targetValue = 0f,
                                        animationSpec = spring(
                                            dampingRatio = Spring.DampingRatioMediumBouncy,
                                            stiffness = Spring.StiffnessMedium
                                        )
                                    )
                                }
                            }
                        }
                    )
                },
            contentAlignment = Alignment.CenterStart
        ) {
            cards.forEachIndexed { index, credentials ->
                // Позиция карты в стопке по кругу: 0 — передняя, 1 — средняя, 2 — дальняя
                val relativeIndex = cardStackPosition(
                    index = index,
                    selectedIndex = safeSelectedIndex,
                    totalCards = cards.size
                )
                val isFront = relativeIndex == 0
                val isDraggedCard = isFront && index == activeDragCardIndex

                // Непрерывная линейная интерполяция от dragProgress без перезапуска spring на каждом кадре
                val offsetX = when (relativeIndex) {
                    0 -> 0.dp
                    1 -> 11.dp * (1f - dragProgress)
                    else -> 22.dp - 11.dp * dragProgress
                }
                val scaleYValue = when (relativeIndex) {
                    0 -> 1f
                    1 -> 0.92f + 0.08f * dragProgress
                    else -> 0.84f + 0.08f * dragProgress
                }
                val dimOverlayAlpha = when (relativeIndex) {
                    0 -> 0f
                    1 -> 0.35f * (1f - dragProgress)
                    else -> 0.55f - 0.20f * dragProgress
                }

                // Когда улетевшая карта появляется в хвосте стопки, она мягко проявляется без рывка
                val backCardFadeIn = remember(index) { Animatable(1f) }
                LaunchedEffect(relativeIndex) {
                    if (relativeIndex == cards.size - 1 && cards.size > 1) {
                        backCardFadeIn.snapTo(0.25f)
                        backCardFadeIn.animateTo(1f, tween(durationMillis = 180))
                    } else {
                        backCardFadeIn.snapTo(1f)
                    }
                }

                val zOrder = (cards.size - relativeIndex).toFloat()

                Box(
                    modifier = Modifier
                        .zIndex(zOrder)
                        .size(cardWidth, cardHeight)
                        .graphicsLayer {
                            val swipeShift = if (isDraggedCard) effectiveDragOffsetX else 0f
                            translationX = offsetX.toPx() + swipeShift
                            scaleY = scaleYValue
                            rotationZ = if (isDraggedCard) (swipeShift / exitOffsetPx) * 10f else 0f
                            alpha = if (isDraggedCard) {
                                (1f - abs(swipeShift) / exitOffsetPx).coerceIn(0f, 1f)
                            } else {
                                backCardFadeIn.value
                            }
                        }
                        .clip(cardShape)
                ) {
                    BankCardFace(credentials = credentials, cardShape = cardShape)

                    // Легкое приглушение задних карт в тон фона темы, чтобы передняя читалась естественно
                    if (dimOverlayAlpha > 0f) {
                        val overlayBase = AppTheme.colors.screenBg
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(overlayBase.copy(alpha = dimOverlayAlpha))
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BankCard(
    credentials: CardCredentials,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(24.dp)
    val cardWidth = 310.dp
    val cardHeight = 180.dp

    val colors = AppTheme.colors
    val backColor1 = if (colors.mode == AppThemeMode.LIGHT) Color(0xFFDCD9FA) else BackCard1
    val backColor2 = if (colors.mode == AppThemeMode.LIGHT) Color(0xFFC9C5F4) else BackCard2
    val backBorder = if (colors.mode == AppThemeMode.LIGHT) colors.cardBorder else Color.White.copy(alpha = 0.10f)

    // Статичная 3D-стопка для экранов без свайпа (например, CardsScreen)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(cardWidth + 24.dp)
                .height(cardHeight),
            contentAlignment = Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .width(cardWidth)
                    .height(cardHeight - 28.dp)
                    .offset(x = 22.dp)
                    .clip(cardShape)
                    .background(backColor2)
                    .border(1.dp, backBorder, cardShape)
            )

            Box(
                modifier = Modifier
                    .width(cardWidth)
                    .height(cardHeight - 14.dp)
                    .offset(x = 11.dp)
                    .clip(cardShape)
                    .background(backColor1)
                    .border(1.dp, backBorder, cardShape)
            )

            Box(modifier = Modifier.size(cardWidth, cardHeight)) {
                BankCardFace(credentials = credentials, cardShape = cardShape)
            }
        }
    }
}

@Composable
private fun BankCardFace(
    credentials: CardCredentials,
    cardShape: RoundedCornerShape
) {
    val isLight = AppTheme.colors.mode == AppThemeMode.LIGHT
    val resolvedGradient = credentials.gradientColors ?: if (isLight) {
        listOf(Color(0xFF4845E4), Color(0xFF6B6FF5), Color(0xFF949EFA))
    } else {
        listOf(MainMintStart, MainMiddleEnd, VioletEndMain)
    }
    val resolvedTextColor = credentials.textColor ?: if (isLight) Color.White else TextPrimary
    val resolvedNetworkColor = credentials.networkColor ?: if (isLight) Color.White.copy(alpha = 0.92f) else VisaColor
    val resolvedChipBg = if (isLight) Color(0xFFE0E7FF) else ChipBackground
    val resolvedChipBorder = if (isLight) Color(0xFFC7D2FE) else ChipBorder

    val cardBrush = Brush.linearGradient(
        colors = resolvedGradient,
        start = Offset(0f, 350f),
        end = Offset(850f, 0f)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(cardShape)
            .background(cardBrush)
            .border(width = 1.dp, color = Color.White.copy(alpha = 0.25f), shape = cardShape)
    ) {
        CardWavePattern()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // 1. Верхний ряд: Название банка + иконка бесконтактной оплаты
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = credentials.bankingName,
                    color = resolvedTextColor,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium
                )

                ContactlessIcon(
                    color = resolvedTextColor.copy(alpha = 0.75f),
                    modifier = Modifier.size(22.dp)
                )
            }

            // 2. Средний ряд: Чип + номер карты
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(34.dp)
                        .height(24.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(resolvedChipBg)
                        .border(1.dp, resolvedChipBorder, RoundedCornerShape(6.dp))
                )

                Spacer(modifier = Modifier.width(14.dp))

                Text(
                    text = credentials.cardNumber,
                    color = resolvedTextColor,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.sp
                )
            }

            // 3. Нижний ряд: Владелец + тип карты и логотип VISA
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = credentials.cardHolderName.uppercase(),
                        color = resolvedTextColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = credentials.debitOrCredit,
                        color = resolvedTextColor.copy(alpha = 0.7f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Normal
                    )
                }

                Text(
                    text = "VISA",
                    color = resolvedNetworkColor,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    fontStyle = FontStyle.Italic,
                    letterSpacing = (-1).sp
                )
            }
        }
    }
}

@Composable
private fun ContactlessIcon(
    color: Color = TextPrimary.copy(alpha = 0.75f),
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val stroke = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
        val originX = size.width * 0.12f
        val originY = size.height * 0.5f
        val baseSize = size.minDimension

        listOf(0.20f, 0.38f, 0.56f, 0.74f).forEach { factor ->
            val radius = baseSize * factor
            drawArc(
                color = color,
                startAngle = -38f,
                sweepAngle = 76f,
                useCenter = false,
                style = stroke,
                topLeft = Offset(originX - radius, originY - radius),
                size = Size(radius * 2f, radius * 2f)
            )
        }
    }
}

@Composable
private fun CardWavePattern() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val lineColor = Color.White.copy(alpha = 0.14f)
        val stroke = Stroke(width = 1.dp.toPx())
        val center = Offset(size.width * 0.95f, -size.height * 0.35f)

        for (i in 1..6) {
            drawCircle(
                color = lineColor,
                radius = size.width * (0.28f + i * 0.08f),
                center = center,
                style = stroke
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F131D)
@Composable
fun BankCardPreview() {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val cards = listOf(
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

    SwipeableBankCards(
        cards = cards,
        selectedIndex = selectedIndex,
        onSelectedIndexChange = { selectedIndex = it }
    )
}
