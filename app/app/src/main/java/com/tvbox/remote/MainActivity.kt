
package com.tvbox.remote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080808)
private val PanelColor = Color(0xFF141414)
private val ButtonColor = Color(0xFF202020)
private val BorderColor = Color(0xFF484848)
private val White = Color(0xFFF5F5F5)
private val Gray = Color(0xFF999999)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Background,
                    surface = PanelColor,
                    primary = White,
                    onBackground = White,
                    onSurface = White
                )
            ) {
                RemoteScreen()
            }
        }
    }
}

@Composable
fun RemoteScreen() {

    var textInput by remember { mutableStateOf("") }
    var volume by remember { mutableIntStateOf(8) }
    var muted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // HEADER

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "REMOTE",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Black,
                    color = White,
                    letterSpacing = 3.sp
                )
                Text(
                    "UNIVERSAL CONTROLLER",
                    fontSize = 9.sp,
                    color = Gray,
                    letterSpacing = 2.sp
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text("● OFFLINE", color = Gray, fontSize = 11.sp)
                Text("TV BOX", color = Gray, fontSize = 9.sp)
            }
        }

        Spacer(Modifier.height(25.dp))

        // NAVIGATION

        Panel(title = "NAVIGATION") {

            Spacer(Modifier.height(12.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                RemoteKey("↑", 64)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    RemoteKey("←", 64)
                    RemoteKey("OK", 76, true)
                    RemoteKey("→", 64)
                }

                RemoteKey("↓", 64)
            }

            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RemoteKey("⌂\nHOME", 64, modifier = Modifier.weight(1f))
                RemoteKey("↶\nBACK", 64, modifier = Modifier.weight(1f))
                RemoteKey("☰\nMENU", 64, modifier = Modifier.weight(1f))
            }
        }

        Spacer(Modifier.height(18.dp))

        // TOUCHPAD

        Panel(title = "TOUCHPAD") {

            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(155.dp)
                    .shadow(
                        8.dp,
                        RoundedCornerShape(22.dp),
                        ambientColor = White.copy(alpha = 0.07f),
                        spotColor = White.copy(alpha = 0.10f)
                    )
                    .background(
                        Color(0xFF101010),
                        RoundedCornerShape(22.dp)
                    )
                    .border(
                        1.dp,
                        BorderColor,
                        RoundedCornerShape(22.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("◉", fontSize = 27.sp, color = Gray)
                    Spacer(Modifier.height(7.dp))
                    Text(
                        "DESLIZA PARA NAVEGAR",
                        color = Gray,
                        fontSize = 10.sp,
                        letterSpacing = 1.5.sp
                    )
                    Text(
                        "Toca para seleccionar",
                        color = Color.DarkGray,
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                RemoteKey("SELECT", 48)
                RemoteKey("BACK", 48)
            }
        }

        Spacer(Modifier.height(18.dp))

        // TEXT INPUT

        Panel(title = "TEXT INPUT") {

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = textInput,
                onValueChange = { textInput = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        "Escribe para buscar...",
                        color = Gray
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    focusedBorderColor = BorderColor,
                    unfocusedBorderColor = Color.DarkGray,
                    cursorColor = White
                )
            )

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RemoteKey(
                    "⌨ KEYBOARD",
                    54,
                    modifier = Modifier.weight(1f)
                )

                RemoteKey(
                    "⌫",
                    54,
                    modifier = Modifier.weight(0.35f)
                )

                RemoteKey(
                    "SEND",
                    54,
                    true,
                    modifier = Modifier.weight(0.7f)
                )
            }
        }

        Spacer(Modifier.height(18.dp))

        // NUMERIC KEYPAD

        Panel(title = "NUMERIC KEYPAD") {

            Spacer(Modifier.height(12.dp))

            val numbers = listOf(
                listOf("1", "2", "3"),
                listOf("4", "5", "6"),
                listOf("7", "8", "9"),
                listOf("*", "0", "#")
            )

            numbers.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { number ->
                        RemoteKey(
                            number,
                            52,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(Modifier.height(9.dp))
            }
        }

        Spacer(Modifier.height(18.dp))

        // VOLUME CONTROL 0-15

        Panel(title = "VOLUME CONTROL") {

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "VOLUME",
                    color = Gray,
                    fontSize = 11.sp,
                    letterSpacing = 1.5.sp
                )

                Text(
                    if (muted) "MUTED" else "$volume / 15",
                    color = White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(8.dp))

            Slider(
                value = volume.toFloat(),
                onValueChange = {
                    volume = it.toInt().coerceIn(0, 15)
                    if (volume > 0) muted = false
                },
                valueRange = 0f..15f,
                steps = 14,
                modifier = Modifier.fillMaxWidth(),
                colors = SliderDefaults.colors(
                    thumbColor = White,
                    activeTrackColor = White,
                    inactiveTrackColor = Color(0xFF444444),
                    activeTickColor = Background,
                    inactiveTickColor = Gray
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("0", color = Gray, fontSize = 10.sp)
                Text("15", color = Gray, fontSize = 10.sp)
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Box(modifier = Modifier.weight(1f)) {
                    RemoteKey(
                        "−",
                        55,
                        modifier = Modifier.fillMaxWidth()
                    )

                    androidx.compose.foundation.clickable
                }

                Box(modifier = Modifier.weight(1f)) {
                    RemoteKey(
                        if (muted) "UNMUTE" else "MUTE",
                        55,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Box(modifier = Modifier.weight(1f)) {
                    RemoteKey(
                        "+",
                        55,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        // MEDIA CONTROLS

        Panel(title = "MEDIA CONTROL") {

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RemoteKey("◀◀", 55, modifier = Modifier.weight(1f))
                RemoteKey("▶ / II", 55, true, modifier = Modifier.weight(1f))
                RemoteKey("▶▶", 55, modifier = Modifier.weight(1f))
            }
        }

        Spacer(Modifier.height(28.dp))

        Text(
            "TV BOX REMOTE • VERSION 1.1",
            color = Color.DarkGray,
            fontSize = 9.sp,
            letterSpacing = 2.sp
        )

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
fun Panel(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                10.dp,
                RoundedCornerShape(25.dp),
                ambientColor = White.copy(alpha = 0.04f),
                spotColor = White.copy(alpha = 0.06f)
            )
            .background(
                PanelColor,
                RoundedCornerShape(25.dp)
            )
            .border(
                1.dp,
                Color(0xFF353535),
                RoundedCornerShape(25.dp)
            )
            .padding(16.dp)
    ) {
        Text(
            title,
            color = Gray,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )

        content()
    }
}

@Composable
fun RemoteKey(
    label: String,
    height: Int,
    highlighted: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(height.dp)
            .shadow(
                elevation = if (highlighted) 10.dp else 6.dp,
                shape = RoundedCornerShape(19.dp),
                ambientColor = White.copy(
                    alpha = if (highlighted) 0.13f else 0.05f
                ),
                spotColor = White.copy(
                    alpha = if (highlighted) 0.15f else 0.07f
                )
            )
            .background(
                if (highlighted) Color(0xFF303030)
                else ButtonColor,
                RoundedCornerShape(19.dp)
            )
            .border(
                if (highlighted) 1.3.dp else 1.dp,
                if (highlighted) Color(0xFF999999)
                else BorderColor,
                RoundedCornerShape(19.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            label,
            color = White,
            fontSize = if (label.length > 5) 10.sp else 19.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            lineHeight = 16.sp
        )
    }
}
