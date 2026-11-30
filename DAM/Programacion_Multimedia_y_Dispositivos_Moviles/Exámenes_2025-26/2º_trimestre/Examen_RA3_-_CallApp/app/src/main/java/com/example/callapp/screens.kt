package com.example.callapp

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainScreen(
    navController: NavController, viewModel: CallViewModel
) {
    val number by viewModel.phoneNumber.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 200.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier
            ) {
                Text(
                    text = number, modifier = Modifier.padding(vertical = 32.dp)
                )

                IconButton(
                    onClick = {
                        if (number.isNotEmpty()) {
                            scope.launch {
                                snackbarHostState.showSnackbar("Contact $number created")
                            }
                        }
                    },
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_person_add),
                        contentDescription = "person add"
                    )
                }
            }


            val buttons = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#")
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                for (fila in 0 until 4) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        for (columna in 0 until 3) {
                            val index = (fila * 3) + columna
                            val digit = buttons[index]

                            Button(
                                onClick = { viewModel.onDigitClick(digit) },
                                colors = ButtonDefaults.buttonColors(Color.LightGray),
                                modifier = Modifier
                                    .size(80.dp)
                                    .padding(4.dp)
                            ) {
                                Text(digit, fontSize = 24.sp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier.combinedClickable(
                            onClick = { viewModel.onDeleteClick() },
                        onLongClick = { viewModel.onClearClick() }),
                    contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(R.drawable.ic_backspace),
                        contentDescription = "Delete"
                    )
                }

                Button(
                    onClick = {
                        if (number.isNotEmpty()) {
                            navController.navigate("calling/$number")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                    modifier = Modifier
                        .size(80.dp)
                        .padding(4.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_call),

                        contentDescription = "call"
                    )
                }

                IconButton(
                    onClick = { navController.navigate("history") }, modifier = Modifier
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_menu_book),
                        contentDescription = "History"
                    )
                }


            }
        }
    }
}

@Composable
fun CallingScreen(
    navController: NavController, numberCall: String, viewModel: CallViewModel
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Cyan)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_person),
            contentDescription = "Person",
            modifier = Modifier
                .size(100.dp)
                .background(Color.Gray)

        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(text = "Calling...")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = numberCall)

        Spacer(
            modifier = Modifier.height(64.dp)
        )

        Button(
            onClick = {
                viewModel.saveCall(numberCall, CallType.OUTGOING)
                navController.popBackStack()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier
                .size(80.dp)
                .padding(4.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_call_end),
                tint = Color.White,
                contentDescription = "end call"
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    navController: NavController, viewModel: CallViewModel
) {
    val history by viewModel.callHistory.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text(
                    text = "Call History",
                )
            }, navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_back),
                        contentDescription = "Back"
                    )
                }
            })
        }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(history) { call ->
                HistoryItem(call) {
                    navController.navigate("calling/${call.phoneNumber}")
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun HistoryItem(call: Call, onClick: () -> Unit) {

    val (icon, iconTint) = when (call.type) {
        CallType.INCOMING -> Pair(painterResource(R.drawable.ic_call_received), Color.Green)
        CallType.OUTGOING -> Pair(painterResource(R.drawable.ic_call_made), Color.Blue)
        CallType.MISSED -> Pair(painterResource(R.drawable.ic_call_missed), Color.Red)
    }

    ListItem(modifier = Modifier.clickable { onClick() }, headlineContent = {
        Text(
            text = call.phoneNumber,
        )
    }, supportingContent = { Text(text = call.dateTime) }, leadingContent = {
        Icon(
            painter = icon,
            contentDescription = "",
            tint = iconTint,
        )
    })
}