package org.psy.psy.presentation.screens.chat.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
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
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin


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
    onAttachmentClick: () -> Unit,
    recordingAmplitude: Float = 0.5f // Add this parameter to receive amplitude updates
) {
    Surface(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.ime)
            .fillMaxWidth(),
        color = Color.White,
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp).height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isRecording) {
                // Stop/Delete recording button
                Box(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.align(alignment = Alignment.CenterStart), verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onStopRecording,
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    Color(0xFFFFEBEE),
                                    shape = CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Stop Recording",
                                tint = Color(0xFFE53935),
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        // Recording duration
                        Text(
                            text = formatTime(recordingTime),
                            color = Color(0xFFE53935),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    }

                    RecordingWaveform(
                        amplitude = recordingAmplitude,
                        modifier = Modifier
                            .align(alignment = Alignment.Center)
                            .width(150.dp)
                            .height(40.dp)
                            .clipToBounds()
                    )

                    IconButton(
                        onClick = onSendRecording,
                        modifier = Modifier

                            .size(48.dp)
                            .align(alignment = Alignment.CenterEnd)
                            .background(
                                Color(0xFFAAD7D9),
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send Recording",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            } else {
                // Attachment button with circle background
                IconButton(
                    onClick = onAttachmentClick,
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            Color(0xFFF3F4F6),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Add,
                        contentDescription = "Attach",
                        tint = Color(0xFF6B7280),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                // Text input
                TextField(
                    value = messageText,
                    onValueChange = onMessageChange,
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text(
                            text = "Type here...",
                            color = Color(0xFF9CA3AF),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF1F2937),
                        unfocusedTextColor = Color(0xFF1F2937),
                        focusedContainerColor = Color(0xFFFCF9F2),
                        unfocusedContainerColor = Color(0xFFFCF9F2),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(24.dp),
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(Res.font.Inter))
                    )
                )

                Spacer(modifier = Modifier.width(4.dp))

                // Send/Mic button
                val isTextEmpty = messageText.isBlank()
                IconButton(
                    onClick = { if (isTextEmpty) onMicClick() else onSendClick() },
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            Color(0xFFAAD7D9),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = if (isTextEmpty) Icons.Default.Mic else Icons.Default.Send,
                        contentDescription = if (isTextEmpty) "Record Voice" else "Send Message",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

//@Composable
//private fun RecordingWaveform(amplitude: Float, modifier: Modifier = Modifier) {
//    val animatedAmplitude by animateFloatAsState(
//        targetValue = amplitude,
//        animationSpec = tween(durationMillis = 100)
//    )
//
//    Canvas(modifier = modifier) {
//        val barCount = 20
//        val barWidth = 4.dp.toPx()
//        val spacing = 3.dp.toPx()
//        val totalWidth = (barWidth + spacing) * barCount
//        val startX = (size.width - totalWidth) / 2
//
//        for (i in 0 until barCount) {
//            // Create wave pattern
//            val normalizedPosition = i.toFloat() / barCount
//            val wave = sin(normalizedPosition * PI * 4).toFloat()
//            val randomFactor = (0.7f + (i % 3) * 0.15f)
//            val barHeight = (size.height * 0.8f) * animatedAmplitude * randomFactor * abs(wave)
//
//            drawRoundRect(
//                color = PrimaryColor,
//                topLeft = Offset(
//                    x = startX + i * (barWidth + spacing),
//                    y = (size.height - barHeight) / 2
//                ),
//                size = Size(width = barWidth, height = maxOf(barHeight, 4.dp.toPx())),
//                cornerRadius = CornerRadius(barWidth / 2)
//            )
//        }
//    }
//}

//@Composable
//private fun RecordingWaveform(amplitude: Float, modifier: Modifier = Modifier) {
//    // Create infinitely repeating animation
//    val infiniteTransition = rememberInfiniteTransition()
//    val animatedAmplitude by infiniteTransition.animateFloat(
//        initialValue = 0.3f,
//        targetValue = 1f,
//        animationSpec = infiniteRepeatable(
//            animation = tween(durationMillis = 800, easing = LinearEasing),
//            repeatMode = RepeatMode.Reverse
//        )
//    )
//
//    Canvas(modifier = modifier) {
//        val barCount = 20
//        val barWidth = 4.dp.toPx()
//        val spacing = 3.dp.toPx()
//        val totalWidth = (barWidth + spacing) * barCount
//        val startX = (size.width - totalWidth) / 2
//
//        for (i in 0 until barCount) {
//            // Create wave pattern
//            val normalizedPosition = i.toFloat() / barCount
//            val wave = sin(normalizedPosition * PI * 4).toFloat()
//            val randomFactor = (0.7f + (i % 3) * 0.15f)
//            val barHeight = (size.height * 0.8f) * animatedAmplitude * randomFactor * abs(wave)
//
//            drawRoundRect(
//                color = PrimaryColor,
//                topLeft = Offset(
//                    x = startX + i * (barWidth + spacing),
//                    y = (size.height - barHeight) / 2
//                ),
//                size = Size(width = barWidth, height = maxOf(barHeight, 4.dp.toPx())),
//                cornerRadius = CornerRadius(barWidth / 2)
//            )
//        }
//    }
//}



@Composable
private fun RecordingWaveform(amplitude: Float, modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition()

    // Animate time for continuous wave motion
    val animatedTime by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Canvas(modifier = modifier) {
        val barCount = 20
        val barWidth = 4.dp.toPx()
        val spacing = 3.dp.toPx()
        val totalWidth = (barWidth + spacing) * barCount
        val startX = (size.width - totalWidth) / 2

        for (i in 0 until barCount) {
            // Create dynamic wave pattern for each bar
            val normalizedPosition = i.toFloat() / barCount

            // Multiple sine waves with different frequencies for varied heights
            val wave1 = sin(normalizedPosition * PI * 3 + animatedTime).toFloat()
            val wave2 = sin(normalizedPosition * PI * 5 - animatedTime * 1.5f).toFloat()
            val wave3 = sin(normalizedPosition * PI * 7 + animatedTime * 0.7f).toFloat()

            // Combine waves for natural-looking variation
            val combinedWave = (abs(wave1) * 0.5f + abs(wave2) * 0.3f + abs(wave3) * 0.2f)

            // Random factor for additional variation
            val randomFactor = (0.6f + (i % 4) * 0.1f)

            val barHeight = (size.height * 0.7f) * combinedWave * randomFactor

            drawRoundRect(
                color = PrimaryColor,
                topLeft = Offset(
                    x = startX + i * (barWidth + spacing),
                    y = (size.height - barHeight) / 2
                ),
                size = Size(width = barWidth, height = maxOf(barHeight, 6.dp.toPx())),
                cornerRadius = CornerRadius(barWidth / 2)
            )
        }
    }
}