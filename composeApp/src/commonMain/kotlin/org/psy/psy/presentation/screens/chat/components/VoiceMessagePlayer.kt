package org.psy.psy.presentation.screens.chat.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.lexilabs.basic.sound.Audio
import app.lexilabs.basic.sound.AudioState
import app.lexilabs.basic.sound.ExperimentalBasicSound
import kotlinx.coroutines.delay
import org.psy.psy.utils.TimeProvider

@OptIn(ExperimentalBasicSound::class)
@Composable
fun VoiceMessagePlayer(
    url: String,
    duration: Long,
    isCurrentUser: Boolean
) {
    val audio = remember { Audio(url, false) }
    val audioState by audio.audioState.collectAsState()
    var progress by remember { mutableStateOf(0f) }
    var lastPlayTime by remember { mutableStateOf(0L) }
    var lastProgress by remember { mutableStateOf(0f) }

    DisposableEffect(Unit) {
        onDispose {
            audio.release()
        }
    }

    LaunchedEffect(audioState) {
        if (audioState is AudioState.PLAYING) {
            lastPlayTime = TimeProvider.currentTimeMillis()
            while (audioState is AudioState.PLAYING) {
                val elapsedTime = TimeProvider.currentTimeMillis() - lastPlayTime
                if (duration > 0) {
                    progress = lastProgress + (elapsedTime.toFloat() / duration.toFloat())
                }
                delay(100)
            }
        } else {
            lastProgress = progress
        }
    }

    val textColor = if (isCurrentUser) Color.White else Color.DarkGray

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.width(180.dp)
    ) {
        IconButton(onClick = {
            when (audioState) {
                is AudioState.PLAYING -> audio.pause()
                else -> audio.play()
            }
        }) {
            Icon(
                imageVector = if (audioState is AudioState.PLAYING) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = "Play/Pause",
                tint = textColor
            )
        }
        StaticWaveform(
            modifier = Modifier
                .height(30.dp)
                .weight(1f),
            isCurrentUser = isCurrentUser,
            progress = progress
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = formatTime(duration - (duration * progress).toLong()),
            color = textColor,
            fontSize = 12.sp
        )
    }
}

@Composable
fun StaticWaveform(
    modifier: Modifier = Modifier,
    isCurrentUser: Boolean,
    progress: Float // 0.0 to 1.0
) {
    val bars = remember { List(25) { (kotlin.math.sin(it * 0.4f) * 0.4f + 0.6f) } }
    val playedColor = if (isCurrentUser) Color.White else MaterialTheme.colorScheme.primary
    val unplayedColor = if (isCurrentUser) Color.White.copy(alpha = 0.6f) else Color.Gray.copy(alpha = 0.6f)

    Canvas(modifier = modifier.fillMaxSize()) {
        val barWidth = size.width / (bars.size * 2 - 1)
        val progressMark = (bars.size * progress).toInt()
        bars.forEachIndexed { index, height ->
            drawBar(
                color = if(index < progressMark) playedColor else unplayedColor,
                barWidth = barWidth,
                index = index,
                heightFraction = height,
                size = size
            )
        }
    }
}

private fun DrawScope.drawBar(color: Color, barWidth: Float, index: Int, heightFraction: Float, size: Size) {
    drawRoundRect(
        color = color,
        topLeft = Offset(x = index * barWidth * 2, y = size.height / 2 - (size.height / 2 * heightFraction)),
        size = Size(width = barWidth, height = size.height * heightFraction),
        cornerRadius = CornerRadius(barWidth / 2)
    )
}

private fun formatTime(timeInMillis: Long): String {
    val minutes = (timeInMillis / 1000) / 60
    val seconds = (timeInMillis / 1000) % 60
    return "${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}"
}
