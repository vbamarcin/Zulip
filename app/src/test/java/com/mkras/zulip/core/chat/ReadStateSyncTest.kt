package com.mkras.zulip.core.chat

import org.junit.Assert.assertEquals
import org.junit.Test

class ReadStateSyncTest {
    @Test
    fun `complete server list clears every other local unread`() {
        assertEquals(listOf(1L, 3L), staleUnreadIds(listOf(1, 2, 3), listOf(2), true))
        assertEquals(listOf(1L, 2L), staleUnreadIds(listOf(1, 2), emptyList(), true))
    }

    @Test
    fun `truncated server list keeps ids older than its range`() {
        assertEquals(listOf(11L), staleUnreadIds(listOf(5, 10, 11), listOf(10, 12), false))
        assertEquals(emptyList<Long>(), staleUnreadIds(listOf(5), emptyList(), false))
    }
}
