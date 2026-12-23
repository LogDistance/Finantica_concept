package com.example.finanticaapp.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import androidx.compose.ui.test.swipeRight
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SwipeableBankCardsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testCards = listOf(
        CardCredentials("Max K.", "* 8842", "Platinum debit", "aura"),
        CardCredentials("Max K.", "* 4419", "Black credit", "aura"),
        CardCredentials("Max K.", "* 1094", "Virtual savings", "aura")
    )

    @Test
    fun swipeLeftAndRight_switchesSelectedCardCircularly() {
        var latestIndex = 0

        composeTestRule.setContent {
            var selectedIndex by remember { mutableIntStateOf(0) }
            SwipeableBankCards(
                cards = testCards,
                selectedIndex = selectedIndex,
                onSelectedIndexChange = {
                    selectedIndex = it
                    latestIndex = it
                }
            )
        }

        // Свайп влево: 0 -> 1 -> 2 -> 0
        composeTestRule.onNodeWithTag("swipeable_card_stack").performTouchInput { swipeLeft() }
        composeTestRule.waitForIdle()
        assertEquals(1, latestIndex)

        composeTestRule.onNodeWithTag("swipeable_card_stack").performTouchInput { swipeLeft() }
        composeTestRule.waitForIdle()
        assertEquals(2, latestIndex)

        composeTestRule.onNodeWithTag("swipeable_card_stack").performTouchInput { swipeLeft() }
        composeTestRule.waitForIdle()
        assertEquals(0, latestIndex)

        // Свайп вправо: 0 -> 2
        composeTestRule.onNodeWithTag("swipeable_card_stack").performTouchInput { swipeRight() }
        composeTestRule.waitForIdle()
        assertEquals(2, latestIndex)
    }

    @Test
    fun shortSwipe_keepsCurrentCardSelected() {
        var latestIndex = 0

        composeTestRule.setContent {
            var selectedIndex by remember { mutableIntStateOf(0) }
            SwipeableBankCards(
                cards = testCards,
                selectedIndex = selectedIndex,
                onSelectedIndexChange = {
                    selectedIndex = it
                    latestIndex = it
                }
            )
        }

        // Короткий сдвиг (меньше порога 90.dp) не должен переключать карту
        composeTestRule.onNodeWithTag("swipeable_card_stack").performTouchInput {
            swipeLeft(startX = centerX, endX = centerX - 20f)
        }
        composeTestRule.waitForIdle()
        assertEquals(0, latestIndex)
    }
}
