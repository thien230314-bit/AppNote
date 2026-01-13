package com.example.appnotes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import android.widget.Button

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var titleEditText: TextInputEditText
    private lateinit var contentEditText: TextInputEditText
    private var noteId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_note)

        titleEditText = findViewById(R.id.titleEditText)
        contentEditText = findViewById(R.id.contentEditText)
        val saveButton: Button = findViewById(R.id.saveButton)

        // Nhận dữ liệu nếu là chỉnh sửa
        noteId = intent.getIntExtra("NOTE_ID", -1)
        if (noteId != -1) {
            titleEditText.setText(intent.getStringExtra("NOTE_TITLE"))
            contentEditText.setText(intent.getStringExtra("NOTE_CONTENT"))
        }

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString().trim()
            val content = contentEditText.text.toString()

            if (title.isNotEmpty()) {
                val db = DatabaseHelper(this)
                if (noteId == -1) {
                    db.addNote(title, content)
                } else {
                    db.updateNote(noteId, title, content)
                }
                finish() // Quay về MainActivity
            }
        }
    }
}