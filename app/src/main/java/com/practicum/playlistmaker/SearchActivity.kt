package com.practicum.playlistmaker

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged

class SearchActivity : AppCompatActivity() {
    private lateinit var searchInput: EditText
    private var searchQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        findViewById<ImageButton>(R.id.back_button).setOnClickListener {
            finish()
        }

        searchInput = findViewById(R.id.search_input)
        val clearButton = findViewById<ImageButton>(R.id.search_clear_button)

        searchInput.doAfterTextChanged { query ->
            searchQuery = query?.toString().orEmpty()
            clearButton.isVisible = searchQuery.isNotEmpty()
            // Обработку поискового запроса добавим в следующем задании.
        }

        clearButton.setOnClickListener {
            searchInput.text.clear()
            WindowCompat.getInsetsController(window, searchInput).hide(WindowInsetsCompat.Type.ime())
            searchInput.clearFocus()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_SEARCH_QUERY, searchQuery)
        outState.putInt(KEY_SELECTION_START, searchInput.selectionStart)
        outState.putInt(KEY_SELECTION_END, searchInput.selectionEnd)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        searchQuery = savedInstanceState.getString(KEY_SEARCH_QUERY) ?: return
        searchInput.setText(searchQuery)

        val queryLength = searchQuery.length
        val start = savedInstanceState.getInt(KEY_SELECTION_START, queryLength)
        val end = savedInstanceState.getInt(KEY_SELECTION_END, queryLength)
        if (start in 0..queryLength && end in 0..queryLength) {
            searchInput.setSelection(start, end)
        }
    }

    private companion object {
        const val KEY_SEARCH_QUERY = "search_query"
        const val KEY_SELECTION_START = "search_selection_start"
        const val KEY_SELECTION_END = "search_selection_end"
    }
}
