# WristMirror 1.2.2 multilingual development candidate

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

## Remaining release gates

This is a development candidate, not a published or fully verified release. Catalog key coverage is not complete application-wide localization. Some runtime/diagnostic text, descriptions, prompts and device-supplied strings still fall back to English; the runtime text inventory and native-speaker review are not complete. No protocol, authentication, transfer or update-repository policy changes are intended. The Android build, install-over-1.2.1 signing compatibility, language switching, Arabic direction and actual-device operation tests have not been performed in this environment.

Build on the original build machine using its original debug signing key (or the exact same signing certificate as the published APK). Do not uninstall the existing app to hide a signing mismatch. Publish only after the APK is verified and the remaining localization and device tests pass. Keep the existing v1.2.1 release available.

```powershell
git clone --branch feature/multilingual-de-fr-es https://github.com/emrahb-ai/WristMirror-TR.git C:\WristMirror-1.2.2
cd C:\WristMirror-1.2.2
Copy-Item C:\WristMirror-main\local.properties .\local.properties
.\gradlew.bat assembleDebug
adb install -r .\app\build\outputs\apk\debug\app-debug.apk
```
