package com.example.room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.example.room.ui.theme.RoomTheme
import kotlin.collections.filter

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        setContent {
            RoomTheme {
                var showDialog by remember { mutableStateOf(false) }

                var name by remember { mutableStateOf("") }

                var phone by remember { mutableStateOf("") }


                var filter by remember { mutableStateOf("") }

                var editingContact by remember { mutableStateOf<ContactTable?>(null) }



                val data by mainViewModel.data.observeAsState(emptyList())



                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = "Contact",
                                    fontSize = 30.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        )
                    },
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = { showDialog = true }
                        ) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
                        }
                    },
                    floatingActionButtonPosition = FabPosition.End,
                )
                { paddingValues ->
                    Column(
                        modifier = Modifier
                            .padding(paddingValues)
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {


                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp),
                            value = filter,
                            onValueChange = {filter = it},
                            label = { Text(text = "Search by name or number") },
                        )

                        Spacer(modifier = Modifier.height(8.dp))



                        //list


                            val filterlist = filterNotes(data,filter)

                        if (filter == ""){
                            LazyColumn {
                                items(data) { item ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(10.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().padding(10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column() {
                                                Text(
                                                    text = item.name,
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Medium
                                                )

                                                Text(
                                                    text = item.phone,
                                                    fontSize = 15.sp,
                                                    fontWeight = FontWeight.Normal
                                                )
                                            }

                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                            ) {
                                                IconButton(onClick = {
                                                    editingContact = item               // Track the contact being edited
                                                    name = item.name                    // Pre-fill dialog fields
                                                    phone = item.phone
                                                    showDialog = true
                                                }) {
                                                    Icon(
                                                        imageVector = Icons.Default.Edit,
                                                        contentDescription = null
                                                    )
                                                }

                                                Spacer(Modifier.width(5.dp))

                                                IconButton(onClick = {mainViewModel.deleteContact(item.id)}) {
                                                    Icon(
                                                        imageVector = Icons.Default.Delete,
                                                        contentDescription = null
                                                    )

                                                    Spacer(modifier = Modifier.width(10.dp))
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }else {
                            LazyColumn {
                                items(filterlist) { item ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(10.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().padding(10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column() {
                                                Text(
                                                    text = item.name,
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Medium
                                                )

                                                Text(
                                                    text = item.phone,
                                                    fontSize = 15.sp,
                                                    fontWeight = FontWeight.Normal
                                                )
                                            }

                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                            ) {
                                                IconButton(onClick = {
                                                    editingContact = item               // Track the contact being edited
                                                    name = item.name                    // Pre-fill dialog fields
                                                    phone = item.phone
                                                    showDialog = true
                                                }) {
                                                    Icon(
                                                        imageVector = Icons.Default.Edit,
                                                        contentDescription = null
                                                    )
                                                }

                                                Spacer(Modifier.width(5.dp))

                                                IconButton(onClick = {mainViewModel.deleteContact(item.id)}) {
                                                    Icon(
                                                        imageVector = Icons.Default.Delete,
                                                        contentDescription = null
                                                    )

                                                    Spacer(modifier = Modifier.width(10.dp))
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }


                        //Dialog Box
                        if (showDialog) {
                            AlertDialog(
                                onDismissRequest = { showDialog = false },
                                title = { Text(if (editingContact == null) "Add Contact" else "Edit Contact") },
                                text = {

                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {

                                        OutlinedTextField(
                                            value = name,
                                            onValueChange = { name = it
                                                           },
                                            placeholder = { Text("Name") },
                                            singleLine = true,
                                            modifier = Modifier.fillMaxWidth()
                                        )

                                        Spacer(modifier = Modifier.height(8.dp))

                                        OutlinedTextField(
                                            value = phone,
                                            onValueChange = { phone = it },
                                            placeholder = { Text("Phone") },
                                            singleLine = true,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }


                                },
                                confirmButton = {
                                    TextButton(onClick = {
                                        if (editingContact == null) {
                                            // Add new
                                            mainViewModel.addContact(
                                                ContactTable(name = name, phone = phone)
                                            )
                                        } else {
                                            // Update existing
                                            mainViewModel.update(
                                                editingContact!!.copy(name = name, phone = phone)
                                            )
                                        }

                                        // Reset dialog state
                                        showDialog = false
                                        editingContact = null
                                        name = ""
                                        phone = ""
                                    }) {
                                        Text("Save")
                                    }
                                },
                                dismissButton = {
                                    TextButton(onClick = {
                                        // Handle Cancel
                                        showDialog = false
                                        editingContact = null
                                        name = ""
                                        phone = ""

                                    }) {
                                        Text("Cancel")
                                    }
                                }
                            )
                        }

                    }

                }
            }
        }
    }
}

fun filterNotes(notes: List<ContactTable>, keyword: String): List<ContactTable> {
    return notes.filter {
        it.name.contains(keyword, ignoreCase = true) ||
                it.phone.contains(keyword, ignoreCase = true)
    }
}