# Changelog

All notable changes to this project will be documented in this file.

## 9.0.0 (unreleased)

- Add Capacitor 9 support for Android API 26+ and iOS 16+ with CocoaPods and SwiftPM. Install with `npm install @capacitor-community/image-manipulator@9` and run `npx cap sync`. Capacitor 8 apps should stay on `@8`.
- Update the demo app and enable R8 optimization for its release build.
- On Android, read EXIF from file and content URIs, apply the requested bounds after accounting for rotation, and return the saved bitmap dimensions. Reject undecodable images.
- Android `getDimensions()` now reports the displayed width and height for JPEGs rotated 90° or 270° by EXIF. With `fixRotation: true`, `resize()` uses those dimensions even when returning the original file.
- Android `getDimensions()` and `resize()` now reject with the error message without the Java exception class prefix, which could change in minified builds.
- On iOS, preserve the preview URL for an unchanged image passed as a file URL.
- On iOS, four rejection messages now use readable text instead of uppercase identifiers (e.g. `Failed to load image` replaces `FAILED_TO_LOAD_IMAGE_ERROR`). Apps comparing message strings should update their checks. See [#7](https://github.com/capacitor-community/image-manipulator/pull/7).

## [v8.0.0](https://github.com/capacitor-community/image-manipulator/compare/v7.0.0...v8.0.0) (2026-02-09)

### Chores

- support capacitor v8.0.0 ([#4](https://github.com/capacitor-community/volume-buttons/pull/4)), ([c42723a](https://github.com/capacitor-community/volume-buttons/commit/c42723aa7076cd9d21c34777b24f023439deaf33))
- updated **Image Manipulator Demo** application to make it compatible with the latest capacitor version 8 plugin

## [v7.0.0](https://github.com/capacitor-community/image-manipulator/compare/v6.0.0...v7.0.0) (2025-02-03)

### Chores

- support capacitor v7.0.0 ([#2](https://github.com/capacitor-community/volume-buttons/pull/2)), ([941779f](https://github.com/capacitor-community/volume-buttons/commit/941779f0dbaa6a682fb2bb323759cc74a2737a5d))
- updated **Image Manipulator Demo** application to make it compatible with the latest capacitor version 7 plugin

## v6.0.0

- initial release
