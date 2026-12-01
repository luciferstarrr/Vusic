package com.luciferstarrr.vusic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101014)
private val SurfaceDark = Color(0xFF202027)
private val Accent = Color(0xFFB69CFF)
private val TextWhite = Color(0xFFF7F4FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Accent,
                    background = Background,
                    surface = SurfaceDark,
                    onBackground = TextWhite,
                    onSurface = TextWhite
                )
            ) {
                VusicHome()
            }
        }
    }
}

@Composable
fun VusicHome() {
    var search by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf("Home") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "VUSIC",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Accent,
                    letterSpacing = 3.sp
                )
                Spacer(Modifier.weight(1f))
                Icon(
                    Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    tint = TextWhite,
                    modifier = Modifier.size(30.dp)
                )
            }

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search songs, artists, albums") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = SurfaceDark,
                    focusedTextColor = TextWhite,
                    unfocusedTextColor = TextWhite
                )
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 12.dp)
            ) {
                Spacer(Modifier.height(25.dp))

                Text(
                    "Your music. Your way.",
                    color = TextWhite,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Discover something you'll love.",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(25.dp))
                Text("Browse", color = TextWhite, fontSize = 19.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))

                val categories = listOf(
                    "Songs", "Artists", "Albums", "Playlists", "Addons"
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(categories) { category ->
                        Surface(
                            color = SurfaceDark,
                            shape = RoundedCornerShape(22.dp),
                            modifier = Modifier.clickable {
                                selectedTab = category
                            }
                        ) {
                            Text(
                                category,
                                modifier = Modifier.padding(
                                    horizontal = 17.dp, vertical = 12.dp
                                ),
                                color = if (selectedTab == category) Accent else TextWhite
                            )
                        }
                    }
                }

                Spacer(Modifier.height(28.dp))
                Text("Made for you", color = TextWhite, fontSize = 19.sp,
                    fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    MusicCard("Daily Mix", "Your personal mix", "♫")
                    MusicCard("Discover", "Find new music", "✦")
                }

                Spacer(Modifier.height(25.dp))
                Text("Your audio experience", color = TextWhite,
                    fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))

                listOf(
                    "YouTube music discovery",
                    "Install music addons using URLs",
                    "FLAC and Hi-Res audio",
                    "Compatible Dolby audio support"
                ).forEach { feature ->
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Accent
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(feature, color = TextWhite, fontSize = 14.sp)
                    }
                }
            }

            Surface(
                color = SurfaceDark,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = Color(0xFF383044),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("♫", modifier = Modifier.padding(12.dp),
                            color = Accent, fontSize = 22.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Nothing playing", color = TextWhite,
                            fontWeight = FontWeight.SemiBold)
                        Text("Choose your next favourite",
                            color = Color.Gray, fontSize = 12.sp)
                    }
                    Icon(
                        Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = Accent,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            NavigationBar(containerColor = Background) {
                listOf(
                    Icons.Default.Home to "Home",
                    Icons.Default.Search to "Search",
                    Icons.Default.LibraryMusic to "Library",
                    Icons.Default.Extension to "Addons"
                ).forEach { (icon, label) ->
                    NavigationBarItem(
                        selected = selectedTab == label,
                        onClick = { selectedTab = label },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Accent,
                            selectedTextColor = Accent,
                            indicatorColor = SurfaceDark,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun RowScope.MusicCard(title: String, subtitle: String, symbol: String) {
    Surface(
        color = SurfaceDark,
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .weight(1f)
            .height(145.dp)
    ) {
        Column(
            modifier = Modifier.padding(15.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(symbol, color = Accent, fontSize = 32.sp)
            Column {
                Text(title, color = TextWhite, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
