package com.tzukasaf.lostfound.model

const val EXTRA_ITEM_ID = "item_id"

class ItemModel {
    val items: List<Item> get() = TODO()
    fun find(id: String): Item? = TODO()
    fun add(item: Item): Unit = TODO()
    fun update(oldId: String, item: Item): Unit = TODO()
    fun toggleReturned(id: String): Unit = TODO()
    fun delete(id: String): Unit = TODO()

    companion object {
        val shared = ItemModel()
    }
}
