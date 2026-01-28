package com.vpdevs.simplyainotes.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vpdevs.simplyainotes.data.local.entity.Note
import com.vpdevs.simplyainotes.data.repository.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    private val _currentNote = MutableStateFlow<Note?>(null)
    val currentNote: StateFlow<Note?> = _currentNote

    init {
        viewModelScope.launch {
            repository.getAllNotes().collect { notes ->
                _notes.value = notes
            }
        }
    }

    fun getNote(id: Int) {
        viewModelScope.launch {
            _currentNote.value = repository.getNoteById(id)
        }
    }

    fun saveNote(title: String, content: String, noteId: Int = 0) {
        viewModelScope.launch {
            if (noteId == 0) {
                // New note
                repository.insertNote(Note(title = title, content = content, timestamp = System.currentTimeMillis()))
            } else {
                // Update existing note
                _currentNote.value?.let { existingNote ->
                    repository.updateNote(existingNote.copy(title = title, content = content, timestamp = System.currentTimeMillis()))
                }
            }
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}