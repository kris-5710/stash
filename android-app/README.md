# Stash Android

Native Android foundation for Stash, a personal, local-first visual content library.

## Current milestone

Phase 0 + Phase 1 foundation:
- Kotlin + Jetpack Compose
- Dark visual direction
- Pinterest-inspired staggered masonry feed
- Search field and content-type filters (sample data)
- Navigation shell and add-content placeholder

The cards currently use sample data. Persistence, real media picking, Android share intents, and link previews are intentionally not implemented yet.

## Open in Android Studio

1. Open Android Studio.
2. Choose **Open** and select this `android-app` directory.
3. Use JDK 17.
4. Allow Gradle sync and install Android SDK Platform 35 if prompted.
5. Run the `app` configuration on an Android device or emulator (API 26+).

This initial scaffold does not include the Gradle wrapper. Android Studio can sync it using its configured Gradle installation; a wrapper will be added when the build environment is standardized.

## Package

`com.kris5710.stash`
