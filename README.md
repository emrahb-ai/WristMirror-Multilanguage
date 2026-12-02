# WristMirror — Türkçe & English Localization

[English README](README.en.md) · [Orijinal proje / Upstream](https://github.com/Escosis/WristMirror)

WristMirror 1.2.1 için bağımsız Türkçe ve İngilizce yerelleştirme önizlemesi. Bu çalışma orijinal geliştiricinin resmî yayını değildir.

## Dil kaynakları

| Dil | Metin kataloğu | Android XML kaynakları |
| --- | --- | --- |
| Türkçe | [266 çeviri](translations.tsv) | [values-tr](app/src/main/res/values-tr/) |
| English | [110 çeviri](localization/en/translations.tsv) | [values-en](app/src/main/res/values-en/) |

## Firmware 6.1 uyumluluk notu

Firmware 6.1 ve sonraki sürümlerde doğrudan HWT yükleme davranışı cihaz ve yazılım sürümüne göre değişebilir. Proje sahibinin bildirimine göre mevcut kadranın değiştirilmesine ilişkin işlev kendi testinde başarılı olmuştur. Bu sonuç bağımsız olarak doğrulanmamıştır; tüm 6.1 veya daha yeni firmware sürümlerinde geçerli bir çözüm garantisi değildir. Aktarımın tamamlanması, saatin kadranı kabul ettiğinin kanıtı değildir. Yalnızca kullanım yetkiniz bulunan içerikleri kullanın ve cihazın desteklediği kurulum koşullarına uyun.

## Durum

Bu depo **çeviri önizlemesidir**. Tam derlenebilir Android kaynak projesi veya APK içermez. XML kaynakları tek başına tüm arayüzü yerelleştirmez. İlk kullanım açıklaması ve bazı çalışma zamanı metinleri eksiktir. Derleme ve cihaz testi yapılmamıştır. Uygulama protokolü, imza veya yetkilendirme mekanizmaları değiştirilmemiştir.

## Lisans

Orijinal proje Escosis/WristMirror, Apache-2.0 lisansı altında yayımlanmıştır. [LICENSE](LICENSE) ve [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) korunmaktadır. Yerelleştirme katkıları da Apache-2.0 lisansı altında sunulur.

## Uygulama içi dil seçimi

[EN/TR dil seçimi önizlemesi](localization/multilingual/) — İngilizceleştirilmiş 1.2.1 kaynaklarına uygulanabilir arayüz yaması; 86 Türkçe metin, kalıcı dil tercihi ve işlem sırasında dil değişikliği engeli. Tam uygulama derlemesi ve cihaz testi henüz yapılmadı.
