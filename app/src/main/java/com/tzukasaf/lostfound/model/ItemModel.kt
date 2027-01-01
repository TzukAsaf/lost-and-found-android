package com.tzukasaf.lostfound.model

import androidx.compose.runtime.mutableStateListOf

/** The name of the Intent extra that carries an item's id from one screen to the next. */
const val EXTRA_ITEM_ID = "item_id"

/** The app's "database": a list in memory, gone when the app closes. Compose redraws when it changes. */
class ItemModel {
    private val _items = mutableStateListOf<Item>()
    val items: List<Item> get() = _items

    fun find(id: String): Item? = _items.find { it.id == id }

    fun add(item: Item) {
        require(find(item.id) == null) { "The id ${item.id} is taken" }
        _items.add(item)
    }

    /** Replaces the item that had [oldId]. The id inside [item] can be a new one. */
    fun update(oldId: String, item: Item) {
        val index = _items.indexOfFirst { it.id == oldId }
        if (index == -1) return
        require(item.id == oldId || find(item.id) == null) { "The id ${item.id} is taken" }
        _items[index] = item
    }

    fun toggleReturned(id: String) {
        val item = find(id) ?: return
        update(id, item.copy(returned = !item.returned))
    }

    fun delete(id: String) {
        _items.removeAll { it.id == id }
    }

    companion object {
        /** The one model that every Activity shares. */
        val shared = ItemModel()
    }
}
