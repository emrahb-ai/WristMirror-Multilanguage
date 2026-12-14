# WristMirror Multilingual — v1.2.3

[Türkçe](README.md) · [Upstream project](https://github.com/Escosis/WristMirror) · [Original Chinese documentation](README.upstream.zh.md)

An independent Android localization of WristMirror 1.2.1 with **16 in-app language options**, not an official release by Huawei or the upstream developer.

## Download

[GitHub Releases — APK and SHA-256](https://github.com/emrahb-ai/WristMirror-Multilanguage/releases)

## Multilingual — 16 languages

English · Türkçe · Deutsch · Français · Español · Italiano · Português · Русский · 简体中文 · Polski · Nederlands · 日本語 · 한국어 · العربية · Bahasa Indonesia · Tiếng Việt

Select a language under Settings → App language. On first use, a supported system language is selected automatically; saved preferences are preserved.

## What's new in v1.2.3

- Reserve known IDs from incomplete watch-face rows; reject inventories with unidentified resources for device operations.
- Block replacement, deletion and activation for duplicate or numerically equivalent IDs without blocking unrelated unique targets.
- Check new direct-install IDs against all accounted occupied IDs, including incomplete rows.
- Additional post-operation safeguards against ambiguous targets and incomplete current-face information.
- Retain all 16 language options and add four inventory regression tests.

The project owner reports a successful debug build, unit-test task and real-device validation on the merged functional changes (December 14, 2026). This does not guarantee compatibility on all watches or firmware versions. Rebuild and verify the v1.2.3 distribution APK with the existing signing certificate before publication.

## What's new in v1.2.2

- 14 additional languages: German, French, Spanish, Italian, Portuguese, Russian, Simplified Chinese, Polish, Dutch, Japanese, Korean, Arabic, Indonesian and Vietnamese.
- Expanded translations for general UI labels, the watch-face screen, HWT format descriptions, first-run guidance and native Huawei ID screen text.
- Additional device, operation-result and update messages.
- Right-to-left (RTL) Compose layout direction for Arabic.
- Update checks against this repository's GitHub Releases; existing device connection and watch-face management functionality is retained.

The project owner reports successfully building and testing the 1.2.2 debug APK on their device. After the repository rename, the update endpoints were aligned with the new repository; the release APK should be rebuilt from these sources. Some runtime/diagnostic messages may still be in English; Huawei controls the language of its own sign-in website. Independent native-speaker review and comprehensive device testing across all languages have not been completed. See [MULTILINGUAL.md](MULTILINGUAL.md).

Compatibility depends on the device, firmware and HWT content. Only use content you are authorized to use and verify the result on the watch.

## Firmware 6.1 and later – compatibility note

Direct HWT installation on firmware 6.1 and later may behave differently depending on the device model and firmware version. In the project owner's own test on a Huawei Watch GT 6 Pro, replacing an existing watch face was successful. This observation does not guarantee the same result on every device or every firmware version from 6.1 onward. Direct installation and replacement of an existing watch face are distinct operations; a completed transfer alone does not establish successful installation. Verify the result on the watch.

Build with the Gradle wrapper (`gradlew.bat assembleDebug` on Windows) and the SDK / Build Tools versions specified in the project. Set the local SDK path using Android Studio or `local.properties`. The 1.2.2 APK is the project owner's tested debug build. v1.2.3 and future in-place updates require the same application ID and signing certificate. No private signing key is included.

Upstream: [Escosis/WristMirror](https://github.com/Escosis/WristMirror), Apache-2.0. Changes include multilingual localization, language selection and update source. Original copyright and third-party notices remain in [LICENSE](LICENSE) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
