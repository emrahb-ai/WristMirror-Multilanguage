package io.github.escosis.hwtfaceswap.ui

import io.github.escosis.hwtfaceswap.IntroductionContent

// Localized first-run information. The existing acknowledgement and action guards are unchanged.
internal fun localizedIntroductionSections() =
    introductionMarkdown[LanguagePreference.current]?.let { IntroductionContent.parse(it) } ?: IntroductionContent.sections

private val introductionMarkdown = mapOf(
    AppLanguage.TURKISH to """
        ### Proje hakkında
        - WristMirror, Huawei kadranlarını yönetmek ve üçüncü taraf HWT kadranlarını kurmak için bir Android uygulamasıdır. **Doğrudan kurulum** ve **mevcut kadranı değiştirme** seçenekleri sunar (ikincisi doğrudan kurulumun başarısız olduğu daha yeni HarmonyOS sürümlerini destekler). Uyumlu kadran protokollerini kullanan WATCH, GT, FIT, BAND ve diğer cihazları destekler.
        - 1.2.1 sürümü bazı Huawei saatlerinde bağlantı ve kadran listesi uyumluluğunu iyileştirmiştir. Tanınan genişletilmiş ID'li kadranlar mevcut Uygula işlemiyle seçilebilir.
        ### Kullanım önerileri
        - Aynı bağlantı kanalının eş zamanlı kullanımını önlemek için öncelikle **Huawei Health'ten çıkın ve arka plan işlemini kapatın**.
        - Yerleşik **Huawei ID'yi al** özelliğini kullanmanız önerilir. Yanlış bilgiler saatin verileri silmenizi istemesine neden olabilir. Bu isteği onaylamayın; iptal edip yapılandırmayı kontrol edin.
        - Değiştirme işlemi **orijinal kadranın üzerine yazar**. Huawei Health'ten ücretsiz bir kadran indirin (tercihen Kadran Mağazası yerine Resmî Ücretsiz Kadranlar bölümünden) veya artık kullanmadığınız bir kadranı seçin. Orijinali Huawei Health'ten yeniden indirerek geri yükleyebilirsiniz.
        - WATCH serisinin tam işlevli modu doğrudan kurulum için XML veya uyumlu biçimi kullanır ve değiştirmeyi desteklemez. WATCH güç tasarrufu modu ve GT/FIT serileri BIN kaynaklarını kullanır; 6.0.0.32 öncesi firmware'de doğrudan kurulum geçerlidir, daha yeni firmware'de değiştirme denenebilir.
        - WATCH serisinde mod değiştirdikten sonra bağlantı başarısız olursa bağlantıyı kesin ve **Protokol eşleştirmesini yenile** seçeneğini kullanın.
    """.trimIndent(),
    AppLanguage.GERMAN to """
        ### Über das Projekt
        - WristMirror ist eine Android-App zur Verwaltung von Huawei-Zifferblättern und zur Installation von HWT-Zifferblättern anderer Anbieter. Sie bietet **direkte Installation** und **Ersetzen vorhandener Zifferblätter** (Letzteres unterstützt neuere HarmonyOS-Versionen, bei denen die direkte Installation fehlschlägt). Unterstützt werden WATCH, GT, FIT, BAND und andere Geräte mit kompatiblen Zifferblattprotokollen.
        - Version 1.2.1 verbessert die Verbindungs- und Zifferblattlistenkompatibilität einiger Huawei-Uhren. Erkannte Zifferblätter mit erweiterter ID lassen sich über die vorhandene Aktion Anwenden auswählen.
        ### Nutzungsempfehlungen
        - **Beenden Sie Huawei Health und dessen Hintergrundprozess** vor der Nutzung, um eine gleichzeitige Nutzung des Verbindungskanals zu vermeiden.
        - Die integrierte Funktion **Huawei ID abrufen** wird empfohlen. Falsche Angaben können dazu führen, dass die Uhr zum Löschen von Daten auffordert. Bestätigen Sie diese Aufforderung nicht; brechen Sie ab und prüfen Sie die Konfiguration.
        - Beim Ersetzen wird **das ursprüngliche Zifferblatt überschrieben**. Laden Sie ein kostenloses Zifferblatt in Huawei Health herunter (vorzugsweise aus den offiziellen kostenlosen Zifferblättern statt dem Zifferblattmarkt) oder wählen Sie ein nicht mehr verwendetes Zifferblatt. Das Original lässt sich durch erneutes Herunterladen in Huawei Health wiederherstellen.
        - Der Vollfunktionsmodus der WATCH-Serie verwendet XML oder kompatibles Format für die direkte Installation und unterstützt kein Ersetzen. Der Energiesparmodus der WATCH-Serie und GT/FIT verwenden BIN-Ressourcen; direkte Installation gilt für Firmware vor 6.0.0.32, bei neuerer Firmware kann Ersetzen versucht werden.
        - Schlägt die Verbindung nach einem Moduswechsel bei WATCH fehl, trennen Sie die Verbindung und verwenden Sie **Protokoll neu koppeln**.
    """.trimIndent(),
    AppLanguage.FRENCH to """
        ### À propos du projet
        - WristMirror est une application Android de gestion des cadrans Huawei et d'installation de cadrans HWT tiers. Elle propose **l'installation directe** et **le remplacement de cadrans existants** (ce dernier prend en charge les versions plus récentes de HarmonyOS où l'installation directe échoue). Elle prend en charge WATCH, GT, FIT, BAND et les autres appareils utilisant des protocoles de cadran compatibles.
        - La version 1.2.1 améliore la compatibilité de la connexion et des listes de cadrans sur certaines montres Huawei. Les cadrans reconnus à identifiant étendu peuvent désormais être sélectionnés via l'action Appliquer existante.
        ### Recommandations d'utilisation
        - Avant utilisation, **quittez Huawei Health et fermez son processus en arrière-plan** afin d'éviter une utilisation simultanée du canal de connexion.
        - La fonction intégrée **Obtenir l'identifiant Huawei** est recommandée. Des informations incorrectes peuvent amener la montre à demander l'effacement des données. Ne confirmez pas cette demande ; annulez-la et vérifiez la configuration.
        - Le remplacement **écrase le cadran d'origine**. Téléchargez un cadran gratuit dans Huawei Health (de préférence dans les cadrans gratuits officiels plutôt que dans le marché des cadrans), ou choisissez un cadran que vous n'utilisez plus. Vous pouvez restaurer l'original en le téléchargeant à nouveau dans Huawei Health.
        - Le mode toutes fonctions de WATCH utilise XML ou le format compatible pour l'installation directe et ne prend pas en charge le remplacement. Le mode économie d'énergie de WATCH et les séries GT/FIT utilisent les ressources BIN ; l'installation directe concerne les micrologiciels antérieurs à 6.0.0.32, et le remplacement peut être tenté sur les versions ultérieures.
        - Si la connexion échoue après un changement de mode WATCH, déconnectez la montre et utilisez **Réassocier le protocole**.
    """.trimIndent(),
    AppLanguage.SPANISH to """
        ### Acerca del proyecto
        - WristMirror es una aplicación Android para gestionar esferas de Huawei e instalar esferas HWT de terceros. Ofrece **instalación directa** y **reemplazo de esferas existentes** (este último admite versiones más recientes de HarmonyOS en las que falla la instalación directa). Admite WATCH, GT, FIT, BAND y otros dispositivos que utilizan protocolos de esferas compatibles.
        - La versión 1.2.1 mejora la compatibilidad de conexión y de listas de esferas en algunos relojes Huawei. Las esferas reconocidas con ID extendido pueden seleccionarse mediante la acción Aplicar existente.
        ### Recomendaciones de uso
        - Antes de usarla, **salga de Huawei Health y cierre su proceso en segundo plano** para evitar el uso simultáneo del canal de conexión.
        - Se recomienda la función integrada **Obtener Huawei ID**. Los datos incorrectos pueden hacer que el reloj solicite borrar datos. No confirme esa solicitud; cancélela y compruebe la configuración.
        - El reemplazo **sobrescribe la esfera original**. Descargue una esfera gratuita en Huawei Health (preferiblemente de las esferas gratuitas oficiales en lugar del mercado de esferas) o seleccione una que ya no utilice. Puede restaurar la original descargándola de nuevo en Huawei Health.
        - El modo de funciones completas de WATCH utiliza XML o formato compatible para la instalación directa y no admite el reemplazo. El modo de ahorro de energía de WATCH y las series GT/FIT utilizan recursos BIN; la instalación directa se aplica a firmware anterior a 6.0.0.32 y puede intentarse el reemplazo en versiones posteriores.
        - Si la conexión falla tras cambiar de modo en WATCH, desconecte el reloj y use **Volver a vincular el protocolo**.
    """.trimIndent(),
    AppLanguage.ITALIAN to """
        ### Informazioni sul progetto
        - WristMirror è un'app Android per gestire i quadranti Huawei e installare quadranti HWT di terze parti. Offre **installazione diretta** e **sostituzione dei quadranti esistenti** (quest'ultima supporta le versioni più recenti di HarmonyOS in cui l'installazione diretta non riesce). Supporta WATCH, GT, FIT, BAND e altri dispositivi con protocolli dei quadranti compatibili.
        - La versione 1.2.1 migliora la compatibilità della connessione e dell'elenco dei quadranti su alcuni orologi Huawei. I quadranti riconosciuti con ID esteso possono essere selezionati tramite l'azione Applica esistente.
        ### Consigli per l'uso
        - Prima dell'uso, **esci da Huawei Health e chiudi il relativo processo in background** per evitare l'uso simultaneo del canale di connessione.
        - Si consiglia la funzione integrata **Ottieni Huawei ID**. Dati errati possono indurre l'orologio a chiedere di cancellare i dati. Non confermare la richiesta; annullala e verifica la configurazione.
        - La sostituzione **sovrascrive il quadrante originale**. Scarica un quadrante gratuito in Huawei Health (preferibilmente dai quadranti gratuiti ufficiali anziché dal mercato) o selezionane uno che non usi più. Puoi ripristinare l'originale scaricandolo nuovamente in Huawei Health.
        - La modalità completa della serie WATCH usa XML o il formato compatibile per l'installazione diretta e non supporta la sostituzione. La modalità risparmio energetico WATCH e le serie GT/FIT usano risorse BIN; l'installazione diretta vale per firmware precedenti alla 6.0.0.32, mentre sui firmware più recenti si può tentare la sostituzione.
        - Se la connessione non riesce dopo aver cambiato modalità WATCH, disconnetti e usa **Riassocia protocollo**.
    """.trimIndent(),
    AppLanguage.PORTUGUESE to """
        ### Sobre o projeto
        - WristMirror é uma aplicação Android para gerir mostradores Huawei e instalar mostradores HWT de terceiros. Oferece **instalação direta** e **substituição de mostradores existentes** (esta última suporta versões mais recentes do HarmonyOS em que a instalação direta falha). Suporta WATCH, GT, FIT, BAND e outros dispositivos com protocolos de mostradores compatíveis.
        - A versão 1.2.1 melhora a compatibilidade da ligação e da lista de mostradores em alguns relógios Huawei. Os mostradores reconhecidos com ID alargado podem ser selecionados através da ação Aplicar existente.
        ### Recomendações de utilização
        - Antes de utilizar, **saia do Huawei Health e encerre o processo em segundo plano** para evitar a utilização simultânea do canal de ligação.
        - Recomenda-se a função integrada **Obter Huawei ID**. Dados incorretos podem levar o relógio a pedir a eliminação de dados. Não confirme esse pedido; cancele e verifique a configuração.
        - A substituição **sobrescreve o mostrador original**. Descarregue um mostrador gratuito no Huawei Health (preferencialmente nos mostradores gratuitos oficiais em vez do mercado de mostradores) ou selecione um que já não utilize. Pode restaurar o original descarregando-o novamente no Huawei Health.
        - O modo de funções completas da série WATCH usa XML ou formato compatível para instalação direta e não suporta substituição. O modo de poupança de energia WATCH e as séries GT/FIT usam recursos BIN; a instalação direta aplica-se a firmware anterior a 6.0.0.32 e pode tentar-se a substituição em versões posteriores.
        - Se a ligação falhar após mudar de modo na série WATCH, desligue e utilize **Voltar a associar protocolo**.
    """.trimIndent(),
    AppLanguage.RUSSIAN to """
        ### О проекте
        - WristMirror — приложение Android для управления циферблатами Huawei и установки сторонних HWT-циферблатов. Оно предлагает **прямую установку** и **замену существующих циферблатов** (замена поддерживает более новые версии HarmonyOS, где прямая установка не удаётся). Поддерживаются WATCH, GT, FIT, BAND и другие устройства с совместимыми протоколами циферблатов.
        - Версия 1.2.1 улучшила совместимость подключения и списка циферблатов для некоторых часов Huawei. Распознанные циферблаты с расширенным ID можно выбрать существующим действием «Применить».
        ### Рекомендации по использованию
        - Перед использованием **выйдите из Huawei Health и завершите фоновый процесс**, чтобы не использовать канал подключения одновременно.
        - Рекомендуется встроенная функция **Получить Huawei ID**. Неверные данные могут вызвать запрос часов на удаление данных. Не подтверждайте его; отмените и проверьте настройки.
        - Замена **перезаписывает исходный циферблат**. Загрузите бесплатный циферблат в Huawei Health (предпочтительно из официальных бесплатных циферблатов, а не из магазина) или выберите неиспользуемый. Исходный можно восстановить повторной загрузкой в Huawei Health.
        - Полнофункциональный режим WATCH использует XML или совместимый формат для прямой установки и не поддерживает замену. Энергосберегающий режим WATCH и серии GT/FIT используют ресурсы BIN; прямая установка относится к прошивкам до 6.0.0.32, на более новых можно попробовать замену.
        - Если после смены режима WATCH подключение не удаётся, отключите часы и используйте **Повторно привязать протокол**.
    """.trimIndent(),
    AppLanguage.CHINESE to """
        ### 关于项目
        - WristMirror 是用于管理华为手表表盘和安装第三方 HWT 表盘的 Android 应用。提供**直接安装**和**替换已有表盘**功能（后者支持无法直接安装的较新 HarmonyOS 版本）。支持 WATCH、GT、FIT、BAND 以及使用兼容表盘协议的其他设备。
        - 1.2.1 版本改善了部分华为手表的连接和表盘列表兼容性。已识别的扩展 ID 表盘可通过现有的启用操作选择。
        ### 使用建议
        - 使用前请**退出华为运动健康并关闭其后台进程**，避免同时占用连接通道。
        - 建议使用内置的**获取华为 ID**功能。信息错误可能导致手表要求清除数据。请勿确认此提示，应取消并检查配置。
        - 替换操作会**覆盖原表盘**。请在华为运动健康中下载免费表盘（优先选择官方免费表盘，而不是表盘市场中的其他表盘），或选择不再使用的表盘。可在华为运动健康中重新下载以恢复原表盘。
        - WATCH 系列全能模式使用 XML 或兼容格式直装，不支持替换。WATCH 省电模式及 GT/FIT 系列使用 BIN 资源；直装适用于 6.0.0.32 之前的固件，较新固件可尝试替换。
        - WATCH 系列切换模式后若连接失败，请断开连接并使用**重新绑定协议**。
    """.trimIndent(),
)
