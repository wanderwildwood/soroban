package com.wanderwildwood.soroban.ui

/**
 * The end of [s] that can be shown whole, with "…" before it when something was left off: at most
 * [most] characters, and fewer when [fits] says that many do not fit (a wide phone font). The end is
 * what is being typed, so it is never the part that goes.
 */
internal fun keptTail(s: String, most: Int, fits: (String) -> Boolean): String {
    fun tail(n: Int) = if (s.length <= n) s else "…" + s.takeLast(n - 1)
    val start = minOf(s.length, most)
    for (n in start downTo 2) if (fits(tail(n))) return tail(n)
    return tail(minOf(start, 2))
}
