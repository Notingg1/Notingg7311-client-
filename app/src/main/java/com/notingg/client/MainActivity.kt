
package com.notingg.client

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

private val Red = Color(0xFFE72D46)
private val Dark = Color(0xFF100D0F)
private val CardColor = Color(0xFF211A1D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotinggClient()
        }
    }

    fun launchMinecraft() {
        val intent = packageManager
            .getLaunchIntentForPackage("com.mojang.minecraftpe")

        if (intent != null) {
            startActivity(intent)
        } else {
            Toast.makeText(
                this,
                "Minecraft не установлен",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}

@Composable
fun NotinggClient() {
    var selected by remember { mutableStateOf("Home") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            background = Dark,
            surface = CardColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Dark)
                .padding(18.dp)
        ) {
            Text(
                "NOTINGG CLIENT",
                color = Red,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                selected,
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "Home", "Mods", "HUD", "Visual"
                ).forEach { name ->
                    Button(
                        onClick = { selected = name },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(4.dp)
                    ) {
                        Text(name, fontSize = 10.sp)
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            when (selected) {
                "Home" -> {
                    ClientCard("Welcome to Notingg Client")
                    Spacer(Modifier.height(15.dp))

                    Button(
                        onClick = {
                            // Minecraft launcher is connected in the next integration step.
                            selected = "Mods"
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, null)
                        Spacer(Modifier.width(8.dp))
                        Text("OPEN CLIENT MODULES")
                    }
                }

                "Mods" -> {
                    ClientCard("Add-ons")
                    Text(
                        "Import Minecraft add-ons in the next integration step.",
                        color = Color.LightGray
                    )
                }

                "HUD" -> {
                    listOf(
                        "FPS Counter",
                        "Ping Display",
                        "CPS Counter",
                        "Coordinates"
                    ).forEach { FeatureSwitch(it) }
                }

                "Visual" -> {
                    listOf(
                        "Custom Crosshair",
                        "Block Outline",
                        "Low Fire",
                        "Clear Water"
                    ).forEach { FeatureSwitch(it) }
                }
            }

            Spacer(Modifier.weight(1f))

            Text(
                "NOTINGG CLIENT • ANDROID",
                color = Color.Gray,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun ClientCard(title: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardColor, RoundedCornerShape(18.dp))
            .padding(18.dp)
    ) {
        Text(
            title,
            color = Color.White,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Minecraft Bedrock Companion",
            color = Color.Gray,
            fontSize = 12.sp
        )
    }
}

@Composable
fun FeatureSwitch(title: String) {
    var enabled by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .background(CardColor, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            modifier = Modifier.weight(1f),
            color = Color.White
        )

        Switch(
            checked = enabled,
            onCheckedChange = { enabled = it }
        )
    }
}
