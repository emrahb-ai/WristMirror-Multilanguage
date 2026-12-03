# WristMirror-TR

[English](README.en.md) · [Orijinal proje](https://github.com/Escosis/WristMirror) · [Orijinal Çince belge](README.upstream.zh.md)

WristMirror 1.2.1 tabanlı, bağımsız Türkçe ve İngilizce yerelleştirilmiş Android uygulaması. Huawei veya orijinal WristMirror geliştiricisinin resmî yayını değildir.

## İndir

En güncel APK: [GitHub Releases](https://github.com/emrahb-ai/WristMirror-TR/releases/latest).

## Çok dilli geliştirme (1.2.2)

16 dil destekli geliştirme adayının kapsamı ve yayın öncesi kontrol listesi: [MULTILINGUAL.md](MULTILINGUAL.md). Bu dal henüz kararlı APK yayını değildir.

## Özellikler

- Uygulama içinden Türkçe / English dil seçimi.
- Kadran ekranında yerelleştirilmiş dosya bilgileri, açıklamalar ve işlem düğmeleri.
- Bu deponun GitHub Releases bölümünden güncelleme denetimi.
- Orijinal uygulamanın cihaz bağlantısı ve kadran yönetimi işlevleri.

Cihaz, firmware ve HWT içeriğine göre uyumluluk farklılık gösterebilir. Yalnızca kullanım yetkiniz bulunan kadranları kullanın. İşlemin sonucunu saat üzerinde doğrulayın.

## Firmware 6.1 ve sonrası – uyumluluk notu

Firmware 6.1 ve sonraki sürümlerde doğrudan HWT kurulumu, cihaz modeline ve yazılım sürümüne bağlı olarak farklı davranabilir. Proje sahibinin kendi Huawei Watch GT 6 Pro testinde mevcut bir kadranın değiştirilmesi başarılı olmuştur. Bu gözlem, tüm cihazlarda veya tüm 6.1 ve sonraki firmware sürümlerinde aynı sonucun alınacağını garanti etmez. Doğrudan kurulum ile mevcut kadranı değiştirme farklı işlemlerdir; aktarımın tamamlanması tek başına kurulumun başarılı olduğunu göstermez. Sonucu saat üzerinde doğrulayın.

## Derleme

Android SDK (projedeki SDK/Build Tools sürümleri: 37 / 37.0.0), uyumlu JDK ve Gradle Wrapper gerekir. SDK konumunu Android Studio veya yerel `local.properties` dosyası ile ayarlayın.

Windows: `gradlew.bat assembleDebug`  
Linux/macOS: `./gradlew assembleDebug`

İlk dağıtım, proje sahibinin test ettiği 1.2.1 debug derlemesidir. Gelecekteki güncellemeler aynı uygulama kimliği ve imzalama sertifikası ile hazırlanmalıdır. Kaynak paketinde özel imzalama anahtarı bulunmaz.

## Lisans ve katkılar

Orijinal proje: [Escosis/WristMirror](https://github.com/Escosis/WristMirror), Apache-2.0. Bu bağımsız sürümde yerelleştirme, dil seçimi ve güncelleme kaynağı değiştirilmiştir. Orijinal telif ve üçüncü taraf bildirimleri [LICENSE](LICENSE) ve [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) dosyalarında korunmuştur. Orijinal değişiklik geçmişi: [CHANGELOG.md](CHANGELOG.md).
