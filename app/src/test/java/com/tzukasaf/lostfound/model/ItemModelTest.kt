package com.tzukasaf.lostfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test

class ItemModelTest {
    private val bottle = Item("A-1", "Blue bottle", "050-1111111", "Library")
    private val keys = Item("A-2", "Keys", "050-2222222", "Gym")
    private val hat = Item("A-3", "Hat", "050-3333333", "Cafeteria")
    private val model = ItemModel().apply {
        add(bottle)
        add(keys)
        add(hat)
    }

    @Test
    fun `a new model is empty`() = assertEquals(emptyList<Item>(), ItemModel().items)

    @Test
    fun `added items are listed in order and found by id`() {
        assertEquals(listOf(bottle, keys, hat), model.items)
        assertEquals(keys, model.find("A-2"))
        assertNull(model.find("B-9"))
    }

    @Test
    fun `toggle changes only that item, and toggling again changes it back`() {
        model.toggleReturned("A-2")
        assertEquals(listOf(bottle, keys.copy(returned = true), hat), model.items)
        model.toggleReturned("A-2")
        assertEquals(listOf(bottle, keys, hat), model.items)
    }

    @Test
    fun `update changes every field and keeps the place in the list`() {
        val changed = Item("A-2", "Car keys", "052-0000000", "Parking", returned = true)
        model.update("A-2", changed)
        assertEquals(listOf(bottle, changed, hat), model.items)
    }

    @Test
    fun `update with a new id leaves one item, under the new id`() {
        model.update("A-2", keys.copy(id = "B-7"))
        assertNull(model.find("A-2"))
        assertEquals(keys.copy(id = "B-7"), model.find("B-7"))
        assertEquals(3, model.items.size)
    }

    @Test
    fun `an id that is taken is refused`() {
        assertThrows(IllegalArgumentException::class.java) { model.add(hat.copy(id = "A-1")) }
        assertThrows(IllegalArgumentException::class.java) { model.update("A-2", keys.copy(id = "A-1")) }
        assertEquals(listOf(bottle, keys, hat), model.items)
    }

    @Test
    fun `delete removes only that item`() {
        model.delete("A-2")
        assertEquals(listOf(bottle, hat), model.items)
    }

    @Test
    fun `changes to an id that is gone do nothing`() {
        model.toggleReturned("gone")
        model.update("gone", keys.copy(id = "B-7"))
        model.update("gone", keys.copy(id = "A-1"))
        model.delete("gone")
        assertEquals(listOf(bottle, keys, hat), model.items)
    }
}
