package com.phantom.web

/**
 * Drops page_media reports that come from the old document while a new main-frame navigation
 * is loading. Open from the start; closed by [navigationStarted]; reopened by [committed].
 */
class PageMediaGate {
    @Volatile private var closed = false
    @Volatile private var droppedLogged = false

    fun navigationStarted() {
        closed = true
        droppedLogged = false
    }

    fun committed() {
        closed = false
    }

    /** True if the report may be forwarded. */
    fun accept(): Boolean = !closed

    /** True only for the first dropped report of a navigation (for logging once). */
    fun shouldLogDrop(): Boolean {
        if (droppedLogged) return false
        droppedLogged = true
        return true
    }
}
