package io.github.escosis.hwtfaceswap.ui

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.escosis.hwtfaceswap.AppUiState

internal enum class AppLanguage(val code: String, val displayName: String) {
    ENGLISH("en", "English"), TURKISH("tr", "Türkçe"),
    GERMAN("de", "Deutsch"), FRENCH("fr", "Français"), SPANISH("es", "Español"),
    ITALIAN("it", "Italiano"), PORTUGUESE("pt", "Português"), RUSSIAN("ru", "Русский"), CHINESE("zh-CN", "简体中文"),
    POLISH("pl", "Polski"), DUTCH("nl", "Nederlands"), JAPANESE("ja", "日本語"),
    KOREAN("ko", "한국어"), ARABIC("ar", "العربية"), INDONESIAN("id", "Bahasa Indonesia"), VIETNAMESE("vi", "Tiếng Việt");

    companion object {
        fun fromCode(code: String?): AppLanguage = entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

/** UI preference only. No activity recreation, connection or transport changes. */
internal object LanguagePreference {
    private const val FILE = "wristmirror_display_language"
    private const val KEY = "language"
    var current by mutableStateOf(AppLanguage.ENGLISH)
        private set

    fun initialize(context: Context) {
        val stored = context.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY, null)
        val systemLocale = java.util.Locale.getDefault()
        val systemLanguage = when (systemLocale.language) {
            "zh" -> "zh-CN"
            "in" -> "id"
            else -> systemLocale.language
        }
        current = AppLanguage.fromCode(stored ?: systemLanguage)
    }

    fun save(context: Context, language: AppLanguage): Boolean {
        if (language == current) return true
        val saved = context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY, language.code).commit()
        if (saved) current = language
        return saved
    }
}

internal fun canChangeLanguage(state: AppUiState): Boolean =
    !state.introductionPending && !state.operation.active && state.operationDialog == null &&
        !state.connecting && !state.scanning && !state.unpairing && !state.unpairWorking &&
        !state.listRefreshing && !state.pickingHwt && !state.needsPin && state.prompt == null

/** Presentation strings only. Never use for resource IDs, protocol state or input data. */
internal fun uiLabel(english: String): String =
    extraUiLabel(english) ?: if (LanguagePreference.current == AppLanguage.TURKISH) turkishLabels[english] ?: english
    else additionalLabel(english) ?: english

private val turkishLabels = mapOf(
    "A device is awaiting unpairing verification. Complete the check below first." to "Bir cihazın eşleştirme kaldırma doğrulaması bekleniyor. Önce aşağıdaki kontrolü tamamlayın.",
    "About" to "Hakkında",
    "Add device" to "Cihaz ekle",
    "All watch faces" to "Tüm kadranlar",
    "App language" to "Uygulama dili",
    "App version" to "Uygulama sürümü",
    "Auto-connect on startup" to "Açılışta otomatik bağlan",
    "Automatically check for updates" to "Güncellemeleri otomatik denetle",
    "Available memory" to "Kalan depolama alanı",
    "Back" to "Geri",
    "Battery" to "Pil seviyesi",
    "Bluetooth address (MAC)" to "Bluetooth adresi (MAC)",
    "Cancel connection" to "Bağlantıyı iptal et",
    "Cancel unpairing" to "Eşleştirmeyi kaldırmayı iptal et",
    "Check again" to "Tekrar kontrol et",
    "Check for new versions on startup" to "Açılışta yeni sürümleri denetle",
    "Check for updates" to "Güncellemeleri denetle",
    "Choose app appearance" to "Uygulama görünümünü seçin",
    "Choose your preferred language" to "Uygulamanın dilini seçin",
    "Clear diagnostic records for this session" to "Bu oturumun tanılama kayıtlarını temizle",
    "Clear logs" to "Günlükleri temizle",
    "Close" to "Kapat",
    "Configure Huawei ID" to "Huawei ID'yi yapılandır",
    "Connect to the last successfully connected watch on startup" to "Açılışta son bağlanılan saate bağlan",
    "Connect watch" to "Saati bağla",
    "Connect your watch on the Devices page first." to "Önce Cihazlar sayfasından saati bağlayın.",
    "Connected" to "Bağlı",
    "Connecting" to "Bağlanıyor",
    "Copied" to "Kopyalandı",
    "Copy failed. Try again." to "Kopyalanamadı. Tekrar deneyin.",
    "Current version" to "Mevcut sürüm",
    "Dark" to "Koyu",
    "Device actions" to "Cihaz işlemleri",
    "Devices" to "Cihazlar",
    "Diagnostic logs" to "İşlem günlükleri",
    "Disconnect" to "Bağlantıyı kes",
    "Disconnected" to "Bağlı değil",
    "Export diagnostic records using the system file picker" to "Tanılama kayıtlarını sistem dosya seçicisiyle dışa aktar",
    "Export logs" to "Günlükleri dışa aktar",
    "Firmware version" to "Donanım yazılımı sürümü",
    "Get Huawei ID" to "Huawei ID'yi al",
    "Home" to "Ana sayfa",
    "Huawei ID for this device" to "Bu cihazın Huawei ID'si",
    "I understand" to "Anladım",
    "Important information" to "Önemli bilgilendirme",
    "In use" to "Kullanımda",
    "Language changes are unavailable during an operation." to "İşlem sürerken dil değiştirilemez.",
    "Later" to "Daha sonra",
    "Light" to "Açık",
    "Log entries" to "Günlük kayıtları",
    "Manage watch faces" to "Kadranları yönet",
    "Model code" to "Model kodu",
    "New version available" to "Yeni sürüm bulundu",
    "No logs yet. Connect a device or perform an operation to generate logs." to "Henüz günlük kaydı yok. Cihaza bağlandığınızda veya işlem yaptığınızda kayıt oluşturulur.",
    "No watch faces retrieved yet" to "Henüz kadran okunmadı",
    "Open release page" to "Sürümler sayfasını aç",
    "Project repository" to "Proje deposu",
    "Protocol rebinding is recommended after switching modes on WATCH series devices." to "WATCH serisinde mod değiştirildikten sonra protokol eşleştirmesinin yenilenmesi önerilir.",
    "Rebind protocol" to "Protokol eşleştirmesini yenile",
    "Reconnect the watch and refresh the list." to "Saati yeniden bağlayıp listeyi yenileyin.",
    "Retrieved watch faces" to "Okunan kadranlar",
    "Retrieving watch faces" to "Kadranlar okunuyor",
    "Save ID" to "ID'yi kaydet",
    "Saved devices" to "Geçmiş cihazlar",
    "Search for nearby watches" to "Yakındaki saatleri ara",
    "Select an HWT file to try direct installation." to "Doğrudan kurulumu denemek için HWT dosyası seçin.",
    "Serial number" to "Seri numarası",
    "Settings" to "Ayarlar",
    "Submit pairing code" to "Eşleştirme kodunu gönder",
    "System Bluetooth settings" to "Sistem Bluetooth ayarları",
    "System default" to "Sistem varsayılanı",
    "Tap Refresh and wait for the watch face list." to "Yenile'ye dokunun ve listeyi bekleyin.",
    "The watch returned an empty list" to "Saat boş bir liste döndürdü",
    "Theme" to "Tema",
    "Unable to open link" to "Bağlantı açılamadı",
    "Unable to save language. Try again." to "Dil tercihi kaydedilemedi. Tekrar deneyin.",
    "Unknown" to "Bilinmiyor",
    "Unknown version" to "Sürüm bilinmiyor",
    "Unpair" to "Eşleştirmeyi kaldır",
    "Visit the release page to view changes and download the APK." to "Güncellemeleri görmek ve APK indirmek için sürümler sayfasını açın.",
    "Waiting for the watch face list." to "Kadran listesi bekleniyor.",
    "Watch face list" to "Kadran listesi",
    "Watch face resolution" to "Kadran çözünürlüğü",
    "Watch faces" to "Kadranlar",
    "Watch requests a pairing code" to "Saat eşleştirme kodu istiyor",
    "WristMirror app icon" to "WristMirror uygulama simgesi",
)
