<p align="center"><br><img src="https://user-images.githubusercontent.com/236501/85893648-1c92e880-b7a8-11ea-926d-95355b8175c7.png" width="128" height="128" /></p>
<h3 align="center">Image Manipulator Plugin</h3>
<p align="center"><strong><code>@capacitor-community/image-manipulator</code></strong></p>
<p align="center">
  Capacitor community plugin to manipulate images (resize, compress, crop etc.)
</p>

<p align="center">
  <img src="https://img.shields.io/maintenance/yes/2026?style=flat-square" />
  <a href="https://www.npmjs.com/package/@capacitor-community/image-manipulator"><img src="https://img.shields.io/npm/l/@capacitor-community/image-manipulator?style=flat-square" /></a>
  <br>
  <a href="https://www.npmjs.com/package/@capacitor-community/image-manipulator"><img src="https://img.shields.io/npm/dw/@capacitor-community/image-manipulator?style=flat-square" /></a>
  <a href="https://www.npmjs.com/package/@capacitor-community/image-manipulator"><img src="https://img.shields.io/npm/v/@capacitor-community/image-manipulator?style=flat-square" /></a>
  <!-- ALL-CONTRIBUTORS-BADGE:START - Do not remove or modify this section -->
  <a href="#contributors-"><img src="https://img.shields.io/badge/all%20contributors-1-orange?style=flat-square" /></a>
  <!-- ALL-CONTRIBUTORS-BADGE:END -->
</p>

## Table of Contents

- [Maintainers](#maintainers)
- [About](#about)
- [Plugin versions](#plugin-versions)
- [Supported Platforms](#supported-platforms)
- [Install](#install)
- [Release checks](#release-checks)
- [API](#api)
- [Troubleshooting](#troubleshooting)

## Maintainers

| Maintainer | GitHub                          | Active |
| ---------- | ------------------------------- | ------ |
| ryaa       | [ryaa](https://github.com/ryaa) | yes    |

## About

This capcitor plugin allows reading image dimensions (width and height) and resize images.
This plugin is inspired and similar to [cordova-plugin-image-resizer](https://github.com/JoschkaSchulz/cordova-plugin-image-resizer) plugin. Please note that it does not depend on **cordova-plugin-camera** plugin and can be used independently.

<br>

**Features:**

- supports getting image dimensions
- supports resizing image
- supports Android and iOS platforms

## Plugin versions

| Capacitor version | Plugin version |
| ----------------- | -------------- |
| 9.x               | 9.x            |
| 8.x               | 8.x            |
| 7.x               | 7.x            |
| 6.x               | 6.x            |

## Supported Platforms

Version 9 requires Capacitor 9, Android API 26 or later (compile SDK 37), and iOS 16 or later.
Both CocoaPods and Swift Package Manager are supported. Use Node.js 24 or later for the Capacitor 9 CLI.

## Install

For Capacitor 9, run

```bash
npm install @capacitor-community/image-manipulator@9
npx cap sync
```

For Capacitor 8, run

```bash
npm install @capacitor-community/image-manipulator@8
npx cap sync
```

## Release checks

Run `npm ci`, `npm run lint`, `npm run verify` and `npm pack` from the plugin root.
In `example-app`, run `npm ci`, `npm run build` and `npx cap sync`.
To test the packed plugin, install the tarball in a clean Capacitor app before syncing.
Check Android debug and minified release builds, then build iOS using both package managers.

For each platform, resize an 800 × 600 JPEG within 200 × 300 with `fixRotation: true`.
Expect 200 × 150 for landscape and 200 × 266 for EXIF orientations 6 and 8.
Check the direction of rotation using a visible marker. Reopen `imagePath` with `getDimensions()`
and compare with `resizedWidth`, `resizedHeight` and the image loaded via `webPath`.
A 120 × 90 JPEG should keep its path and return `resized: false`. Repeat with an 800 × 600 JPEG
with EXIF orientation 6 or 8 and 600 × 800 bounds. The file should stay unchanged and both
methods should report 600 × 800. Check each bound on its own as well. A missing file should reject.

Before merging the migration, preserve the last reviewed Capacitor 8 commit on `8.x`.
Publish reviewed 9.x releases from `master` with `npm publish --tag latest` and subsequent
8.x releases from `8.x` with `npm publish --tag cap8`. Confirm the tags with
`npm dist-tag ls @capacitor-community/image-manipulator`.

## API

<docgen-index>

* [`getDimensions(...)`](#getdimensions)
* [`resize(...)`](#resize)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### getDimensions(...)

```typescript
getDimensions(options: GetDimensionsOptions) => Promise<{ width: number; height: number; }>
```

Get the displayed image dimensions, accounting for EXIF rotation.

| Param         | Type                                                                  | Description                           |
| ------------- | --------------------------------------------------------------------- | ------------------------------------- |
| **`options`** | <code><a href="#getdimensionsoptions">GetDimensionsOptions</a></code> | options to get dimensions of an image |

**Returns:** <code>Promise&lt;{ width: number; height: number; }&gt;</code>

**Since:** 6.0.0

--------------------


### resize(...)

```typescript
resize(options: ResizeOptions) => Promise<{ originalWidth: number; originalHeight: number; resizedWidth: number; resizedHeight: number; imagePath: string; webPath: string; resized: boolean; }>
```

Method to resize an image based on the provided options and return the resized image details. Please note that the resized
image will respect the aspect ratio of the original image and will be resized to be equal to less of the provided maxWidth or maxHeight.
If the image both width and height are less than the provided maxWidth and maxHeight, the image will not be resized
and the original image details will be returned with resized as false.
If either maxWidth or maxHeight is not provided or 0, this parameter will be ignored (not used) and the image will be
resized based on the provided maxWidth or maxHeight, accordingly.
Please note that either maxWidth or maxHeight must be provided to resize an image.

| Param         | Type                                                    | Description                |
| ------------- | ------------------------------------------------------- | -------------------------- |
| **`options`** | <code><a href="#resizeoptions">ResizeOptions</a></code> | Options to resize an image |

**Returns:** <code>Promise&lt;{ originalWidth: number; originalHeight: number; resizedWidth: number; resizedHeight: number; imagePath: string; webPath: string; resized: boolean; }&gt;</code>

**Since:** 6.0.0

--------------------


### Interfaces


#### GetDimensionsOptions

| Prop            | Type                | Description                                  | Since |
| --------------- | ------------------- | -------------------------------------------- | ----- |
| **`imagePath`** | <code>string</code> | The path to the image to get its dimensions. | 6.0.0 |


#### ResizeOptions

| Prop              | Type                 | Description                                                                                                                | Since |
| ----------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`imagePath`**   | <code>string</code>  | The path to the image to resize.                                                                                           | 6.0.0 |
| **`folderName`**  | <code>string</code>  | (Android Only) The name of the folder to store the resized images (optional, defaults to 'ResizedImages' if not provided). | 6.0.0 |
| **`fileName`**    | <code>string</code>  | The name of the resized file without extension (optional, timestamp as name if not provided).                              | 6.0.0 |
| **`quality`**     | <code>number</code>  | The resized image quality from 0 to 100, where 100 is max (optional, defaults to 85 if not provided).                      | 6.0.0 |
| **`maxWidth`**    | <code>number</code>  | The max width of the resized image (optional, but at least either height or width must be provided).                       | 6.0.0 |
| **`maxHeight`**   | <code>number</code>  | The max height of the resized image (optional, but at least either width or height must be provided).                      | 6.0.0 |
| **`fixRotation`** | <code>boolean</code> | Fix the rotation of the image based on EXIF metadata (optional, defaults to false if not provided).                        | 6.0.0 |

</docgen-api>

## Usage

Please also see **example-app** for a complete example.

### Resize image

```
import { ImageManipulator } from '@capacitor-community/image-manipulator';

const options: ImageResizeOptions = {
  imagePath: 'path/to/image.jpg',
  maxWidth: 300,
  maxHeight: 300,
  quality: 85,
  folderName: 'ResizedImages',
  fileName: 'resized',
  fixRotation: true
};
const result = await ImageManipulator.resize(options);
```

### Resize image

```
import { ImageManipulator } from '@capacitor-community/image-manipulator';

const options: GetDimensionsOptions = {
  imagePath: 'path/to/image.jpg'
};
const result = await ImageManipulator.getDimensions(options);
```
