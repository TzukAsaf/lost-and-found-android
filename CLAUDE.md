# Lost & Found, list (Assignment 2)

A board of lost and found items with four screens. `SPEC.md` says what it does. Read it before writing code.

## Stack

- Kotlin, Jetpack Compose, Material 3. One module (`app`).
- Package `com.tzukasaf.lostfound`. minSdk 33, targetSdk 37.
- Versions live in `gradle/libs.versions.toml` only.

## Layout

- `model/`: `Item`, the in-memory `ItemModel`, and the form checks. No UI code.
- `list/`, `details/`, `form/`: one Activity per screen, with its composable screen next to it.
- `ui/components/`: what two screens share. `ui/theme/`: colours, type, shapes, spacing. `ui/preview/`: previews.

## Commands

- `./gradlew assembleDebug` builds the app.
- `./gradlew testDebugUnitTest` runs the tests.

## Architecture rules

- Every screen is its own Activity, opened with an explicit `Intent`. This assignment asks for it.
- An `Intent` carries an item's id, never the item. The next screen finds the item by its id.
- `ItemModel.shared` is the only copy of the data. Only Activities touch it; composables get values and lambdas.
- To change an item, find it by the id it had before the edit. The new id may be different.
- The list in memory is lost when Android kills the app. A screen whose item is gone closes itself.
- A second tap never opens a second copy of a screen and never saves twice.
- `List` outside, never `MutableList`. Replace an item with `copy`, never change it in place.

## Code rules

- No `!!`, no swallowed exceptions. Short functions. A comment says why, not what.
- What the user typed is in `rememberSaveable`. Every lazy list has `key = { it.id }`.
- Everything in `model/` has a unit test, written before the code.

## Design rules

- The yellow id tag is the one bold element. It is the only thing that uses `tertiaryContainer`.
- Green (`primary`) means "you can do something here". One filled button per screen.
- The list is rows with dividers, not a stack of cards.
- Colours, shapes and text styles come from `MaterialTheme`, gaps from `MaterialTheme.spacing`.
  `Color(0x...)` appears only in `ui/theme/Color.kt`.
- No gradients, added shadows, emoji, decorative icons or all-caps labels. Nothing on screen without a job.
- Buttons say what they do: "Save changes", not "OK". Errors say how to fix the problem.
- An error is also visible next to the button that caused it, not only at its field.
- Every button has a name in the accessibility tree. Check it there, not in the code.
- Every string is in `values/strings.xml`, with its Hebrew in `values-iw/strings.xml`.
- Use `start` and `end`. Touch targets are at least 48 dp.
- Check every change in light, dark, Hebrew, 200% font, 320 dp and a tablet. Check a fix the same way.

## Motion rules

- Motion shows what changed. Nothing moves on its own or only for decoration.
- UI feedback takes at most about 300 ms. Only a rare moment, like opening an item, may bounce.
- What people do often moves less than what they do rarely.
- An animation never plays again after a rotation: what already happened is in `rememberSaveable`.
- Main buttons are at least 56 dp high.

## Never

- XML layouts, Fragments, Material 2, Navigation, a ViewModel, Room or Firebase. They belong to A3 and A4.
- Libraries, permissions or features that are not in `SPEC.md`.
- Commit `local.properties`, keystores, `google-services.json` or API keys.

## Done means

- It builds, the tests pass, and it was run on an emulator and rotated.
- Mistakes the agent made are in `REVIEW_LOG.md`, each with the rule that prevents it.
