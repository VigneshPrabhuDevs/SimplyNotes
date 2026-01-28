package com.vpdevs.simplyainotes.data.repository.impl

import com.vpdevs.simplyainotes.data.local.dao.NoteDao
import com.vpdevs.simplyainotes.data.local.entity.Note
import com.vpdevs.simplyainotes.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class NoteRepositoryImpl(
    private val noteDao: NoteDao
) : NoteRepository {
    override fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()
    override suspend fun getNoteById(id: Int): Note? = noteDao.getNoteById(id)
    override suspend fun insertNote(note: Note) = noteDao.insertNote(note)
    override suspend fun updateNote(note: Note) = noteDao.updateNote(note)
    override suspend fun deleteNote(note: Note) = noteDao.deleteNote(note)
}