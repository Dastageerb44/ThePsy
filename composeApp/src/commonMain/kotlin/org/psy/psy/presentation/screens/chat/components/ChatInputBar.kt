package org.psy.psy.presentation.screens.chat.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.theolm.record.RecordState

@Composable
fun ChatInputBar(
    isRecording: Boolean,
    recordingTime: Long,
    messageText: String,
    onMessageChange: (String) -> Unit,
    onSendClick: () -> Unit,
    onMicClick: () -> Unit,
    onStopRecording: () -> Unit,
    onSendRecording: () -> Unit,
    onAttachmentClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp).height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isRecording) {
                IconButton(onClick = onStopRecording) {
                    Icon(Icons.Default.Delete, contentDescription = "Stop Recording", tint = Color.Red)
                }
                Text(formatTime(recordingTime), color = Color.Red, fontWeight = FontWeight.Bold)
                IconButton(onClick = onSendRecording, modifier = Modifier.clip(CircleShape).background(MaterialTheme.colorScheme.primary)) {
                    Icon(Icons.Default.Send, contentDescription = "Send Recording", tint = Color.White)
                }
            } else {
                IconButton(onClick = onAttachmentClick) {
                    Icon(Icons.Outlined.Add, contentDescription = "Attach File")
                }
                TextField(
                    value = messageText,
                    onValueChange = onMessageChange,
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Type here...") },
                    shape = RoundedCornerShape(24.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                val isTextEmpty = messageText.isBlank()
                IconButton(
                    onClick = { if (isTextEmpty) onMicClick() else onSendClick() },
                    modifier = Modifier.size(48.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary)
                ) {
                    Icon(
                        imageVector = if(isTextEmpty) Icons.Default.Mic else Icons.Default.Send,
                        contentDescription = if(isTextEmpty) "Record Voice" else "Send Message",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun RecordingWaveform(amplitude: Float, modifier: Modifier = Modifier) {
    val animatedAmplitude by animateFloatAsState(targetValue = amplitude, animationSpec = tween(durationMillis = 500))

    Canvas(modifier = modifier) {
        val barWidth = size.width / 50
        val maxBars = 50
        for (i in 0 until maxBars) {
            val barHeight = (size.height / 2) * (animatedAmplitude * (i.toFloat() / maxBars))
            drawRoundRect(
                color = Color.Red,
                topLeft = Offset(x = i * barWidth, y = size.height / 2 - barHeight / 2),
                size = Size(width = barWidth, height = barHeight),
                cornerRadius = CornerRadius(barWidth / 2)
            )
        }
    }
}

private fun formatTime(timeInMillis: Long): String {
    val seconds = (timeInMillis / 1000) % 60
    val minutes = (timeInMillis / (1000 * 60)) % 60
    return "%02d:%02d".format(minutes, seconds)
}
