# SPEC: Lost & Found App, list (Assignment 2)

A simple board of lost and found items. Anyone with the phone can report an item, see its details, change it,
delete it, and mark it as returned. Built with Jetpack Compose and Material 3.

An item has a title, an id, a contact phone, a location (where it was lost or found) and a returned status.

## Requirements

**Items list**
1. The app shall show every reported item in a scrolling list. Each row has the picture, title, id and a returned checkbox.
2. When the user taps a checkbox, the item's returned status shall change, and nothing else shall open.
3. When the user taps a row, the app shall open that item's details.
4. While there are no items, the list shall explain how to report one.

**New item**
5. When the user taps the add button, the app shall open an empty form.
6. When the user saves a valid form, the item shall appear in the list.

**Item details**
7. The details screen shall show the picture and every field of the selected item, and an Edit button.

**Edit item**
8. The edit form shall start with the item's current values. Every field can change, including the id.
9. When the user saves, the same item shall be updated in its place, also when its id changed.
10. When the user deletes an item and confirms, it shall be removed and the list shall be shown.

**Both forms**
11. If a field is empty, or the id belongs to another item, then the form shall say so and save nothing.
12. When the phone rotates, the text typed in a form shall stay.

## Clarifications from the brief

- The data is a model in memory. It is gone when the app closes.
- Each screen is a separate Activity, opened with an `Intent`. The list is a `LazyColumn`.
- One static picture in the project is used for every item.

## Out of scope

Camera and gallery, a database, network, login, search, dates, one Activity with navigation.

## Acceptance checks

1. Report an item: it is in the list. Close the app fully and open it again: it is gone.
2. Tick a checkbox in the list: the details screen shows Returned. Scroll away and back: it is still ticked.
3. Change an item's id and save: details and list show the new id, and there is still one item.
4. Change an id to one that is taken: an error, and nothing changes.
5. Delete an item: the list opens without it, and Back does not return to it.
6. Rotate in the middle of typing: the text stays.
7. Every screen is readable in dark mode, in Hebrew and at 200% font size.
