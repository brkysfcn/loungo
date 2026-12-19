package com.phantom.web

import org.junit.Assert.assertEquals
import org.junit.Test

class BackActionTest {

    @Test
    fun testPlayerPriority() {
        val action = backAction(
            playerOpen = true,
            fullscreen = true,
            popupVisible = true,
            popupCanBack = true,
            mainCanBack = true,
            fromRemote = true
        )
        assertEquals(BackAction.CLOSE_PLAYER, action)
    }

    @Test
    fun testFullscreenPriority() {
        val action = backAction(
            fullscreen = true,
            popupVisible = true,
            popupCanBack = true,
            mainCanBack = true,
            fromRemote = true
        )
        assertEquals(BackAction.CLOSE_FULLSCREEN, action)
    }

    @Test
    fun testPopupCanBackPriority() {
        val action = backAction(
            fullscreen = false,
            popupVisible = true,
            popupCanBack = true,
            mainCanBack = true,
            fromRemote = false
        )
        assertEquals(BackAction.POPUP_GO_BACK, action)
    }

    @Test
    fun testClosePopupPriority() {
        val action = backAction(
            fullscreen = false,
            popupVisible = true,
            popupCanBack = false,
            mainCanBack = true,
            fromRemote = false
        )
        assertEquals(BackAction.CLOSE_POPUP, action)
    }

    @Test
    fun testMainGoBack() {
        val action = backAction(
            fullscreen = false,
            popupVisible = false,
            popupCanBack = false,
            mainCanBack = true,
            fromRemote = false
        )
        assertEquals(BackAction.MAIN_GO_BACK, action)
    }

    @Test
    fun testKumandaNoHistoryMovesTaskToBack() {
        val action = backAction(
            fullscreen = false,
            popupVisible = false,
            popupCanBack = false,
            mainCanBack = false,
            fromRemote = true
        )
        assertEquals(BackAction.MOVE_TASK_TO_BACK, action)
    }

    @Test
    fun testPhoneNoHistoryDoesNothing() {
        val action = backAction(
            fullscreen = false,
            popupVisible = false,
            popupCanBack = false,
            mainCanBack = false,
            fromRemote = false
        )
        assertEquals(BackAction.NONE, action)
    }

    @Test fun backStepsSkipSameAddressEntries() {
        val urls = listOf("https://google.com/", "https://site.com/film", "https://ok.ru/v/1", "https://ok.ru/v/1", "https://ok.ru/v/1")
        assertEquals(3, backStepsToPreviousPage(urls, 4))
        assertEquals(1, backStepsToPreviousPage(urls, 1))
    }

    @Test fun backStepsZeroWithoutEarlierPage() {
        assertEquals(0, backStepsToPreviousPage(listOf("https://a.com/"), 0))
        assertEquals(0, backStepsToPreviousPage(listOf("https://a.com/", "https://a.com/"), 1))
        assertEquals(0, backStepsToPreviousPage(emptyList(), 0))
    }

    @Test fun backStepsKeepsFragmentChangesAsPages() {
        val urls = listOf("https://m.youtube.com/watch?v=1", "https://m.youtube.com/watch?v=1#bottom-sheet")
        assertEquals(1, backStepsToPreviousPage(urls, 1))
    }
}
