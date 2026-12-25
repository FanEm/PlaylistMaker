package com.practicum.playlistmaker

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MediaLibraryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_placeholder)

        findViewById<TextView>(R.id.screen_title).setText(R.string.main_media_library)
        findViewById<ImageButton>(R.id.back_button).setOnClickListener {
            finish()
        }
    }
}
