# WristMirror Multilingual 1.2.2

## Languages

English, Turkish, German, French, Spanish, Italian, Portuguese (European), Russian, Simplified Chinese, Polish, Dutch, Japanese, Korean, Arabic, Indonesian, Vietnamese.

## Implemented

- The 86 existing general UI labels, 44 face labels and 4 format notes are covered for all 14 additional languages (134 keys each, 1,876 entries).
- 33 additional presentation labels, including PIN and search fields, operation result titles/statuses and common update statuses, are translated for all 15 non-English languages. Original operation identifiers, version numbers, file names and watch identifiers are preserved.
- First-run information is translated into all 15 non-English languages. All translations have the original 2 sections, 7 bullet items and 6 bold spans.
- 15 locale-specific Android resource files cover 8 native Huawei ID chrome messages and 2 notification strings. The native Huawei ID chrome follows the in-app language via an explicit presentation-only extra; the official website itself remains controlled by Huawei. Notification resources follow Android's locale.
- Compose RTL layout direction for Arabic is enabled; visual testing is required.
- Existing stored language settings are retained. First-time setup selects a supported system language or English.
- Version name 1.2.2 (version code 10202).

## Verification and limitations

The project owner reports successfully building and testing the v1.2.2 debug APK on their device. The supplied APK passed ZIP integrity checking and its embedded signing certificate matches that of the supplied v1.2.1 APK (whose SHA-256 matches the previous GitHub release). These checks are not a substitute for full Android signature verification or tests on every device and locale.

Catalog key coverage is not complete application-wide localization. Some runtime/diagnostic text, descriptions, prompts and device-supplied strings may remain in English. Native-speaker review and exhaustive UI/RTL tests are not complete. No protocol, authentication, transfer or update-repository policy changes are intended.

The pre-rename test APK SHA-256 is `e6e775ea6cf8881bbb91d23b41897f16910926f360738464a6dfeae71d2002c1`. After the repository rename, the updater's exact URL and release-path checks were aligned with the new repository. Rebuild and verify the final APK before publishing; the pre-rename APK uses the old endpoint. Future in-place updates require the same application ID and signing certificate.

## Build

```powershell
git clone https://github.com/emrahb-ai/WristMirror-Multilanguage.git C:\WristMirror-Multilingual
cd C:\WristMirror-Multilingual
Copy-Item C:\WristMirror-main\local.properties .\local.properties
.\gradlew.bat assembleDebug
```
