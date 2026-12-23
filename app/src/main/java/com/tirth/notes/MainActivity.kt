package com.tirth.notes
// Android Notes App — Kotlin + Jetpack Compose — CLAYMORPHISM UI
// Puffy clay cards: 28dp corners, pastel clay palette, chunky shapes, playful FAB.
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Note(val id: Int, val title: String, val body: String, val pinned: Boolean = false)
val ClayColors = listOf(Color(0xFFFFE29A), Color(0xFFFFC7D6), Color(0xFFB8F1CC), Color(0xFFDCCBFF), Color(0xFFBDE0FE))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NotesApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesApp() {
    var notes by remember { mutableStateOf(listOf(Note(1, "Welcome 👋", "Tap + to add your first note.", pinned = true))) }
    var title by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    MaterialTheme(colorScheme = lightColorScheme(background = Color(0xFFFFF6E9), surface = Color(0xFFFFF6E9))) {
        Scaffold(
            containerColor = Color(0xFFFFF6E9),
            topBar = { TopAppBar(title = { Text("My Notes") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFF6E9))) },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { if (title.isNotBlank()) { notes = notes + Note(notes.size + 1, title, ""); title = "" } },
                    shape = RoundedCornerShape(24.dp), containerColor = Color(0xFFB8F1CC)
                ) { Text("+", style = MaterialTheme.typography.headlineMedium) }
            }
        ) { pad ->
            Column(Modifier.padding(pad).padding(16.dp).background(Color(0xFFFFF6E9))) {
                OutlinedTextField(query, { query = it }, label = { Text("Search notes") }, shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(title, { title = it }, label = { Text("New note title") }, shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(16.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    itemsIndexed(notes.filter { it.title.contains(query, true) }.sortedByDescending { it.pinned }) { index, note ->
                        Card(
                            Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(28.dp),
                            colors = CardDefaults.cardColors(containerColor = ClayColors[index % ClayColors.size]),
                            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                        ) {
                            Column(Modifier.padding(20.dp)) {
                                Text(note.title, style = MaterialTheme.typography.titleMedium)
                                if (note.body.isNotEmpty()) Text(note.body, style = MaterialTheme.typography.bodyMedium)
                                Row {
                                    TextButton(onClick = { notes = notes.map { if (it.id == note.id) it.copy(pinned = !it.pinned) else it } }) {
                                        Text(if (note.pinned) "📌 Unpin" else "Pin")
                                    }
                                    TextButton(onClick = { notes = notes.filter { it.id != note.id } }) { Text("Delete") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
