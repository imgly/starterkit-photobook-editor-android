## Photobook Editor Starter Kit in Android

<div align="center">
  <img src="screenshot.png" width="300">
</div>

The starter kit is built on top of the Creative Editor SDK.
It turns a selection of photos into a printable photo book, with the designs of the web photobook starter
kit. Users pick a size, a style and their photos, or tap "Use examples" for a set of example photos. The kit
fills the book, and the editor lets them change layouts, replace photos, edit captions, add and reorder
pages, check the design, preview the book as spreads and export a print PDF. Books are not saved: the PDF
is the result.

### Repository Structure

- Repository is a fully functional Android project with `:starter-kit` and `:app` modules.
- `:starter-kit` library module encapsulates the implementation. Start at `PhotobookApp.kt`, the full
  flow: "Create new Book", photo selection, editor, preview and export.
  `PhotobookConfiguration.kt` wires the editor's `onCreate`, `onLoaded`, `onExport`, `onClose`,
  `navigationBar`, `dock`, `inspectorBar`, `canvasMenu`, `assetLibrary` and `overlay` slots.
- `:app` application module launches `MainActivity.kt`, which displays `PhotobookApp`.

### Content

The designs come from the IMG.LY CDN, as in the web kit, so the kit needs network access:

- a style scene (`.imgly`) for each size and style, with the cover, the inside pages, the spine and the back,
- about 360 page layouts for each size, grouped by their number of photos,
- the 50 example photos behind "Use examples".

They are demo content. `content/PhotobookContent.kt` is the one interface for all of them: pass your own
implementation to `PhotobookApp` to serve them from your server or the app's assets.

### Where to change things

- **Book sizes**: `model/BookFormat.kt`. Each size needs a style scene and layouts of its `id`.
- **Styles and their example captions**: `model/BookStyle.kt`. The size and style images are in
  `assets/ly.img.photobook/`.
- **How auto-fill matches photos to slots**: `scene/AutoFill.kt`
- **What happens when a layout is applied**: `scene/Layouts.kt`
- **The design checks and the low resolution thresholds**: `validation/Validation.kt`

### How the editor is customized

- The pages overview is the editor's own pages view mode. The cover stays first, and the spine and the back
  stay last: a page that "Move Up", "Move Down" or "Add Page" puts past them moves back. "Add Page" opens
  "Select Layout" for the new page.
- The page editor has a dock with "Pages", "Layout" and "Photos". Tapping a photo in "Photos" fills the
  first empty slot of the page. Tapping an empty slot opens the photo library with the book's photos first
  and the device gallery second.
- "Select Layout" applies a layout and keeps the page's photos, with their filters and adjustments, and the
  text the user typed. Each photo is fitted to its new slot, so its crop resets. Photos that no longer fit
  wait for that page and come back without their edits when a larger layout is applied.
- The navigation bar's "Check" shows the number of issues: elements outside or across the page edge, low
  resolution photos, duplicate photos, empty pages, empty slots and placeholder captions. "Select" opens the
  issue in the page editor. The check does not block the export.
- "Export" makes a PDF with one page for each book page, with crop and registration marks, and opens
  "Preview Book" with its pages: the back, the spine and the cover together, then the inside pages as facing
  pairs. A pinch or a double tap zooms in place: the whole list, or the double page on screen. "Share" shares the same PDF. Empty slots are left out. The web kit also converts the PDF to PDF/X-4; that needs a
  converter such as Ghostscript, which this kit does not add.
- Back from the pages overview asks before it discards the book.

### Building The Repository

1. Clone the repository.
2. [Create and launch](https://developer.android.com/studio/run/managing-avds) a new android emulator or use an existing one.
3. Open the local repository via `Android Studio` and click the `Run` button or go to the local repository via terminal and call `./gradlew installDebug`.

### Useful links

- [Starter Kit Documentation](https://img.ly/docs/cesdk/android/starterkits/)
- [CESDK Android Documentation](https://img.ly/docs/cesdk/android)
- [CESDK Android Source Code](https://github.com/imgly/cesdk-android)
- [CESDK Android Examples and Play Store App Code](https://github.com/imgly/cesdk-android-examples)
