package com.wanderwildwood.soroban.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class KeptTailTest {
    @Test fun `a sum that fits is shown whole`() = assertEquals("12+34", keptTail("12+34", 40) { true })

    @Test fun `a long sum keeps its end`() = assertEquals("…6789", keptTail("123456789", 5) { true })

    @Test fun `a wide font keeps fewer, still the end`() =
        assertEquals("…89", keptTail("123456789", 8) { it.length <= 3 })

    @Test fun `a short sum too wide for the line loses its start too`() =
        assertEquals("…45", keptTail("12345", 40) { it.length <= 3 })

    @Test fun `nothing typed stays nothing`() = assertEquals("", keptTail("", 40) { false })
}
