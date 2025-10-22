import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.koin.compose.koinInject
import org.psy.psy.domain.model.Journal
import org.psy.psy.presentation.components.CustomTextFieldWithLabel
import org.psy.psy.presentation.components.RoundCornerButton
import org.psy.psy.presentation.components.TabSelector
import org.psy.psy.presentation.screens.patient.journal.JournalTrackerViewModel
import org.psy.psy.ui.theme.PrimaryColor
import org.psy.psy.ui.theme.WhiteColor
import psycmp.composeapp.generated.resources.Inter
import psycmp.composeapp.generated.resources.Res

@Composable
fun PatientJournalTrackerScreen(
    modifier: Modifier = Modifier,
    onBackPress: () -> Unit
) {
    val viewModel: JournalTrackerViewModel = koinInject()
    var selectedTab by remember { mutableStateOf(0) } // 0 = Daily, 1 = Weekly
    var journalTitle by remember { mutableStateOf("") }
    var journalDescription by remember { mutableStateOf("") }

    val uiState by viewModel.uiState.collectAsState()

    var showMenu by remember { mutableStateOf(false) }
    var selectedJournal by remember { mutableStateOf<Journal?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }



    LaunchedEffect(uiState.journalSaved) {
        if (uiState.journalSaved) {
            selectedTab = 1
            viewModel.journalSavedHandled()
        }
    }

    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.getJournals()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        IconButton(
            onClick = onBackPress,
            modifier = Modifier
        ) {
            Icon(
                Icons.AutoMirrored.Default.ArrowBackIos,
                contentDescription = "Close",
                tint = Color.Gray
            )
        }


        Spacer(modifier = Modifier.height(8.dp))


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
                            .height(70.dp) // Same height as login screen text fields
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
                    value = journalDescription,
                    onValueChange = { journalDescription = it },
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
                            .fillMaxHeight(0.4f) // 30% of screen height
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




                Box(modifier = Modifier.fillMaxWidth()) {

                    if (uiState.isLoading) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Color(0xFF82CFCF))
                        }
                    } else {
                        RoundCornerButton(
                            modifier = Modifier.align(Alignment.Center),
                            text = "Update",
                            onClick = {
                                viewModel.addJournal(journalTitle, journalDescription)
                                journalTitle = ""
                                journalDescription = ""
                            },
                            width = 145,
                            backgroundColor = PrimaryColor
                        )
                    }
                }

            }
        } else {
            // Weekly Journal content
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(uiState.journals) { journal ->
                    JournalCardItem(
                        journal = journal,
                        onEditClick = {
                            selectedJournal = journal
                            showEditDialog = true
                        },
                        onDeleteClick = {
                            journalId ->
                            viewModel.deleteJournal(journalId)
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
                item {
                    if (!uiState.allJournalsLoaded) {
                        Button(
                            onClick = {
                                viewModel.loadMoreJournals()
                            },
                            enabled = true,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = WhiteColor, // White background
                                contentColor = PrimaryColor, // Primary color text
                                disabledContainerColor = Color(0xFFE5E7EB),
                                disabledContentColor = Color(0xFF9CA3AF)
                            ),
                            shape = RoundedCornerShape(24.dp), // Rounded corners
                            modifier = Modifier
                                .height(48.dp)
                                .widthIn(min = 120.dp)
                                .border(
                                    width = 1.dp,
                                    color = PrimaryColor,
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .shadow(
                                    elevation = 4.dp,
                                    shape = RoundedCornerShape(24.dp)
                                )
                        ) {
                            Text(
                                text = "Submit",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                fontFamily = FontFamily(Font(Res.font.Inter))
                            )
                        }
                    }
                }
            }
        }

        if (showEditDialog) {
            selectedJournal?.let {
                EditJournalDialog(
                    journal = it,
                    onDismiss = { showEditDialog = false },
                    onUpdate = { journal ->
                        viewModel.updateJournal(journal)
                        showEditDialog = false
                    }
                )
            }
        }


    }
}

@Composable
fun JournalCardItem(
    journal: Journal,
    onEditClick: () -> Unit,
    onDeleteClick: (String) -> Unit
) {
    var expandedMenu by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    journal.title,
                    color = WhiteColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Box {
                    Icon(
                        Icons.Outlined.MoreVert,
                        contentDescription = "More options",
                        tint = WhiteColor,
                        modifier = Modifier.size(32.dp).clickable(onClick = {
                            expandedMenu = !expandedMenu
                        })
                    )
                    DropdownMenu(
                        modifier = Modifier.background(color = Color.White),
                        expanded = expandedMenu,
                        onDismissRequest = { expandedMenu = false }
                    ) {
                        DropdownMenuItem(
                            modifier = Modifier.background(color = Color.White),
                            text = { Text("Edit") }, onClick = {
                                onEditClick()
                                expandedMenu = false
                            })
                        DropdownMenuItem(text = { Text("Delete") }, onClick = {
                            onDeleteClick(journal.id)
                            expandedMenu = false
                        })
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(journal.description, color = WhiteColor, fontSize = 14.sp, lineHeight = 20.sp)
        }
    }
}

@Composable
fun EditJournalDialog(
    journal: Journal,
    onDismiss: () -> Unit,
    onUpdate: (Journal) -> Unit
) {
    var title by remember { mutableStateOf(journal.title) }
    var description by remember { mutableStateOf(journal.description) }

    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp).background(color = Color.White)) {
                Text("Edit Journal", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(16.dp))
                CustomTextFieldWithLabel(
                    value = title,
                    onValueChange = { title = it },
                    label = "Title",
                    placeholder = "Title here..."
                )
                Spacer(modifier = Modifier.height(8.dp))
                CustomTextFieldWithLabel(
                    value = description,
                    onValueChange = { description = it },
                    label = "Description",
                    placeholder = "Description...."
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    RoundCornerButton(
                        text = "Update",
                        onClick = {
                            onUpdate(
                                journal.copy(
                                    title = title,
                                    description = description
                                )
                            )
                        })
                }
            }
        }
    }
}
