package com.tzukasaf.lostfound.model

/** What can be wrong with a field of the form. */
enum class FieldError { Empty, IdTaken }

fun textError(value: String): FieldError? = if (value.isBlank()) FieldError.Empty else null

/** An id must be filled in and not belong to another item. An edited item can keep its own, [originalId]. */
fun idError(id: String, originalId: String?, items: List<Item>): FieldError? {
    val newId = id.trim()
    return when {
        newId.isEmpty() -> FieldError.Empty
        newId != originalId && items.any { it.id == newId } -> FieldError.IdTaken
        else -> null
    }
}
