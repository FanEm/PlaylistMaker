package com.practicum.playlistmaker

import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import com.google.android.material.switchmaterial.SwitchMaterial

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val darkThemeSwitch = findViewById<SwitchMaterial>(R.id.dark_theme_switch)
        val nightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        darkThemeSwitch.isChecked = nightMode == Configuration.UI_MODE_NIGHT_YES
        darkThemeSwitch.setOnCheckedChangeListener { _, checked ->
            (application as PlaylistMakerApplication).setDarkTheme(checked)
        }

        findViewById<ImageButton>(R.id.settings_back_button).setOnClickListener {
            finish()
        }

        findViewById<TextView>(R.id.settings_share).setOnClickListener {
            shareApp()
        }
        findViewById<TextView>(R.id.settings_support).setOnClickListener {
            contactSupport()
        }
        findViewById<TextView>(R.id.settings_agreement).setOnClickListener {
            openAgreement()
        }
    }

    private fun shareApp() {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, getString(R.string.android_course_url))
        }
        startActivity(Intent.createChooser(intent, null))
    }

    private fun contactSupport() {
        val intent = Intent(Intent.ACTION_SENDTO, "mailto:".toUri()).apply {
            putExtra(Intent.EXTRA_EMAIL, arrayOf(getString(R.string.support_email)))
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.support_email_subject))
            putExtra(Intent.EXTRA_TEXT, getString(R.string.support_email_body))
        }
        openExternalActivity(intent, R.string.settings_no_email_app)
    }

    private fun openAgreement() {
        val intent = Intent(Intent.ACTION_VIEW, getString(R.string.user_agreement_url).toUri())
        openExternalActivity(intent, R.string.settings_no_browser)
    }

    private fun openExternalActivity(intent: Intent, @StringRes errorMessage: Int) {
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
        }
    }
}
