package com.phantom.input

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvBarHitTest {
    @Test fun yInsideBar() {
        assertTrue(TvBarHit.inBar(0, 60, true))
        assertTrue(TvBarHit.inBar(59, 60, true))
    }

    @Test fun yOutsideBar() {
        assertFalse(TvBarHit.inBar(60, 60, true))
        assertFalse(TvBarHit.inBar(-1, 60, true))
        assertFalse(TvBarHit.inBar(500, 60, true))
    }

    @Test fun hiddenOrEmptyBarNeverHits() {
        assertFalse(TvBarHit.inBar(10, 60, false))
        assertFalse(TvBarHit.inBar(10, 0, true))
    }

    @Test fun itemAtFindsItem() {
        val l = intArrayOf(0, 100, 200, 300, 400)
        val r = intArrayOf(100, 200, 300, 400, 1000)
        assertEquals(0, TvBarHit.itemAt(0, l, r))
        assertEquals(1, TvBarHit.itemAt(100, l, r))
        assertEquals(1, TvBarHit.itemAt(199, l, r))
        assertEquals(4, TvBarHit.itemAt(999, l, r))
    }

    @Test fun itemAtOutsideIsMinusOne() {
        val l = intArrayOf(10, 100)
        val r = intArrayOf(50, 150)
        assertEquals(-1, TvBarHit.itemAt(5, l, r))
        assertEquals(-1, TvBarHit.itemAt(75, l, r))
        assertEquals(-1, TvBarHit.itemAt(150, l, r))
        assertEquals(-1, TvBarHit.itemAt(10, IntArray(0), IntArray(0)))
    }

    @Test fun toLocalSubtractsOrigin() {
        assertEquals(40f, TvBarHit.toLocal(100, 60), 0f)
        assertEquals(100f, TvBarHit.toLocal(100, 0), 0f)
    }
}
