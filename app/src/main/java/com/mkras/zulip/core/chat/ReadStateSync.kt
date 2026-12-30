package com.mkras.zulip.core.chat

/**
 * Które lokalne "nieprzeczytane" są już przeczytane na serwerze.
 * Przy niepełnej liście z serwera rusza tylko id z zakresu, który lista obejmuje.
 */
fun staleUnreadIds(
    localUnread: List<Long>,
    serverUnread: List<Long>,
    serverListComplete: Boolean
): List<Long> {
    val server = serverUnread.toHashSet()
    val oldestCovered = if (serverListComplete) Long.MIN_VALUE else serverUnread.minOrNull() ?: return emptyList()
    return localUnread.filter { it >= oldestCovered && it !in server }
}
