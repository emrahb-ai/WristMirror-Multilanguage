# EN / TR in-app language selection — preview

This folder contains the language preference source and an integration script for the previously English-localized WristMirror 1.2.1 source tree (not the original Chinese tree). No complete application or APK is published here.

1. Extract a clean copy of the English-localized source.
2. Run `python apply_language.py PATH_TO_ENGLISH_SOURCE_ROOT` from this folder.
3. Open the modified Android project in Android Studio.
4. Build with the upstream Gradle/JDK requirements.
5. In Settings, choose **App language → English / Türkçe**.

The patch changes presentation only: a locally persisted language setting, reactive Compose labels, and a busy-state guard. It provides 86 Turkish labels. Remaining runtime messages, account web screens, logs and introduction text may still be English. No device or complete Android build validation has been performed. This is a preview, not a release APK.

## Türkçe

Bu klasörde İngilizceleştirilmiş 1.2.1 kaynakları için dil seçimi entegrasyon kodu bulunur. Temiz kaynak dizinine yukarıdaki Python betiğini uygulayın. Ayarlar > Uygulama dili menüsünden English / Türkçe seçilebilir. Tam APK ve tüm metinlerin Türkçeleştirilmesi henüz tamamlanmamıştır.

Original project: https://github.com/Escosis/WristMirror — Apache-2.0. See repository license and notices.
