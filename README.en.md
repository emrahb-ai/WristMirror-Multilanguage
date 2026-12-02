# WristMirror — English and Turkish localization

[Türkçe README](README.md) · [Original project](https://github.com/Escosis/WristMirror)

An independent localization preview for WristMirror 1.2.1, not an official upstream release.

## Language resources

- [English translation catalog (110 entries)](localization/en/translations.tsv) and [Android English resources](app/src/main/res/values-en/).
- [Turkish translation catalog (266 entries)](translations.tsv) and [Android Turkish resources](app/src/main/res/values-tr/).

## Firmware 6.1 compatibility

Direct HWT installation behavior may vary on firmware 6.1 and later. The repository owner reports that the existing-watch-face replacement feature worked in their own test. This report has not been independently verified and does not establish compatibility across devices or later firmware builds. Transfer completion alone does not establish that a watch face was accepted by the device. Use only content you are authorized to use and comply with device-supported installation requirements.

## Project status

This repository contains localization resources and catalogs only, not a complete buildable Android application or APK. Coverage is partial; XML resources alone do not translate hardcoded UI text. No Android build or device testing has been performed as part of this publication. Protocol, signature and authorization behavior have not been modified.

## License

Original project by Escosis. The upstream [Apache-2.0 license](LICENSE) and [third-party notices](THIRD_PARTY_NOTICES.md) are retained. Localization contributions are provided under Apache-2.0.

## In-app language selection

[EN/TR language preview](localization/multilingual/) — integration code for the English-localized 1.2.1 source tree, with 86 Turkish labels and persistent language preference. Android build and device testing remain pending.
