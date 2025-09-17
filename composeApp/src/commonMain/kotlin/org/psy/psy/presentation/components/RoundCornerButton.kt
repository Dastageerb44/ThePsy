package org.psy.psy.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.SecondaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res
import psycmp.composeapp.generated.resources.Kalnia_Regular

@Composable
fun RoundCornerButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    width: Int = 200,
    height: Int = 50,
    backgroundColor: Color = SecondaryColor,
    textColor: Color = Color.White,
    isEnabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .width(width.dp)
            .border(width = 1.dp, color = Color.White, shape = RoundedCornerShape(25.dp))
            .shadow(2.dp, shape = RoundedCornerShape(25.dp))
            .height(height.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor,
            disabledContainerColor = backgroundColor.copy(alpha = 0.6f),
            disabledContentColor = textColor.copy(alpha = 0.6f),
        ),
        shape = RoundedCornerShape(25.dp),
        enabled = isEnabled,
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White,
            fontFamily = FontFamily(Font(Res.font.Inter)),
        )
    }
}