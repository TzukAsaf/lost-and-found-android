# Lost & Found

A board of lost and found items: a list, a form to report an item, its details, and editing or deleting it. Written in
Jetpack Compose, in English and Hebrew, light and dark. The items are kept in memory and are gone when the app closes.

Assignment 2 in Mobile Application Development (681180), Colman College.

**Screen recording:** [a short demo](https://github.com/TzukAsaf/lost-and-found-android/releases/download/a2/lost-and-found-demo.mp4)

## Run it

1. Open the project in a current version of Android Studio. It needs Android SDK 37.
2. Start an emulator or connect a phone with Android 13 (API 33) or newer.
3. Press Run, or use the command line:

```
./gradlew installDebug
./gradlew testDebugUnitTest
```

## Where things are

- `model/`: the item, the list in memory and the form checks, with unit tests.
- `list/`, `details/`, `form/`: one Activity per screen, with its composables.
- `ui/`: the theme, the previews and the shared components.

- `SPEC.md`: what the app does, and how to check it.
- `CLAUDE.md`: the rules the agent worked by.
- `REVIEW_LOG.md`: what the agent got wrong.
- `AI_DECLARATION.md`: what was done with AI.
- `docs/plans/`: the implementation plan.

## Use of AI

The specification, the code, the tests, the picture and icon, and these documents were written with Claude Code,
directed by the authors. A second agent reviewed the code, and the app was checked on an Android 13 emulator.

The Assistant typeface is under the SIL Open Font License, in `docs/licenses/`.
