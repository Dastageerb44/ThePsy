package org.psy.psy.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.utils.Language
import org.psy.psy.utils.LanguageManager
import org.psy.psy.utils.localizedString
import org.psy.psy.utils.LocalizedStrings
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageDropdown(
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val currentLanguage by LanguageManager.currentLanguage.collectAsState()
    
    Box(modifier = modifier) {
        // Dropdown trigger
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(8.dp))
                .background(Color.White)
                .clickable { expanded = true }
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = currentLanguage.displayName,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF374151),
                fontFamily = FontFamily(Font(Res.font.Inter))
            )
            
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = Color(0xFF6B7280),
                modifier = Modifier.size(16.dp)
            )
        }
        
        // Dropdown menu
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(Color.White)
                .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(8.dp))
        ) {
            Language.entries.forEach { language ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = language.displayName,
                            fontSize = 12.sp,
                            fontWeight = if (language == currentLanguage) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (language == currentLanguage) PrimaryColor else Color(0xFF374151),
                            fontFamily = FontFamily(Font(Res.font.Inter))
                        )
                    },
                    onClick = {
                        LanguageManager.setLanguage(language)
                        expanded = false
                    },
                    modifier = Modifier.background(
                        if (language == currentLanguage) Color(0xFFFBF9F1) else Color.Transparent
                    )
                )
            }
        }
    }
}