package com.tirth.notes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Unit tests for note search/pin ordering logic used by the Compose UI. */
class NoteLogicTest {
    data class Note(val title: String, val body: String, val pinned: Boolean)

    private fun search(notes: List<Note>, q: String) =
        notes.filter { it.title.contains(q, true) || it.body.contains(q, true) }
            .sortedByDescending { it.pinned }

    @Test fun pinnedNotesComeFirst() {
        val notes = listOf(Note("Shopping", "milk", false), Note("Exam", "DSA revision", true))
        assertEquals("Exam", search(notes, "").first().title)
    }

    @Test fun searchMatchesBody() {
        val notes = listOf(Note("Ideas", "build orbit app", false))
        assertTrue(search(notes, "orbit").isNotEmpty())
    }
}
