# Review log

What the agent (Claude Code) got wrong in this project, how it was noticed and how it was fixed.
Findings 1-3 come from a code review by a second agent, before the first commit of the screens.
Findings 4-5 come from running the app on an emulator.

## 1. A double tap opened two screens

- **Generated:** plain `startActivity` calls, with the default launch mode.
- **Why wrong:** two quick taps on "Report an item" opened two forms. After saving the top one, the user met an
  empty form instead of the list. With two edit screens, a save in the lower one used an id that was gone.
- **Found by:** the code review.
- **Fix:** `launchMode="singleTop"` for New and Details. Details opens Edit only while it is `RESUMED`, because Edit
  returns a result. Checked with a double tap: one screen opens.
- **Rule:** `CLAUDE.md`, Architecture rules: a second tap never opens a second copy.

## 2. Saving could look like it did nothing

- **Generated:** errors only under the fields.
- **Why wrong:** Save is at the bottom of the form. With the keyboard open, the field with the error can be
  scrolled off the screen, and a screen reader said nothing.
- **Found by:** the code review.
- **Fix:** one line above Save says that nothing was saved, and it is announced (`liveRegion`).
- **Rule:** `CLAUDE.md`, Design rules: an error is visible next to the button that caused it.

## 3. A second tap on Save could crash the app

- **Generated:** `ItemModel.shared.add(item)` and then `finish()`, with no guard.
- **Why wrong:** `add` refuses an id that is taken by throwing. A second tap before the screen closes would add
  the same id again. This was found by reading; the crash itself was not reproduced.
- **Found by:** the code review.
- **Fix:** both form Activities ignore a save when `isFinishing`.
- **Rule:** `CLAUDE.md`, Architecture rules, the same rule as finding 1.

## 4. The main button had no name for screen readers

- **Generated:** `ExtendedFloatingActionButton` with `contentDescription = null // the text says it`.
- **Why wrong:** this Material 3 button hides its text from screen readers and uses the icon's description. With
  `null`, the most important button in the app was an unnamed button. The comment was confidently wrong.
- **Found by:** the emulator's accessibility tree: the button was on the screen but its text was not in the tree.
- **Fix:** the icon carries the description.
- **Rule:** `CLAUDE.md`, Design rules: check the name of every button in the accessibility tree.

## 5. Fixing the phone number broke the location in Hebrew

- **Generated:** to keep phone numbers left to right, `Field` got a `direction` parameter whose default was
  `TextDirection.Content`.
- **Why wrong:** the default also changed the other fields. In Hebrew, a location typed in English jumped to the
  left side of the screen, away from its label.
- **Found by:** a screenshot of the details screen in Hebrew at 200% font.
- **Fix:** the default is `TextDirection.Unspecified`, so only the phone number is different.
- **Rule:** `CLAUDE.md`, Design rules: check every change in Hebrew and at 200% font, also a fix.
