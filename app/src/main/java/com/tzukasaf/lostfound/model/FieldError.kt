package com.tzukasaf.lostfound.model

enum class FieldError { Empty, IdTaken }

fun textError(value: String): FieldError? = TODO()

fun idError(id: String, originalId: String?, items: List<Item>): FieldError? = TODO()
