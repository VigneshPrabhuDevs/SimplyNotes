package com.vpdevs.simplyainotes.ui.navigation

sealed class Screen(val route: String) {
    object NoteListScreen : Screen("notes_list_screen")
    object AddEditNoteScreen : Screen("add_edit_note_screen?noteId={noteId}") {
        fun createRoute(noteId: Int = -1) = "add_edit_note_screen?noteId=$noteId"
    }
}