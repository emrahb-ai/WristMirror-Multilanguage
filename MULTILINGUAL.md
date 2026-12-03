# Multilingual preview: Deutsch / Français / Español

This branch adds three in-app languages to the existing English/Turkish selector. It translates all 86 existing general UI catalog keys, all 44 face-screen catalog keys and four format notes for each new language. Language preference uses the same persisted language codes and preserves the existing no-switch-during-operation guard.

Scope: presentation only; no changes to protocol, account, transfer, update repository or watch identifiers. English fallback remains for text outside the catalogs (including some first-run content, runtime messages, web activity resources and diagnostics). User/device-provided names and IDs are not translated. Catalog coverage is not equivalent to full application localization.

Checks: exact key-set and duplicate-key validation for both existing catalogs; Android compilation and real-device UI tests are still required. Do not distribute as a fully localized release until those checks and uncatalogued-text review are complete.
