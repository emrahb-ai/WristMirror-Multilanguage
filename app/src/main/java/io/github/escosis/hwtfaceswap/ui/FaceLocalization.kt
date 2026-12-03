package io.github.escosis.hwtfaceswap.ui

import io.github.escosis.hwtfaceswap.protocol.PayloadKinds

// Presentation only. Never change watch-face IDs, file names, payload kinds or action policy.
internal fun faceLabel(english: String): String =
    if (LanguagePreference.current == AppLanguage.TURKISH) faceLabels[english] ?: uiLabel(english) else uiLabel(english)

private val faceLabels = mapOf(
    "HWT file:" to "HWT dosyası:",
    "HWT file: " to "HWT dosyası: ",
    "HWT file: Not selected" to "HWT dosyası: Seçilmedi",
    "File information" to "Dosya bilgileri",
    "Watch face information" to "Kadran bilgileri",
    "Name" to "Ad",
    "Format" to "Biçim",
    "Size" to "Boyut",
    "Version" to "Sürüm",
    "Screen" to "Ekran",
    "Type" to "Tür",
    "Diagnostics" to "Tanılama",
    "Not available" to "Mevcut değil",
    "Not provided" to "Belirtilmedi",
    "Not provided by watch" to "Saat tarafından belirtilmedi",
    "Select HWT" to "HWT seç",
    "Clear import cache" to "İçe aktarma önbelleğini temizle",
    "Refreshing" to "Yenileniyor",
    "Refreshing list" to "Liste yenileniyor",
    "Refresh list" to "Listeyi yenile",
    "Try direct installation" to "Doğrudan kurulumu dene",
    "Photo watch face" to "Fotoğraf kadranı",
    "Video watch face" to "Video kadranı",
    "Fun stickers" to "Eğlenceli çıkartmalar",
    "Kaleidoscope watch face" to "Kaleydoskop kadranı",
    "Wearable watch face" to "Giyilebilir kadran",
    "Type unconfirmed" to "Tür doğrulanmadı",
    "Replace" to "Değiştir",
    "Apply" to "Uygula",
    "Enable" to "Uygula",
    "Delete" to "Sil",
    "Collapse" to "Daralt",
    "Expand" to "Genişlet",
    "Expand arrow" to "Genişletme oku",
    "Refreshing watch face list. Please wait." to "Kadran listesi yenileniyor. Lütfen bekleyin.",
    "HWT does not provide a usable preview" to "HWT dosyasında kullanılabilir önizleme yok",
    "HWT does not provide a usable preview image" to "HWT dosyasında kullanılabilir önizleme yok",
    "Loading preview" to "Önizleme yükleniyor",
    "Preview unavailable" to "Önizleme kullanılamıyor",
    "Selected HWT preview" to "Seçilen HWT önizlemesi",
    "Compatible format" to "Uyumlu biçim",
    "BIN format" to "BIN biçimi",
    "XML format" to "XML biçimi",
    "No usable watch face format recognized" to "Kullanılabilir kadran biçimi tanınmadı",
)

internal fun faceFormat(kinds: List<String>): String {
    if (LanguagePreference.current == AppLanguage.ENGLISH) return PayloadKinds.displayFormat(kinds)
    val bin = PayloadKinds.BIN in kinds
    val xml = PayloadKinds.CONTAINER in kinds || PayloadKinds.STRIPPED in kinds
    if (LanguagePreference.current != AppLanguage.TURKISH) return faceLabel(when {
        bin && xml -> "Compatible format"
        bin -> "BIN format"
        xml -> "XML format"
        else -> "No usable watch face format recognized"
    })
    return when {
        bin && xml -> "Uyumlu biçim"
        bin -> "BIN biçimi"
        xml -> "XML biçimi"
        else -> "Kullanılabilir kadran biçimi tanınmadı"
    }
}

internal fun faceFormatNote(kinds: List<String>): String {
    if (LanguagePreference.current == AppLanguage.ENGLISH) return PayloadKinds.formatNote(kinds)
    val bin = PayloadKinds.BIN in kinds
    val xml = PayloadKinds.CONTAINER in kinds || PayloadKinds.STRIPPED in kinds
    if (LanguagePreference.current != AppLanguage.TURKISH) return additionalLabel(when {
        bin && xml -> "format.note.compatible"
        bin -> "format.note.bin"
        xml -> "format.note.xml"
        else -> "format.note.unknown"
    }) ?: PayloadKinds.formatNote(kinds)
    return when {
        bin && xml -> "Uyumlu biçim, WATCH serisinin tam işlevli modunda doğrudan kurulumu (değiştirme değil); güç tasarrufu modunda ve GT/FIT serilerinde ise doğrudan kurulumu (6.0.0.32 öncesi) ve değiştirmeyi destekler."
        bin -> "BIN biçimi yalnızca WATCH serisinin güç tasarrufu modunda ve GT/FIT serilerinde doğrudan kurulumu (6.0.0.32 öncesi) ve değiştirmeyi destekler. WATCH serisinin tam işlevli modunu desteklemez."
        xml -> "XML biçimi yalnızca WATCH serisinin tam işlevli modunda doğrudan kurulumu destekler. Değiştirme, diğer seriler ve diğer modlar desteklenmez."
        else -> "Kullanılabilir kadran biçimi tanınmadı."
    }
}
