package com.phantom.web

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PageMediaGateTest {
    @Test fun openByDefault() = assertTrue(PageMediaGate().accept())

    @Test fun navigationClosesUntilCommit() {
        val g = PageMediaGate()
        g.navigationStarted()
        assertFalse(g.accept())
        g.committed()
        assertTrue(g.accept())
    }

    @Test fun dropLoggedOncePerNavigation() {
        val g = PageMediaGate()
        g.navigationStarted()
        assertTrue(g.shouldLogDrop())
        assertFalse(g.shouldLogDrop())
        g.navigationStarted()
        assertTrue(g.shouldLogDrop())
    }
}
