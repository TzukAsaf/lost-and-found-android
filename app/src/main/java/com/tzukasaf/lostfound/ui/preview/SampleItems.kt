package com.tzukasaf.lostfound.ui.preview

import com.tzukasaf.lostfound.model.Item

/** Items for previews only. The app starts with an empty list. */
object SampleItems {
    val bottle = Item("A-12", "Blue water bottle", "050-1234567", "Library, 2nd floor")
    val longest = Item(
        "LAB-2027-0031",
        "Black Lenovo laptop charger with a frayed cable and a red sticker",
        "052-7654321",
        "Main lecture hall, third row from the back, next to the window",
        returned = true,
    )
    val all = listOf(bottle, longest, Item("7", "Keys", "054-1112223", "Gym lobby"))
}
