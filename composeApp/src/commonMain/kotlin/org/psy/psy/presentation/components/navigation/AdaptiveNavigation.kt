package org.psy.psy.presentation.components.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.psy.psy.utils.getPlatform
import org.psy.psy.utils.Platform

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdaptiveNavigation(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val platform = getPlatform()
    
    when (platform) {
        Platform.WEB -> {
            // For web, use side navigation
            Row(modifier = modifier.fillMaxSize()) {
                SideNavigationDrawer(
                    currentRoute = currentRoute,
                    onNavigate = onNavigate
                )
                
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                ) {
                    content()
                }
            }
        }
        Platform.ANDROID, Platform.IOS -> {
            // For mobile platforms, use bottom navigation
            Scaffold(
                modifier = modifier.fillMaxSize(),
                bottomBar = {
                    BottomNavigationBar(
                        currentRoute = currentRoute,
                        onNavigate = onNavigate
                    )
                }
            ) { paddingValues ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    content()
                }
            }
        }
    }
}
