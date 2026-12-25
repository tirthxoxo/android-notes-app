# Notes App — Android

## 🚀 Live Demo
https://tirthxoxo.github.io/demos/

![Android Notes](https://tirthxoxo.github.io/screenshots/android-notes.svg)

**Live demo:** https://tirthxoxo.github.io/demos/

## About
Native Android notes app with a clean Material 3 UI. Demo build uses in-memory data; Room persistence is on the roadmap below.

## Stack
Kotlin · Jetpack Compose · Material 3

## Features
- Create and delete notes
- Search notes by title
- Pin important notes to the top
- Dark theme UI

## How to install / run
```bash
git clone https://github.com/tirthxoxo/android-notes-app.git
```
Open the project in Android Studio and press Run ▶ (min SDK 24).
Main source: `app/src/main/java/com/tirth/notes/MainActivity.kt`

## Roadmap
- Room database for persistent offline storage
- Note editing and colour labels
- MVVM architecture split

## Author
Tirth Darji — [github.com/tirthxoxo](https://github.com/tirthxoxo)

## Languages & architecture
- **Kotlin + Jetpack Compose** — Android UI (search/pin/add/delete)
- **SQL** — `app/src/main/assets/schema.sql` Room/SQLite notes schema (persistence roadmap; current demo is in-memory, stated honestly)
- **Kotlin unit tests** — `app/src/test/java/com/tirth/notes/NoteLogicTest.kt` search + pin ordering
