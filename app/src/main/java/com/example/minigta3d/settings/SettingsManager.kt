package com.example.minigta3d.settings

import android.content.Context

class SettingsManager(context: Context) {
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun isMultiplayerEnabled(): Boolean {
        return prefs.getBoolean("multiplayer", true)
    }

    fun setMultiplayerEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("multiplayer", enabled).apply()
    }
}
