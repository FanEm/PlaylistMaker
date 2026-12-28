package com.practicum.playlistmaker

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit

class PlaylistMakerApplication : Application() {
    private val themePreferences by lazy { getSharedPreferences("appearance", MODE_PRIVATE) }

    override fun onCreate() {
        super.onCreate()
        val nightMode = themePreferences.getInt(KEY_NIGHT_MODE, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        AppCompatDelegate.setDefaultNightMode(nightMode)
    }

    fun setDarkTheme(enabled: Boolean) {
        val nightMode = if (enabled) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        themePreferences.edit { putInt(KEY_NIGHT_MODE, nightMode) }
        AppCompatDelegate.setDefaultNightMode(nightMode)
    }

    private companion object {
        const val KEY_NIGHT_MODE = "night_mode"
    }
}
