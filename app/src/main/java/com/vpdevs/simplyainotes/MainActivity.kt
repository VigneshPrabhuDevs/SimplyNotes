package com.vpdevs.simplyainotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vpdevs.simplyainotes.ui.navigation.Screen
import com.vpdevs.simplyainotes.ui.theme.SimplyAiNotesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimplyAiNotesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SimplyNotesApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SimplyNotesApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.NoteListScreen.route) {
        composable(Screen.NoteListScreen.route) {
            NoteListScreen(navController = navController)
        }
        composable(Screen.AddEditNoteScreen.route) {
            val noteId = it.arguments?.getString("noteId")?.toIntOrNull() ?: -1
            AddEditNoteScreen(navController = navController, noteId = noteId)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SimplyAiNotesTheme {
        Text("Hello Android") // Removed original Greeting to avoid conflicts
    }
}