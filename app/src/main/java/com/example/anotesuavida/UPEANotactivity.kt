package com.example.anotesuavida

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.anotesuavida.databinding.ActivityUpeactivityNomeBinding

class UPEANotactivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpeactivityNomeBinding
    private lateinit var db: NotesDatabaseHelper
    private var noteId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityUpeactivityNomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = NotesDatabaseHelper(this)

        noteId = intent.getIntExtra("note_id", -1)
        if (noteId == -1) {
            finish()
            return
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val note = db.getNoteByID(noteId)
        binding.updateTitleEditText.setText(note?.title)
        binding.updateContentEditText.setText(note?.content)

        binding.updateSaveButton.setOnClickListener {
            val novoTitulo = binding.updateTitleEditText.text.toString()
            val novoContent = binding.updateContentEditText.text.toString()
            val updatedNote = Nota(noteId, novoTitulo, novoContent)

            db.updateNote(updatedNote)
            Toast.makeText(this, "Salvo 😘", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
