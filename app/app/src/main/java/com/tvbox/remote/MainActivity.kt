
package com.tvbox.remote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF080808)
private val PanelBlack = Color(0xFF151515)
private val ButtonBlack = Color(0xFF202020)
private val White = Color(0xFFF5F5F5)
private val SoftWhite = Color(0xFFBDBDBD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RemoteScreen()
            }
        }
    }
}

@Composable
fun RemoteScreen() {
    var volume by remember { mutableIntStateOf(8) }
    var muted by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "REMOTE",
            color = White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 5.sp
        )

        Text(
            text = "UNIVERSAL CONTROLLER",
            color = SoftWhite,
            fontSize = 10.sp,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .background(Color.Gray, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "OFFLINE",
                color = SoftWhite,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Panel(title = "DIRECTIONAL CONTROL") {

            RemoteKey(
                label = "↑",
                height = 58,
                modifier = Modifier.width(76.dp)
            )

            Spacer(modifier = Modifier.height(7.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RemoteKey(
                    label = "←",
                    height = 58,
                    modifier = Modifier.width(76.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                RemoteKey(
                    label = "OK",
                    height = 58,
                    highlighted = true,
                    modifier = Modifier.width(86.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                RemoteKey(
                    label = "→",
                    height = 58,
                    modifier = Modifier.width(76.dp)
                )
            }

            Spacer(modifier = Modifier.height(7.dp))

            RemoteKey(
                label = "↓",
                height = 58,
                modifier = Modifier.width(76.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            RemoteKey(
                label = "⌂\nHOME",
                height = 65,
                modifier = Modifier.weight(1f)
            )

            RemoteKey(
                label = "↶\nBACK",
                height = 65,
                modifier = Modifier.weight(1f)
            )

            RemoteKey(
                label = "☰\nMENU",
                height = 65,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Panel(title = "TOUCHPAD") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF101010))
                    .border(
                        1.dp,
                        Color.DarkGray,
                        RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "◎",
                        color = SoftWhite,
                        fontSize = 35.sp
                    )
                    Text(
                        text = "TOUCH AREA",
                        color = SoftWhite,
                        fontSize = 10.sp,
                        letterSpacing = 2.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Panel(title = "VOLUME CONTROL") {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "VOLUME",
                    color = SoftWhite,
                    fontSize = 11.sp,
                    letterSpacing = 2.sp
                )

                Text(
                    text = if (muted) "MUTED" else "$volume / 15",
                    color = White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Slider(
                value = volume.toFloat(),
                onValueChange = {
                    volume = it.toInt().coerceIn(0, 15)
                    if (volume > 0) muted = false
                },
                valueRange = 0f..15f,
                steps = 14,
                colors = SliderDefaults.colors(
                    thumbColor = White,
                    activeTrackColor = White,
                    inactiveTrackColor = Color.DarkGray
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RemoteKey(
                    label = "−",
                    height = 55,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        volume = (volume - 1).coerceAtLeast(0)
                        muted = false
                    }
                )

                RemoteKey(
                    label = if (muted) "UNMUTE" else "MUTE",
                    height = 55,
                    modifier = Modifier.weight(1.4f),
                    onClick = {
                        muted = !muted
                    }
                )

                RemoteKey(
                    label = "+",
                    height = 55,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        volume = (volume + 1).coerceAtMost(15)
                        muted = false
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Panel(title = "NUMBER PAD") {
            val numbers = listOf(
                listOf("1", "2", "3"),
                listOf("4", "5", "6"),
                listOf("7", "8", "9"),
                listOf("*", "0", "#")
            )

            numbers.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { number ->
                        RemoteKey(
                            label = number,
                            height = 55,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(9.dp))
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Panel(title = "MEDIA CONTROL") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RemoteKey(
                    label = "⏮",
                    height = 58,
                    modifier = Modifier.weight(1f)
                )
                RemoteKey(
                    label = "▶ / ⏸",
                    height = 58,
                    highlighted = true,
                    modifier = Modifier.weight(1.3f)
                )
                RemoteKey(
                    label = "⏭",
                    height = 58,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RemoteKey(
                    label = "⏹ STOP",
                    height = 52,
                    modifier = Modifier.weight(1f)
                )
                RemoteKey(
                    label = "⏏",
                    height = 52,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Panel(title = "TEXT INPUT") {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = {
                    Text(
                        "Write something...",
                        color = Color.Gray
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    focusedBorderColor = White,
                    unfocusedBorderColor = Color.DarkGray,
                    cursorColor = White,
                    focusedContainerColor = Black,
                    unfocusedContainerColor = Black
                ),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            RemoteKey(
                label = "SEND",
                height = 52,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "TV BOX REMOTE  •  VERSION 1.0",
            color = Color.Gray,
            fontSize = 9.sp,
            letterSpacing = 2.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))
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
                elevation = 8.dp,
                shape = RoundedCornerShape(23.dp),
                ambientColor = Color.White.copy(alpha = 0.08f),
                spotColor = Color.White.copy(alpha = 0.08f)
            )
            .clip(RoundedCornerShape(23.dp))
            .background(PanelBlack)
            .border(
                1.dp,
                Color.White.copy(alpha = 0.12f),
                RoundedCornerShape(23.dp)
            )
            .padding(17.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            color = SoftWhite,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(17.dp))

        content()
    }
}

@Composable
fun RemoteKey(
    label: String,
    height: Int,
    highlighted: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val buttonColor =
        if (highlighted) Color(0xFF353535) else ButtonBlack

    Box(
        modifier = modifier
            .height(height.dp)
            .shadow(
                elevation = 5.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = Color.White.copy(alpha = 0.08f),
                spotColor = Color.White.copy(alpha = 0.08f)
            )
            .clip(RoundedCornerShape(16.dp))
            .background(buttonColor)
            .border(
                1.dp,
                Color.White.copy(alpha = 0.17f),
                RoundedCornerShape(16.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = White,
            fontSize = if (label.length > 5) 11.sp else 21.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 17.sp
        )
    }
}
