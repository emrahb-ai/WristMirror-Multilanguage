"""Apply only the bilingual presentation-layer preview to the English 1.2.1 source."""
from pathlib import Path
import re
import sys

if len(sys.argv) != 2:
    raise SystemExit("Usage: python apply_language.py PATH_TO_ENGLISH_SOURCE_ROOT")
root = Path(sys.argv[1])
base = root / "app/src/main/java/io/github/escosis/hwtfaceswap"
ui = base / "ui"
manager = Path(__file__).with_name("LanguagePreference.kt").read_text(encoding="utf-8")
if (ui / "LanguagePreference.kt").exists():
    raise SystemExit("LanguagePreference.kt already exists; use a clean English source tree.")
labels = set(re.findall(r'^\s*"([^"]+)" to ', manager, re.M))
pending = {}
def get(p):
    if p not in pending:
        pending[p] = p.read_text(encoding="utf-8")
    return pending[p]
def change(p, old, new, count=1):
    s = get(p)
    if s.count(old) != count:
        raise SystemExit(f"Unexpected baseline in {p.name}: {old!r}")
    pending[p] = s.replace(old, new)
pat = re.compile(r'((?:\b(?:title|summary|text|contentDescription|message)\s*=\s*|\b(?:SectionHeading|MutedText|ActionButton|Text)\(\s*))"([^"\\\n$]+)"')
for name in ['SettingsScreen.kt','AboutScreen.kt','LogsScreen.kt','DeviceScreen.kt','FacesScreen.kt','Dialogs.kt','UpdateDialog.kt','HistoryOperationSheet.kt','HistoryDeviceWindow.kt','FaceCardActions.kt','IntroductionDialog.kt']:
    p=ui/name
    pending[p]=pat.sub(lambda m: m[1]+'uiLabel("'+m[2]+'")' if m[2] in labels else m[0],get(p))
p=base/'MainActivity.kt'
change(p,'        super.onCreate(savedInstanceState)','        super.onCreate(savedInstanceState)\n        io.github.escosis.hwtfaceswap.ui.LanguagePreference.initialize(this)')
p=ui/'AppScreen.kt'
change(p,'val tabs = remember { listOf("Home", "Devices", "Watch faces", "Settings") }','val tabs = listOf("Home", "Devices", "Watch faces", "Settings").map(::uiLabel)')
for k in ['Devices','Watch faces','Settings']:
    change(p,f'CollapsingPage("{k}")',f'CollapsingPage(uiLabel("{k}"))')
p=ui/'SettingsScreen.kt'
change(p,'    var themeExpanded by remember { mutableStateOf(false) }','    var themeExpanded by remember { mutableStateOf(false) }\n    var languageExpanded by remember { mutableStateOf(false) }\n    val context = androidx.compose.ui.platform.LocalContext.current')
change(p,'    SideEffect { currentOnOverlayExpandedChange(themeExpanded && !state.introductionPending) }','    SideEffect { currentOnOverlayExpandedChange((themeExpanded || languageExpanded) && !state.introductionPending) }')
change(p,'    LaunchedEffect(state.introductionPending) { if(state.introductionPending) themeExpanded = false }','    LaunchedEffect(state.introductionPending) { if(state.introductionPending) { themeExpanded = false; languageExpanded = false } }\n    val languageAllowed = canChangeLanguage(state)\n    LaunchedEffect(languageAllowed) { if (!languageAllowed) languageExpanded = false }')
change(p,'items = listOf("System default", "Light", "Dark"),','items = listOf("System default", "Light", "Dark").map(::uiLabel),')
change(p,'summary = state.updateMessage.ifBlank { "Current version '+ '$' +'{state.appVersion}" },','summary = state.updateMessage.ifBlank { "'+'$'+'{uiLabel("Current version")} '+'$'+'{state.appVersion}" },')
change(p,'        item(key = "update") {','''        item(key = "app_language") {
            Card(Modifier.fillMaxWidth()) {
                if (!languageAllowed) {
                    BasicComponent(
                        title = uiLabel("App language"),
                        summary = uiLabel("Language changes are unavailable during an operation."),
                        enabled = false,
                    )
                } else {
                    OverlayDropdownPreference(
                        title = uiLabel("App language"),
                        summary = uiLabel("Choose your preferred language"),
                        items = AppLanguage.entries.map { it.displayName },
                        selectedIndex = LanguagePreference.current.ordinal,
                        onExpandedChange = { languageExpanded = it && normalSettingsAllowed() && canChangeLanguage(latestState) },
                        onSelectedIndexChange = { index ->
                            if (normalSettingsAllowed() && canChangeLanguage(latestState)) {
                                AppLanguage.entries.getOrNull(index)?.let { selected ->
                                    if (!LanguagePreference.save(context, selected)) {
                                        android.widget.Toast.makeText(context, uiLabel("Unable to save language. Try again."), android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                }
                            }
                            languageExpanded = false
                        },
                    )
                }
            }
        }
        item(key = "update") {''')
p=ui/'HomeScreen.kt'
d='$'
change(p,'text = "App version '+d+'{state.appVersion}",','text = "'+d+'{uiLabel("App version")} '+d+'{state.appVersion}",')
for k in ['Connected','Connecting','Disconnected']:
    change(p,f'-> "{k}"',f'-> uiLabel("{k}")')
change(p,'text = label,','text = uiLabel(label),')
change(p,'text = value,','text = if (value == "Unknown") uiLabel(value) else value,')
for k,c in [('Copy failed. Try again.',2),('Copied',1)]:
    change(p,f'Toast.makeText(context, "{k}",',f'Toast.makeText(context, uiLabel("{k}"),',c)
p=ui/'LogsScreen.kt'
change(p,'SectionHeading("Log entries ('+d+'{state.logs.size})")','SectionHeading("'+d+'{uiLabel("Log entries")} ('+d+'{state.logs.size})")')
p=ui/'FacesScreen.kt'
for k in ['All watch faces','Retrieved watch faces']:
    change(p,f'"{k} ('+d+'{state.faces.size})"', '"'+d+'{uiLabel("'+k+'")} ('+d+'{state.faces.size})"')
for k in ['Watch face list','Retrieving watch faces','The watch returned an empty list','No watch faces retrieved yet','Reconnect the watch and refresh the list.','Waiting for the watch face list.','Select an HWT file to try direct installation.','Tap Refresh and wait for the watch face list.','Connect your watch on the Devices page first.']:
    change(p,f'-> "{k}"',f'-> uiLabel("{k}")')
p=ui/'AboutScreen.kt'
change(p,'?: "Unknown version",','?: uiLabel("Unknown version"),')
change(p,'Toast.makeText(context, "Unable to open link",','Toast.makeText(context, uiLabel("Unable to open link"),')
# Do not write anything until all baseline checks pass.
changed = {p:s for p,s in pending.items() if p.read_text(encoding="utf-8") != s}
for p,s in changed.items():
    p.write_text(s, encoding="utf-8")
(ui/'LanguagePreference.kt').write_text(manager,encoding='utf-8')
print(f"Updated {len(changed)+1} presentation files. Android build and device testing are still required.")
