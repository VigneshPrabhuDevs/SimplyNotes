package com.vpdevs.simplyainotes.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.vpdevs.simplyainotes.data.local.dao.NoteDao
import com.vpdevs.simplyainotes.data.local.entity.Note

@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}