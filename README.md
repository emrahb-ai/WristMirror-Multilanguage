# WristMirror Multilingual — v1.2.3

[English](README.en.md) · [Orijinal proje](https://github.com/Escosis/WristMirror) · [Orijinal Çince belge](README.upstream.zh.md)

WristMirror 1.2.1 tabanlı, **16 dil seçenekli** bağımsız Android uygulaması. Huawei veya orijinal WristMirror geliştiricisinin resmî yayını değildir.

## İndir

[GitHub Releases — APK ve SHA-256](https://github.com/emrahb-ai/WristMirror-Multilanguage/releases)

## Multilingual — 16 dil

English · Türkçe · Deutsch · Français · Español · Italiano · Português · Русский · 简体中文 · Polski · Nederlands · 日本語 · 한국어 · العربية · Bahasa Indonesia · Tiếng Việt

Ayarlar → Uygulama dili bölümünden dil seçebilirsiniz. İlk kullanımda desteklenen sistem dili otomatik seçilir; kayıtlı dil tercihi korunur.

## v1.2.3 yenilikleri

- Eksik kadran satırlarının bilinen kimlikleri ayrılmış olarak tutulur; kimliği belirlenemeyen listeler güvenli işlem için kullanılmaz.
- Tekrarlanan ve sayısal olarak eşdeğer ID'ler yalnızca ilgili kadranın değiştirilmesini, silinmesini ve etkinleştirilmesini engeller.
- Doğrudan HWT kurulumunda yeni ID, eksik satırlar dahil bilinen tüm dolu ID'lere karşı kontrol edilir.
- İşlem sonrası doğrulamalarda belirsiz hedeflere ve eksik aktif kadran bilgilerine karşı ek kontroller.
- Mevcut 16 dil seçeneği korunur; dört yeni envanter regresyon testi eklenmiştir.

Proje sahibi, bu değişikliklerin birleştirildiği kaynaklarda debug derleme ve unit test görevinin başarılı olduğunu, gerçek cihaz doğrulamasının da başarılı sonuçlandığını bildirmiştir (14 Aralık 2026). Bu, tüm saat ve firmware sürümlerinde uyumluluk garantisi değildir. v1.2.3 dağıtım APK'sı yayınlanmadan önce aynı imzayla yeniden derlenmeli ve doğrulanmalıdır.

## v1.2.2 yenilikleri

- 14 yeni dil: Almanca, Fransızca, İspanyolca, İtalyanca, Portekizce, Rusça, Basitleştirilmiş Çince, Lehçe, Hollandaca, Japonca, Korece, Arapça, Endonezce ve Vietnamca.
- Genel arayüz, kadran ekranı, HWT biçim açıklamaları, ilk kullanım bilgileri ve Huawei ID ekranının yerel metinleri için genişletilmiş çeviriler.
- Ek cihaz, işlem sonucu ve güncelleme metinleri.
- Arapça için Compose sağdan sola (RTL) arayüz yönü.
- Bu deponun GitHub Releases bölümünden güncelleme denetimi; mevcut cihaz bağlantısı ve kadran yönetimi işlevleri korunur.

Proje sahibi v1.2.2 debug derlemesini derleyip cihazında test ettiğini ve sağlıklı çalıştığını bildirmiştir. Depo adı değiştikten sonra güncelleme adresleri yeni depoya uyarlanmıştır; yayımlanacak APK bu son kaynaklardan yeniden derlenmelidir. Bazı çalışma zamanı/diagnostik metinleri İngilizce kalabilir; Huawei'nin kendi giriş sayfasının dili Huawei tarafından belirlenir. Tüm dillerde bağımsız ana dil incelemesi ve kapsamlı cihaz testi yapılmamıştır. Ayrıntılar: [MULTILINGUAL.md](MULTILINGUAL.md).

Cihaz, firmware ve HWT içeriğine göre uyumluluk farklılık gösterebilir. Yalnızca kullanım yetkiniz bulunan kadranları kullanın. İşlemin sonucunu saat üzerinde doğrulayın.

## Firmware 6.1 ve sonrası – uyumluluk notu

Firmware 6.1 ve sonraki sürümlerde doğrudan HWT kurulumu, cihaz modeline ve yazılım sürümüne bağlı olarak farklı davranabilir. Proje sahibinin kendi Huawei Watch GT 6 Pro testinde mevcut bir kadranın değiştirilmesi başarılı olmuştur. Bu gözlem, tüm cihazlarda veya tüm 6.1 ve sonraki firmware sürümlerinde aynı sonucun alınacağını garanti etmez. Doğrudan kurulum ile mevcut kadranı değiştirme farklı işlemlerdir; aktarımın tamamlanması tek başına kurulumun başarılı olduğunu göstermez. Sonucu saat üzerinde doğrulayın.

## Derleme

Android SDK (projedeki SDK/Build Tools sürümleri: 37 / 37.0.0), uyumlu JDK ve Gradle Wrapper gerekir. SDK konumunu Android Studio veya yerel `local.properties` dosyası ile ayarlayın.

Windows: `gradlew.bat assembleDebug`  
Linux/macOS: `./gradlew assembleDebug`

1.2.2 dağıtımı, proje sahibinin test ettiği debug derlemesidir. v1.2.3 ve sonraki yerinde güncellemeler aynı uygulama kimliği ve imzalama sertifikası ile hazırlanmalıdır. Kaynak paketinde özel imzalama anahtarı bulunmaz.

## Lisans ve katkılar

Orijinal proje: [Escosis/WristMirror](https://github.com/Escosis/WristMirror), Apache-2.0. Bu bağımsız sürümde çok dilli yerelleştirme, dil seçimi ve güncelleme kaynağı değiştirilmiştir. Orijinal telif ve üçüncü taraf bildirimleri [LICENSE](LICENSE) ve [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) dosyalarında korunmuştur. Orijinal değişiklik geçmişi: [CHANGELOG.md](CHANGELOG.md).
