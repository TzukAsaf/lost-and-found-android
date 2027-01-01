package com.tzukasaf.lostfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FieldErrorTest {
    private val items = listOf(Item("A-1", "Bottle", "050", "Library"), Item("A-2", "Keys", "051", "Gym"))

    @Test
    fun `text with only spaces is empty`() {
        assertEquals(FieldError.Empty, textError(""))
        assertEquals(FieldError.Empty, textError("   "))
        assertNull(textError("Gym"))
    }

    @Test
    fun `a new item cannot use an id that is taken, also with spaces around it`() {
        assertEquals(FieldError.Empty, idError(" ", originalId = null, items))
        assertEquals(FieldError.IdTaken, idError("A-1", originalId = null, items))
        assertEquals(FieldError.IdTaken, idError(" A-1 ", originalId = null, items))
        assertNull(idError("B-1", originalId = null, items))
    }

    @Test
    fun `an edited item can keep its own id but not take another`() {
        assertNull(idError("A-1", originalId = "A-1", items))
        assertNull(idError(" A-1 ", originalId = "A-1", items))
        assertEquals(FieldError.IdTaken, idError("A-2", originalId = "A-1", items))
    }
}
