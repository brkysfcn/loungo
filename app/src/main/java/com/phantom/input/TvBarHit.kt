package com.phantom.input

/** Pure hit-testing for the permanent TV control bar (no Android types, see TvBarHitTest). */
object TvBarHit {
    /** True when the cursor row [y] is inside a bar of height [barHeight] that is shown. */
    fun inBar(y: Int, barHeight: Int, visible: Boolean): Boolean =
        visible && barHeight > 0 && y >= 0 && y < barHeight

    /** Index of the item whose [left, right) range holds [x], or -1. */
    fun itemAt(x: Int, lefts: IntArray, rights: IntArray): Int {
        val n = minOf(lefts.size, rights.size)
        for (i in 0 until n) {
            if (x >= lefts[i] && x < rights[i]) return i
        }
        return -1
    }

    /** Cursor position in the target view's own coordinates (origin of the view at [originX], [originY]). */
    fun toLocal(v: Int, origin: Int): Float = (v - origin).toFloat()
}
