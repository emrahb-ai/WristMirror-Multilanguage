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
    AppLanguage.POLISH to """
        ### O projekcie
        - WristMirror to aplikacja Android do zarządzania tarczami Huawei i instalowania tarcz HWT innych twórców. Oferuje **instalację bezpośrednią** i **zastępowanie istniejących tarcz** (ta druga funkcja obsługuje nowsze wersje HarmonyOS, w których instalacja bezpośrednia zawodzi). Obsługuje WATCH, GT, FIT, BAND i inne urządzenia korzystające ze zgodnych protokołów tarcz.
        - Wersja 1.2.1 poprawia zgodność połączeń i list tarcz na niektórych zegarkach Huawei. Rozpoznane tarcze z rozszerzonym ID można wybierać za pomocą istniejącej akcji Zastosuj.
        ### Zalecenia dotyczące użytkowania
        - Przed użyciem **zamknij Huawei Health i zakończ jego proces w tle**, aby uniknąć jednoczesnego korzystania z kanału połączenia.
        - Zalecana jest wbudowana funkcja **Pobierz Huawei ID**. Nieprawidłowe dane mogą spowodować, że zegarek zażąda usunięcia danych. Nie potwierdzaj tego żądania; anuluj je i sprawdź konfigurację.
        - Zastępowanie **nadpisuje oryginalną tarczę**. Pobierz bezpłatną tarczę w Huawei Health (najlepiej z oficjalnych bezpłatnych tarcz zamiast sklepu z tarczami) lub wybierz tarczę, której już nie używasz. Oryginał można przywrócić, pobierając go ponownie w Huawei Health.
        - Tryb pełnej funkcjonalności WATCH korzysta z XML lub formatu zgodnego do instalacji bezpośredniej i nie obsługuje zastępowania. Tryb oszczędzania energii WATCH i serie GT/FIT używają zasobów BIN; instalacja bezpośrednia dotyczy oprogramowania sprzed 6.0.0.32, a w nowszych wersjach można spróbować zastępowania.
        - Jeśli po zmianie trybu WATCH połączenie się nie powiedzie, rozłącz urządzenie i użyj funkcji **Powiąż protokół ponownie**.
    """.trimIndent(),
    AppLanguage.DUTCH to """
        ### Over het project
        - WristMirror is een Android-app voor het beheren van Huawei-wijzerplaten en het installeren van HWT-wijzerplaten van derden. De app biedt **directe installatie** en **vervanging van bestaande wijzerplaten** (die laatste ondersteunt nieuwere HarmonyOS-versies waarop directe installatie mislukt). De app ondersteunt WATCH, GT, FIT, BAND en andere apparaten met compatibele wijzerplaatprotocollen.
        - Versie 1.2.1 verbetert de compatibiliteit van verbindingen en wijzerplatenlijsten op sommige Huawei-horloges. Herkende wijzerplaten met uitgebreide ID kunnen met de bestaande actie Toepassen worden geselecteerd.
        ### Gebruiksaanbevelingen
        - **Sluit Huawei Health en het achtergrondproces ervan af** voordat je de app gebruikt, om gelijktijdig gebruik van het verbindingskanaal te voorkomen.
        - De ingebouwde functie **Huawei ID ophalen** wordt aanbevolen. Onjuiste gegevens kunnen ertoe leiden dat het horloge vraagt om gegevens te wissen. Bevestig die vraag niet; annuleer en controleer de configuratie.
        - Vervanging **overschrijft de oorspronkelijke wijzerplaat**. Download een gratis wijzerplaat in Huawei Health (bij voorkeur uit de officiële gratis wijzerplaten in plaats van de wijzerplaatmarkt) of selecteer een wijzerplaat die je niet meer gebruikt. Je kunt het origineel herstellen door het opnieuw te downloaden in Huawei Health.
        - De volledig functionele WATCH-modus gebruikt XML of het compatibele formaat voor directe installatie en ondersteunt geen vervanging. De energiebesparende WATCH-modus en GT/FIT gebruiken BIN-bronnen; directe installatie geldt voor firmware vóór 6.0.0.32, en bij nieuwere firmware kan vervanging worden geprobeerd.
        - Als de verbinding mislukt na het wisselen van WATCH-modus, verbreek dan de verbinding en gebruik **Protocol opnieuw koppelen**.
    """.trimIndent(),
    AppLanguage.JAPANESE to """
        ### プロジェクトについて
        - WristMirror は Huawei の文字盤管理とサードパーティー製 HWT 文字盤のインストールを行う Android アプリです。**直接インストール**と**既存の文字盤の置換**を提供します（後者は直接インストールに失敗する新しい HarmonyOS バージョンに対応します）。互換性のある文字盤プロトコルを使用する WATCH、GT、FIT、BAND などのデバイスに対応します。
        - バージョン 1.2.1 では一部の Huawei ウォッチで接続と文字盤一覧の互換性が向上しました。認識された拡張 ID 付き文字盤は既存の「適用」操作で選択できます。
        ### 使用上の推奨事項
        - 接続チャネルの同時使用を避けるため、使用前に**Huawei Health を終了し、バックグラウンドプロセスを停止してください**。
        - 内蔵の**Huawei ID を取得**機能を推奨します。誤った情報によりウォッチがデータ消去を要求することがあります。この要求は承認せず、キャンセルして設定を確認してください。
        - 置換は**元の文字盤を上書きします**。Huawei Health で無料文字盤をダウンロードするか（文字盤マーケットより公式無料文字盤を推奨）、使わなくなった文字盤を選択してください。元の文字盤は Huawei Health から再ダウンロードして復元できます。
        - WATCH シリーズのフル機能モードは直接インストールに XML または互換形式を使用し、置換には対応しません。WATCH の省電力モードと GT/FIT シリーズは BIN リソースを使用します。直接インストールは 6.0.0.32 より前のファームウェアが対象で、新しいファームウェアでは置換を試すことができます。
        - WATCH のモード切り替え後に接続できない場合は切断し、**プロトコルを再バインド**を使用してください。
    """.trimIndent(),
    AppLanguage.KOREAN to """
        ### 프로젝트 소개
        - WristMirror는 Huawei 워치 페이스를 관리하고 타사 HWT 워치 페이스를 설치하는 Android 앱입니다. **직접 설치**와 **기존 워치 페이스 교체**를 제공합니다(교체는 직접 설치가 실패하는 최신 HarmonyOS 버전을 지원합니다). 호환되는 워치 페이스 프로토콜을 사용하는 WATCH, GT, FIT, BAND 및 기타 기기를 지원합니다.
        - 1.2.1 버전은 일부 Huawei 시계의 연결 및 워치 페이스 목록 호환성을 개선했습니다. 인식된 확장 ID 워치 페이스는 기존 적용 작업으로 선택할 수 있습니다.
        ### 사용 권장 사항
        - 연결 채널을 동시에 사용하지 않도록 사용하기 전에 **Huawei Health를 종료하고 백그라운드 프로세스를 닫으세요**.
        - 내장된 **Huawei ID 가져오기** 기능을 권장합니다. 잘못된 정보로 인해 시계가 데이터 삭제를 요청할 수 있습니다. 이 요청을 승인하지 말고 취소한 후 설정을 확인하세요.
        - 교체는 **원래 워치 페이스를 덮어씁니다**. Huawei Health에서 무료 워치 페이스를 다운로드하거나(워치 페이스 마켓보다 공식 무료 워치 페이스 권장) 더 이상 사용하지 않는 워치 페이스를 선택하세요. Huawei Health에서 다시 다운로드하여 원본을 복원할 수 있습니다.
        - WATCH 시리즈의 전체 기능 모드는 직접 설치에 XML 또는 호환 형식을 사용하며 교체를 지원하지 않습니다. WATCH 절전 모드 및 GT/FIT 시리즈는 BIN 리소스를 사용합니다. 직접 설치는 6.0.0.32 이전 펌웨어에 해당하며 최신 펌웨어에서는 교체를 시도할 수 있습니다.
        - WATCH 모드 전환 후 연결이 실패하면 연결을 해제하고 **프로토콜 다시 연결**을 사용하세요.
    """.trimIndent(),
    AppLanguage.ARABIC to """
        ### حول المشروع
        - WristMirror تطبيق Android لإدارة واجهات ساعات Huawei وتثبيت واجهات HWT من جهات خارجية. يتيح **التثبيت المباشر** و**استبدال الواجهات الموجودة** (يدعم الخيار الثاني إصدارات HarmonyOS الأحدث التي يفشل فيها التثبيت المباشر). يدعم WATCH وGT وFIT وBAND والأجهزة الأخرى التي تستخدم بروتوكولات واجهات متوافقة.
        - يحسّن الإصدار 1.2.1 توافق الاتصال وقوائم واجهات الساعة في بعض ساعات Huawei. يمكن اختيار الواجهات ذات المعرّف الموسّع التي تم التعرف عليها باستخدام إجراء التطبيق الحالي.
        ### توصيات الاستخدام
        - قبل الاستخدام، **أغلق Huawei Health وأنهِ عمليته في الخلفية** لتجنب الاستخدام المتزامن لقناة الاتصال.
        - يُوصى باستخدام ميزة **الحصول على Huawei ID** المدمجة. قد تؤدي المعلومات غير الصحيحة إلى مطالبة الساعة بمسح البيانات. لا تؤكد هذه المطالبة؛ ألغها وتحقق من الإعدادات.
        - الاستبدال **يكتب فوق واجهة الساعة الأصلية**. نزّل واجهة مجانية من Huawei Health (ويفضّل من الواجهات المجانية الرسمية بدلاً من سوق الواجهات)، أو اختر واجهة لم تعد تستخدمها. يمكنك استعادة الأصل بإعادة تنزيله من Huawei Health.
        - يستخدم وضع الوظائف الكاملة لسلسلة WATCH تنسيق XML أو التنسيق المتوافق للتثبيت المباشر ولا يدعم الاستبدال. يستخدم وضع توفير الطاقة لسلسلة WATCH وسلسلتا GT/FIT موارد BIN؛ ينطبق التثبيت المباشر على البرامج الثابتة السابقة للإصدار 6.0.0.32، ويمكن محاولة الاستبدال في الإصدارات الأحدث.
        - إذا فشل الاتصال بعد تبديل وضع WATCH، فاقطع الاتصال واستخدم **إعادة ربط البروتوكول**.
    """.trimIndent(),
    AppLanguage.INDONESIAN to """
        ### Tentang proyek
        - WristMirror adalah aplikasi Android untuk mengelola tampilan jam Huawei dan memasang tampilan jam HWT pihak ketiga. Aplikasi ini menyediakan **pemasangan langsung** dan **penggantian tampilan jam yang ada** (penggantian mendukung versi HarmonyOS lebih baru yang gagal melakukan pemasangan langsung). Mendukung WATCH, GT, FIT, BAND, dan perangkat lain dengan protokol tampilan jam yang kompatibel.
        - Versi 1.2.1 meningkatkan kompatibilitas koneksi dan daftar tampilan jam pada sebagian jam Huawei. Tampilan jam dengan ID diperluas yang dikenali dapat dipilih melalui tindakan Terapkan yang sudah tersedia.
        ### Rekomendasi penggunaan
        - Sebelum menggunakan aplikasi, **keluar dari Huawei Health dan tutup proses latar belakangnya** untuk menghindari penggunaan saluran koneksi secara bersamaan.
        - Fitur bawaan **Dapatkan Huawei ID** direkomendasikan. Informasi yang salah dapat menyebabkan jam meminta penghapusan data. Jangan konfirmasi permintaan tersebut; batalkan dan periksa konfigurasi.
        - Penggantian **menimpa tampilan jam asli**. Unduh tampilan jam gratis di Huawei Health (sebaiknya dari tampilan jam gratis resmi, bukan pasar tampilan jam), atau pilih tampilan yang tidak lagi digunakan. Tampilan asli dapat dipulihkan dengan mengunduhnya kembali di Huawei Health.
        - Mode fungsi penuh WATCH menggunakan XML atau format kompatibel untuk pemasangan langsung dan tidak mendukung penggantian. Mode hemat daya WATCH dan seri GT/FIT menggunakan sumber daya BIN; pemasangan langsung berlaku pada firmware sebelum 6.0.0.32, dan penggantian dapat dicoba pada firmware yang lebih baru.
        - Jika koneksi gagal setelah mengganti mode WATCH, putuskan koneksi dan gunakan **Ikat ulang protokol**.
    """.trimIndent(),
    AppLanguage.VIETNAMESE to """
        ### Giới thiệu dự án
        - WristMirror là ứng dụng Android để quản lý mặt đồng hồ Huawei và cài đặt mặt đồng hồ HWT của bên thứ ba. Ứng dụng cung cấp **cài đặt trực tiếp** và **thay thế mặt đồng hồ hiện có** (tính năng thay thế hỗ trợ các phiên bản HarmonyOS mới hơn khi cài đặt trực tiếp thất bại). Hỗ trợ WATCH, GT, FIT, BAND và các thiết bị khác dùng giao thức mặt đồng hồ tương thích.
        - Phiên bản 1.2.1 cải thiện khả năng tương thích kết nối và danh sách mặt đồng hồ trên một số đồng hồ Huawei. Các mặt đồng hồ có ID mở rộng đã được nhận dạng có thể được chọn bằng thao tác Áp dụng hiện có.
        ### Khuyến nghị sử dụng
        - Trước khi sử dụng, **thoát Huawei Health và đóng tiến trình chạy nền của ứng dụng** để tránh sử dụng đồng thời kênh kết nối.
        - Nên sử dụng tính năng tích hợp **Lấy Huawei ID**. Thông tin không chính xác có thể khiến đồng hồ yêu cầu xóa dữ liệu. Không xác nhận yêu cầu này; hãy hủy và kiểm tra cấu hình.
        - Thay thế sẽ **ghi đè mặt đồng hồ gốc**. Tải một mặt đồng hồ miễn phí trong Huawei Health (ưu tiên mục mặt đồng hồ miễn phí chính thức thay vì cửa hàng mặt đồng hồ), hoặc chọn mặt đồng hồ không còn sử dụng. Có thể khôi phục bản gốc bằng cách tải lại trong Huawei Health.
        - Chế độ đầy đủ chức năng của WATCH sử dụng XML hoặc định dạng tương thích để cài đặt trực tiếp và không hỗ trợ thay thế. Chế độ tiết kiệm pin của WATCH và dòng GT/FIT sử dụng tài nguyên BIN; cài đặt trực tiếp áp dụng cho firmware trước 6.0.0.32, và có thể thử thay thế trên firmware mới hơn.
        - Nếu kết nối thất bại sau khi chuyển chế độ WATCH, hãy ngắt kết nối và sử dụng **Liên kết lại giao thức**.
    """.trimIndent(),
)
