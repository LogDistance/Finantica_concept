package com.example.finanticaapp.components

import org.junit.Assert.assertEquals
import org.junit.Test

class CardStackLogicTest {

    @Test
    fun normalizeCardIndex_handlesPositiveNegativeAndOverflow() {
        assertEquals(0, normalizeCardIndex(0, totalCards = 3))
        assertEquals(2, normalizeCardIndex(2, totalCards = 3))
        assertEquals(0, normalizeCardIndex(3, totalCards = 3))
        assertEquals(2, normalizeCardIndex(-1, totalCards = 3))
        assertEquals(1, normalizeCardIndex(-5, totalCards = 3))
    }

    @Test
    fun normalizeCardIndex_returnsZeroWhenNoCards() {
        assertEquals(0, normalizeCardIndex(index = 2, totalCards = 0))
        assertEquals(0, normalizeCardIndex(index = -1, totalCards = 0))
    }

    @Test
    fun cardStackPosition_ordersCardsCircularlyFromSelected() {
        // Когда выбрана карта 1, она должна быть первой (0), карта 2 — средней (1), карта 0 — последней (2)
        assertEquals(2, cardStackPosition(index = 0, selectedIndex = 1, totalCards = 3))
        assertEquals(0, cardStackPosition(index = 1, selectedIndex = 1, totalCards = 3))
        assertEquals(1, cardStackPosition(index = 2, selectedIndex = 1, totalCards = 3))
    }

    @Test
    fun nextCardIndexAfterSwipe_advancesForwardOnLeftSwipe() {
        val threshold = 100f

        assertEquals(1, nextCardIndexAfterSwipe(currentIndex = 0, dragOffset = -150f, threshold = threshold, totalCards = 3))
        assertEquals(2, nextCardIndexAfterSwipe(currentIndex = 1, dragOffset = -150f, threshold = threshold, totalCards = 3))
        assertEquals(0, nextCardIndexAfterSwipe(currentIndex = 2, dragOffset = -150f, threshold = threshold, totalCards = 3))
    }

    @Test
    fun nextCardIndexAfterSwipe_movesBackwardOnRightSwipe() {
        val threshold = 100f

        assertEquals(2, nextCardIndexAfterSwipe(currentIndex = 0, dragOffset = 150f, threshold = threshold, totalCards = 3))
        assertEquals(1, nextCardIndexAfterSwipe(currentIndex = 2, dragOffset = 150f, threshold = threshold, totalCards = 3))
        assertEquals(0, nextCardIndexAfterSwipe(currentIndex = 1, dragOffset = 150f, threshold = threshold, totalCards = 3))
    }

    @Test
    fun nextCardIndexAfterSwipe_staysOnSameCardWhenBelowThreshold() {
        val threshold = 100f

        assertEquals(1, nextCardIndexAfterSwipe(currentIndex = 1, dragOffset = -90f, threshold = threshold, totalCards = 3))
        assertEquals(1, nextCardIndexAfterSwipe(currentIndex = 1, dragOffset = 100f, threshold = threshold, totalCards = 3))
    }

    @Test
    fun nextCardIndexAfterSwipe_staysZeroWithSingleCard() {
        assertEquals(0, nextCardIndexAfterSwipe(currentIndex = 0, dragOffset = -300f, threshold = 100f, totalCards = 1))
    }
}
