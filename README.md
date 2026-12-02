# Android local daily journal

An Android learning application with journal files and user preferences.

## Origin and attribution

Original learning assignment: Pengayaan-5-Jurnal-Daily. This draft describes source code, not a released or security-reviewed journal product.

## Scope and verification

This draft is based on static inspection of the collected default-branch snapshot only, not repository history. Runtime was not tested. No installation, repository code execution, or remote changes were performed.

## Implemented in source

- Local journal creation, listing, reading/editing code paths, and long-press deletion.
- Filtering by generated filename, not title or body.
- First-run name setup and SharedPreferences-backed name/dark-mode settings.
- FileProvider export and ACTION_SEND sharing code.

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations

- New entries contain a plaintext title/date header and an XOR-obfuscated body, but the reader transforms the whole file. Reading and editing are therefore inconsistent by inspection.
- Update writes a different file format from create, and edit loading does not decode the body.
- Fixed-key XOR is obfuscation, not secure encryption. Do not use this build for sensitive journals.
- Opening an entry immediately launches the sharing chooser.
- Setup persists completion before checking that the name is nonempty. Reset clears preferences, not journal files.
- RecyclerView is imported but not declared directly in app/build.gradle.kts; dependency resolution has not been verified.

## Suggested next work (not implemented or promised)

Unify the file format and edit/read transformations, add round-trip tests, make sharing explicit, and review backup/privacy behavior. Replace XOR only through a deliberate security design if confidentiality is required.

## Source map

- `app/build.gradle.kts`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/ikhsan/dailyjournal/data/JournalManager.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/ui/main/MainActivity.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/ui/read/ReadActivity.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/ui/setting/SettingActivity.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/ui/splash/SetupActivity.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/ui/splash/SplashActivity.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/ui/write/WriteActivity.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/utils/EncryptionUtil.kt`
- `app/src/main/java/com/ikhsan/dailyjournal/utils/PrefManager.kt`
- `app/src/main/res/xml/file_paths.xml`
- `app/src/test/java/com/ikhsan/dailyjournal/ExampleUnitTest.kt`
- `build.gradle.kts`
- `gradle/gradle-daemon-jvm.properties`
- `gradle/libs.versions.toml`
- `gradle/wrapper/gradle-wrapper.properties`
- `settings.gradle.kts`
## Repository identity

Current repository: `sanalif/android-local-daily-journal`. Original repository identifier: `Pengayaan-5-Jurnal-Daily`. The original coursework context and contribution history are retained.
