import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.presentation.components.TabSelector
import org.psy.psy.ui.theme.PrimaryColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun PatientJournalTrackerScreen(
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) } // 0 = Daily, 1 = Weekly
    var journalTitle by remember { mutableStateOf("") }
    var journalContent by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        TabSelector(
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it },
            tabTitles = listOf("Today's Journal", "Weekly Report")
        )

        Spacer(modifier = Modifier.height(32.dp))

        if (selectedTab == 0) {
            // Daily Journal content
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Daily Journaling",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF374151),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Write about anything you want",
                    fontSize = 16.sp,
                    color = Color(0xFF6B7280),
                    fontFamily = FontFamily(Font(Res.font.Inter))
                )

                Spacer(modifier = Modifier.height(30.dp))

                OutlinedTextField(
                    value = journalTitle,
                    onValueChange = { journalTitle = it },
                    placeholder = {
                        Text(
                            text = "I had a great day",
                            color = Color(0xFF9CA3AF),
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                        )
                    },
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(56.dp) // Same height as login screen text fields
                            .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors =
                        OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = Color(0xFFE5E7EB),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                        ),
                    singleLine = true,
                )

                OutlinedTextField(
                    value = journalContent,
                    onValueChange = { journalContent = it },
                    placeholder = {
                        Text(
                            text = "Write your thoughts here..",
                            color = Color(0xFF9CA3AF),
                            fontFamily = FontFamily(Font(Res.font.Inter)),
                        )
                    },
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.3f) // 30% of screen height
                            .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors =
                        OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryColor,
                            unfocusedBorderColor = Color(0xFFE5E7EB),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                        ),
                )

                Spacer(modifier = Modifier.height(30.dp))

                RoundCornerButton(
                    text = "Update Journal",
                    onClick = { /* TODO: Implement update logic */ },
                    width = 145,
                    backgroundColor = PrimaryColor
                )

            }
        } else {
            // Weekly Journal content
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Weekly Journal Content")
            }
        }
    }
}
