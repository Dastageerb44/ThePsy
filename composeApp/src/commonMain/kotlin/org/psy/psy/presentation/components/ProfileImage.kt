package org.psy.psy.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import coil3.compose.rememberAsyncImagePainter

@Composable
fun ProfileImage(
    imageUrl: String?,
    fullName: String,
    modifier: Modifier = Modifier,
    size: Dp,
    backgroundColor: Color = Color.White,
) {
    if (!imageUrl.isNullOrEmpty()) {
        Image(
            painter = rememberAsyncImagePainter(imageUrl),
            contentDescription = fullName,
            modifier = modifier
                .size(size)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = modifier
                .size(size)
                .clip(CircleShape)
                .background(backgroundColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = fullName.trim().replace("Dr. ", "").take(2).uppercase(),
                color = Color.DarkGray,
                fontSize = (size.value / 3).sp
            )
        }
    }
}
