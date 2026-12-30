package com.yuvaui.customizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF10131D)
private val Glass = Color(0xFF252B3B)
private val Blue = Color(0xFF91B9FF)
private val Mint = Color(0xFF9CEBD8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { YuvaApp() }
    }
}

private data class Feature(
    val titleEn: String,
    val titleHi: String,
    val subtitle: String,
    val icon: ImageVector,
    val status: String
)

@Composable
private fun YuvaApp() {
    var hindi by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Home") }
    val features = listOf(
        Feature("Home Screen", "होम स्क्रीन", "Launcher & layout", Icons.Rounded.Home, "Coming soon"),
        Feature("Control Center", "कंट्रोल सेंटर", "Quick toggles & panels", Icons.Rounded.Tune, "Coming soon"),
        Feature("Lock Screen", "लॉक स्क्रीन", "Clock & shortcuts", Icons.Rounded.Lock, "Coming soon"),
        Feature("Widgets", "विजेट्स", "Clock, weather & music", Icons.Rounded.Widgets, "Coming soon"),
        Feature("Icon Studio", "आइकन स्टूडियो", "Shapes & icon packs", Icons.Rounded.Apps, "Coming soon"),
        Feature("Wallpapers", "वॉलपेपर", "Glass backgrounds", Icons.Rounded.Wallpaper, "Coming soon")
    )

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Glass, primary = Blue, secondary = Mint
    )) {
        Box(
            modifier = Modifier.fillMaxSize()
                .background(Brush.linearGradient(listOf(Color(0xFF111827), Color(0xFF17253A), Color(0xFF10131D))))
        ) {
            Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.weight(1f)) {
                        Text("YUVA UI", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text(if (hindi) "आपका Android, आपकी पसंद" else "Your Android. Your style.",
                            color = Color(0xFFB8C4D8), fontSize = 13.sp)
                    }
                    Surface(
                        color = Color.White.copy(alpha = .10f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            if (hindi) "हिंदी" else "EN",
                            modifier = Modifier.clickable { hindi = !hindi }.padding(horizontal = 17.dp, vertical = 10.dp),
                            color = Color.White, fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(Modifier.height(22.dp))
                Surface(
                    color = Color.White.copy(alpha = .09f),
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(if (hindi) "LIQUID GLASS EXPERIENCE" else "LIQUID GLASS EXPERIENCE",
                            color = Mint, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(if (hindi) "अपनी स्क्रीन को\nअपनी पहचान दें" else "Make your screen\nfeel like yours",
                            color = Color.White, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(if (hindi) "एक जगह से अपना Android लुक कस्टमाइज़ करें।" else "Customize your Android look from one place.",
                            color = Color(0xFFC3CDDD), fontSize = 13.sp)
                        Spacer(Modifier.height(16.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = Blue.copy(alpha = .18f), shape = RoundedCornerShape(50)) {
                                Text("iOS 26 inspired", color = Blue, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 11.sp)
                            }
                            Spacer(Modifier.width(8.dp))
                            Surface(color = Mint.copy(alpha = .14f), shape = RoundedCornerShape(50)) {
                                Text("No root", color = Mint, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 11.sp)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(22.dp))
                Text(if (hindi) "कस्टमाइज़ करें" else "Customize", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(if (hindi) "एक फीचर चुनें और अपना स्टाइल बनाएँ" else "Choose a feature and build your style",
                    color = Color(0xFF9EABC0), fontSize = 12.sp)
                Spacer(Modifier.height(12.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(features) { feature ->
                        FeatureCard(feature, hindi) { selected = feature.titleEn }
                    }
                }
                Text(
                    text = if (hindi) "YUVA UI • संस्करण 1.0.0 • शुरुआती बिल्ड" else "YUVA UI • Version 1.0.0 • Starter build",
                    color = Color(0xFF8290A5), fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally).padding(vertical = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun FeatureCard(feature: Feature, hindi: Boolean, onClick: () -> Unit) {
    Surface(
        color = Color.White.copy(alpha = .075f),
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth().height(142.dp).clickable(onClick = onClick)
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Surface(color = Blue.copy(alpha = .16f), shape = RoundedCornerShape(14.dp)) {
                Icon(feature.icon, contentDescription = null, tint = Blue, modifier = Modifier.padding(9.dp).size(22.dp))
            }
            Column {
                Text(if (hindi) feature.titleHi else feature.titleEn, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(if (hindi) "जल्द आ रहा है" else feature.status, color = Color(0xFF9EABC0), fontSize = 10.sp)
            }
        }
    }
}
