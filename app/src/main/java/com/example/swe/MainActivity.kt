
package com.example.swe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF8FD5A6),
                    background = Color(0xFF11271F),
                    surface = Color(0xFF203D30)
                )
            ) {
                FishingApp()
            }
        }
    }
}

@Composable
fun FishingApp() {

    var screen by rememberSaveable {
        mutableStateOf("home")
    }

    BackHandler(enabled = screen != "home") {
        screen = "home"
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = screen == "home",
                    onClick = { screen = "home" },
                    icon = { Text("🏠") },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = screen == "map",
                    onClick = { screen = "map" },
                    icon = { Text("🗺️") },
                    label = { Text("Map") }
                )

                NavigationBarItem(
                    selected = screen == "scan",
                    onClick = { screen = "scan" },
                    icon = { Text("📷") },
                    label = { Text("Scan") }
                )
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (screen) {
                "home" -> HomeScreen {
                    screen = it
                }

                "map" -> PlaceholderScreen(
                    "Fishing Map",
                    "The fishing map will appear here."
                )

                "scan" -> PlaceholderScreen(
                    "Scan a Fish",
                    "Fish identification coming soon."
                )

                "settings" -> PlaceholderScreen(
                    "Settings",
                    "Settings coming soon."
                )
            }
        }
    }
}

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Text(
            text = "🐟 FishFinder",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Ready to fish?",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text("Discover your next fishing spot.")

        MenuCard(
            "📷 Scan a Fish",
            "Identify your latest catch"
        ) {
            onNavigate("scan")
        }

        MenuCard(
            "🗺️ Fishing Map",
            "Find fishing spots and see how busy they are"
        ) {
            onNavigate("map")
        }

        MenuCard(
            "⚙️ Settings",
            "Manage your preferences"
        ) {
            onNavigate("settings")
        }
    }
}

@Composable
fun MenuCard(
    title: String,
    description: String,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF24583E)
        )
    ) {

        Column(
            modifier = Modifier.padding(22.dp)
        ) {

            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                color = Color(0xFFD0E8D7)
            )
        }
    }
}

@Composable
fun PlaceholderScreen(
    title: String,
    description: String
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = title,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(description)
    }
}
