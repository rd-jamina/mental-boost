package com.example.examen_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.style.TextAlign



@Composable
fun JournalScreen() {
    // États locaux
    var entryText by remember { mutableStateOf("") }
    var selectedMoodTag by remember { mutableStateOf("Calm") }
    var moodLevel by remember { mutableStateOf(5) }

    val moodTags = listOf("Happy", "Calm", "Manic", "Anxious", "Excited", "Sad", "Tired", "Energetic")
    val prompts = listOf(
        "Qu'est-ce qui vous a rendu heureux aujourd'hui ?",
        "Quel a été le moment le plus difficile ?",
        "Qu'avez-vous appris sur vous-même ?",
        "De quoi êtes-vous reconnaissant aujourd’hui ?"
    )
    val prompt = remember { prompts.random() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text("📝 Journal du jour", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        Text("🎯 Prompt du jour :", style = MaterialTheme.typography.titleMedium)
        Text(prompt, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(16.dp))

        Text("Humeur actuelle :", style = MaterialTheme.typography.titleMedium)

        // Ligne scrollable horizontalement
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
        ) {
            moodTags.forEach { mood ->
                val selected = mood == selectedMoodTag
                Button(
                    onClick = { selectedMoodTag = mood },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected) Color.Cyan else Color.LightGray
                    ),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text(mood)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text("Notez votre humeur (1 à 10)", style = MaterialTheme.typography.titleMedium)
        Slider(
            value = moodLevel.toFloat(),
            onValueChange = { moodLevel = it.toInt() },
            valueRange = 1f..10f,
            steps = 8
        )
        Text("Niveau : $moodLevel / 10")
        Spacer(Modifier.height(16.dp))

        TextField(
            value = entryText,
            onValueChange = { entryText = it },
            label = { Text("Écrivez vos pensées ici...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                println("Texte: $entryText")
                println("Humeur: $selectedMoodTag")
                println("Niveau: $moodLevel")
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("💾 Enregistrer l'entrée")
        }
    }
}


@Composable
fun LibraryScreen() {
    var currentScreen by remember { mutableStateOf("library") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        when (currentScreen) {
            "library" -> {
                Text("📖 Bibliothèque", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(24.dp))

                LibraryCard(title = "📚 Ressources Thérapeutiques") { currentScreen = "resources" }
                Spacer(Modifier.height(16.dp))

                LibraryCard(title = "🗂️ Archives des Sessions") { currentScreen = "sessions" }
                Spacer(Modifier.height(16.dp))

                LibraryCard(title = "📝 Journal Sauvegardé") { currentScreen = "journal" }
                Spacer(Modifier.height(16.dp))

                LibraryCard(title = "💬 Citations & Réflexions") { currentScreen = "quotes" }
                Spacer(Modifier.height(16.dp))

                LibraryCard(title = "📊 Outils de Suivi") { currentScreen = "stats" }
            }

            "resources" -> TherapeuticResourcesScreen { currentScreen = "library" }
            "sessions" -> SessionArchiveScreen { currentScreen = "library" }
            "journal" -> JournalArchiveScreen { currentScreen = "library" }
            "quotes" -> QuotesScreen { currentScreen = "library" }
            "stats" -> StatsScreen { currentScreen = "library" }
        }
    }
}

@Composable
fun LibraryCard(title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE1F5FE)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun TherapeuticResourcesScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("📚 Ressources Thérapeutiques", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        listOf(
            "📄 Gérer l’anxiété (PDF)",
            "🧘 Respiration guidée (Audio)",
            "🌙 10 conseils pour mieux dormir (Fiche)"
        ).forEach {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9))
            ) {
                Text(it, modifier = Modifier.padding(16.dp))
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) {
            Text("Retour")
        }
    }
}

@Composable
fun SessionArchiveScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("🗂️ Archives des Sessions", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        listOf(
            "Séance 1 (12 juin) - Travail sur l’anxiété",
            "Séance 2 (19 juin) - Progrès sur la respiration",
            "Séance 3 (26 juin) - Gestion des pensées négatives"
        ).forEach {
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Text(it, modifier = Modifier.padding(16.dp))
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) {
            Text("Retour")
        }
    }
}

@Composable
fun JournalArchiveScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("📝 Journal Sauvegardé", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        listOf(
            "Progrès - 14 juillet : meilleure gestion du stress",
            "Défi - 15 juillet : rumination mentale",
            "Progrès - 16 juillet : bonne séance de méditation"
        ).forEach {
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))
            ) {
                Text(it, modifier = Modifier.padding(16.dp))
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) {
            Text("Retour")
        }
    }
}

@Composable
fun QuotesScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("💬 Citations & Réflexions", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        listOf(
            "“Conquer yourself, not the world.”",
            "“You are not your thoughts.”",
            "“Healing is not linear.”"
        ).forEach {
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))
            ) {
                Text(it, modifier = Modifier.padding(16.dp))
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) {
            Text("Retour")
        }
    }
}

@Composable
fun StatsScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("📊 Outils de Suivi", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))
        Text("Nombre d'entrées cette semaine : 5")
        Text("Humeur moyenne : 6.8 / 10")
        Text("Jours consécutifs d’écriture : 3")
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) {
            Text("Retour")
        }
    }
}

@Composable
fun BookingScreen() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Réservez votre session avec un thérapeute 👩‍⚕️")
    }
}
