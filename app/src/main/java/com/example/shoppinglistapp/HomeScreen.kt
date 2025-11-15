package com.example.shoppinglistapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.Star
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(navController: NavController, viewModel: ShoppingViewModel) {
    val items by viewModel.allItems.observeAsState(emptyList())

    Box(Modifier.fillMaxSize()) {

        Scaffold(
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        viewModel.addItem(
                            name = "New Item ${System.currentTimeMillis()}",
                            date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                        )
                    },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(Icons.Default.Add, "Add")
                }
            }
        ) { padding ->
            LazyColumn(Modifier.padding(padding)) {
                items(items) { item ->
                    ShoppingItemCard(item) { viewModel.toggleImportant(item) }
                }
            }
        }

        // ⭐ Important Screen Button - NOW INSIDE BOX SO ALIGN WORKS
        IconButton(
            onClick = { navController.navigate(Screen.Important.route) },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .background(Color(0x66000000), CircleShape)
        ) {
            Icon(Icons.Default.Star, contentDescription = "Important", tint = Color.Yellow)
        }
    }
}


@Composable
fun ShoppingItemCard(item: ShoppingItem, onToggle: () -> Unit) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(item.name, fontWeight = FontWeight.Bold)
                Text("Date: ${item.date}", style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Toggle important",
                    tint = if (item.important) Color(0xFFFFD700) else Color.White   // Gold or White
                )
            }

        }
    }
}
