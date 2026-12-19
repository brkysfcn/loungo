package com.phantom.web

enum class BackAction {
    CLOSE_PLAYER,
    CLOSE_FULLSCREEN,
    POPUP_GO_BACK,
    CLOSE_POPUP,
    MAIN_GO_BACK,
    MOVE_TASK_TO_BACK,
    NONE
}

fun backAction(
    playerOpen: Boolean = false,
    fullscreen: Boolean,
    popupVisible: Boolean,
    popupCanBack: Boolean,
    mainCanBack: Boolean,
    fromRemote: Boolean
): BackAction {
    // 0. Oynatıcı açıksa kapat
    if (playerOpen) {
        return BackAction.CLOSE_PLAYER
    }
    // 1. Tam ekran açıksa kapat
    if (fullscreen) {
        return BackAction.CLOSE_FULLSCREEN
    }
    // 2. Görünür pop-up varsa: geçmişi varsa onda goBack, yoksa pop-up'ı kapat
    if (popupVisible) {
        return if (popupCanBack) BackAction.POPUP_GO_BACK else BackAction.CLOSE_POPUP
    }
    // 3. Ana sayfada goBack
    if (mainCanBack) {
        return BackAction.MAIN_GO_BACK
    }
    // 4. Yalnızca kumandada ve geçmiş yoksa moveTaskToBack(true)
    if (fromRemote) {
        return BackAction.MOVE_TASK_TO_BACK
    }
    return BackAction.NONE
}

/**
 * How many history steps back the previous *page* is. Players, ads and iframes add history
 * entries that keep the same top-level address, so a plain goBack() seems to do nothing.
 * Skips entries whose URL equals the current one and returns the steps to the first earlier
 * entry with a different URL, or 0 when there is none.
 */
fun backStepsToPreviousPage(urls: List<String?>, currentIndex: Int): Int {
    if (currentIndex <= 0 || currentIndex >= urls.size) return 0
    val current = urls[currentIndex]
    for (i in currentIndex - 1 downTo 0) {
        if (urls[i] != current) return currentIndex - i
    }
    return 0
}
