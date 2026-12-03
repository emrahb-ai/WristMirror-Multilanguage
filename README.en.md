# WristMirror-TR

[Türkçe](README.md) · [Upstream project](https://github.com/Escosis/WristMirror) · [Original Chinese documentation](README.upstream.zh.md)

An independent Turkish/English localization of WristMirror 1.2.1 for Android, not an official release by Huawei or the upstream developer.

Download: [GitHub Releases](https://github.com/emrahb-ai/WristMirror-TR/releases/latest).

Multilingual 1.2.2 development candidate: [scope and release gates](MULTILINGUAL.md). This branch is not a stable APK release yet.

Features include in-app language selection, localized watch-face information and controls, and update checks against this repository. Device compatibility depends on the model, firmware and HWT content. Only use content you are authorized to use and verify the result on the watch.

## Firmware 6.1 and later – compatibility note

Direct HWT installation on firmware 6.1 and later may behave differently depending on the device model and firmware version. In the project owner's own test on a Huawei Watch GT 6 Pro, replacing an existing watch face was successful. This observation does not guarantee the same result on every device or every firmware version from 6.1 onward. Direct installation and replacement of an existing watch face are distinct operations; a completed transfer alone does not establish successful installation. Verify the result on the watch.

Build with the Gradle wrapper (`gradlew.bat assembleDebug` on Windows) and the SDK / Build Tools versions specified in the project. Set the local SDK path using Android Studio or `local.properties`. The initial distributed APK is the project owner's tested 1.2.1 debug build. Future in-place updates require the same application ID and signing certificate. No private signing key is included.

Upstream: [Escosis/WristMirror](https://github.com/Escosis/WristMirror), Apache-2.0. Changes include localization, language selection and update source. Original copyright and third-party notices remain in [LICENSE](LICENSE) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
