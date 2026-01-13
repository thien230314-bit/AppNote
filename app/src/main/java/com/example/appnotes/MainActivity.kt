package com.example.appnotes

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), NoteAdapter.OnNoteClickListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoteAdapter
    private lateinit var db: DatabaseHelper
    private var notes = listOf<Note>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        recyclerView = findViewById(R.id.recyclerView)
        val addButton: FloatingActionButton = findViewById(R.id.addButton)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NoteAdapter(this, notes, this)
        recyclerView.adapter = adapter


        addButton.setOnClickListener {
            startActivity(Intent(this, AddEditNoteActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        notes = db.getAllNotes()
        adapter.updateNotes(notes)
    }

    override fun onNoteClick(note: Note) {
        val intent = Intent(this, AddEditNoteActivity::class.java)
        intent.putExtra("NOTE_ID", note.id)
        intent.putExtra("NOTE_TITLE", note.title)
        intent.putExtra("NOTE_CONTENT", note.content)
        startActivity(intent)
    }

    override fun onNoteLongClick(note: Note) {
        AlertDialog.Builder(this)
            .setTitle("Xóa ghi chú")
            .setMessage("Bạn có chắc muốn xóa ghi chú này?")
            .setPositiveButton("Có") { _, _ ->
                db.deleteNote(note.id)
                notes = db.getAllNotes()
                adapter.updateNotes(notes)
            }
            .setNegativeButton("Không", null)
            .show()
    }
}