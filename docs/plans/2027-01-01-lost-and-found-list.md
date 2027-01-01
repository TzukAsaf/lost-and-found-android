# Lost & Found list: implementation plan

**Goal:** the app in [SPEC.md](../../SPEC.md), written the way it was taught in lectures 1-5.

**Architecture:** four Activities, one per screen. They share one in-memory model, the `object` `ItemModel`.
An Activity passes the item's id in the `Intent`, never the item. Screens are stateless composables.

**Stack:** Kotlin, Jetpack Compose, Material 3, JUnit. minSdk 33, as in the course project.

## Decisions

| Question | Decision | Why |
|---|---|---|
| Where the data lives | A `mutableStateListOf<Item>` inside `ItemModel`, exposed as a read-only `List` | Compose sees every change, so no screen has to reload |
| Changing an id | `update(oldId, newItem)` finds the item by its old id | After the edit the old id no longer exists |
| Details after the id changed | Edit returns the new id as the Activity result | Details would otherwise look for an id that is gone |
| After a delete | Edit returns "deleted", and Details closes itself | Back must not reach a deleted item |
| Type of the id | Text typed by the user | The brief says it can be edited, and a tag can be "A-12" |
| The form | One `ItemForm` for New and Edit | No duplicated code |

## Files

Package `com.tzukasaf.lostfound`.

| File | Responsibility |
|---|---|
| `model/Item.kt`, `model/ItemModel.kt` | The data class and the in-memory list |
| `model/ItemErrors.kt` | Checks a form before it is saved |
| `list/`, `details/`, `form/` | The Activities with their screens |
| `ui/` | Theme, previews, and components that two screens share |

## Tasks

- [ ] **1. Project:** builds, with `CLAUDE.md`.
- [ ] **2. Model, tests first:** add, find, toggle returned, update, update with a new id, delete, and the form checks
      (empty field, taken id, own id is allowed).
- [ ] **3. List (SPEC 1-4):** row, checkbox, empty state, add button.
- [ ] **4. Form (SPEC 5, 6, 8-12):** New and Edit, errors, delete with a confirmation.
- [ ] **5. Details (SPEC 7, 9, 10):** every field, Edit, and the result that comes back from it.
- [ ] **6. Device checks:** all 7 acceptance checks, plus killing the process while Details is open.
- [ ] **7. Review and submit:** code review, design review, `REVIEW_LOG.md`, `README.md`, recording, tag `a2`.
