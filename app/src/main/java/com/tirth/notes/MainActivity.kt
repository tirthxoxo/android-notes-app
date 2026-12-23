package com.tirth.notes
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Note(val id: Int, val title: String, val body: String, val pinned: Boolean = false)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NotesApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesApp() {
    var notes by remember { mutableStateOf(listOf(Note(1, "Welcome 👋", "Tap + to add your first note."))) }
    var title by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    MaterialTheme(colorScheme = darkColorScheme()) {
        Scaffold(topBar = { TopAppBar(title = { Text("My Notes") }) }) { pad ->
            Column(Modifier.padding(pad).padding(16.dp)) {
                OutlinedTextField(query, { query = it }, label = { Text("Search notes") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(12.dp))
                Row {
                    OutlinedTextField(title, { title = it }, label = { Text("New note title") }, modifier = Modifier.weight(1f))
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = {
                        if (title.isNotBlank()) { notes = notes + Note(notes.size + 1, title, ""); title = "" }
                    }) { Text("+ Add") }
                }
                Spacer(Modifier.height(16.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(notes.filter { it.title.contains(query, true) }.sortedByDescending { it.pinned }) { note ->
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(note.title, style = MaterialTheme.typography.titleMedium)
                                if (note.body.isNotEmpty()) Text(note.body, style = MaterialTheme.typography.bodyMedium)
                                Row {
                                    TextButton(onClick = { notes = notes.map { if (it.id == note.id) it.copy(pinned = !it.pinned) else it } }) {
                                        Text(if (note.pinned) "Unpin" else "Pin")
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
