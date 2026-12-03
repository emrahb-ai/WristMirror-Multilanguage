package io.github.escosis.hwtfaceswap.ui

// Match only the known English update-status templates. Keep version numbers and unknown diagnostics intact.
internal fun localizedUpdateStatus(message: String): String {
    val available = Regex("New version ([0-9]+\\.[0-9]+\\.[0-9]+) available").matchEntire(message)
    if (available != null) {
        if (LanguagePreference.current == AppLanguage.ENGLISH) return message
        return uiLabel("New version available") + " (" + available.groupValues[1] + ")"
    }
    val current = Regex("Up to date \\(([0-9]+\\.[0-9]+\\.[0-9]+)\\)").matchEntire(message)
    if (current != null) {
        if (LanguagePreference.current == AppLanguage.ENGLISH) return message
        return uiLabel("Up to date") + " (" + current.groupValues[1] + ")"
    }
    return uiLabel(message)
}
