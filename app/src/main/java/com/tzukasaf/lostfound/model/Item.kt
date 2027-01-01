package com.tzukasaf.lostfound.model

/** One item on the board. Every field is what the person typed, except [returned]. */
data class Item(
    val id: String,
    val title: String,
    val phone: String,
    val location: String,
    val returned: Boolean = false,
)
