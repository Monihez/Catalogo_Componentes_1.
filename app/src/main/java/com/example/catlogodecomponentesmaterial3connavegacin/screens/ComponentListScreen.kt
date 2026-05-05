package com.example.catlogodecomponentesmaterial3connavegacin.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.catlogodecomponentesmaterial3connavegacin.data.componentList
import com.example.catlogodecomponentesmaterial3connavegacin.model.ComponentItem

/**
 * Pantalla principal que muestra la lista de componentes de Material 3.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentListScreen(onItemClick: (ComponentItem) -> Unit) {
    // IA generated: Estructura principal de la pantalla de lista con Scaffold, TopBar y BottomBar
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Componentes M3") },
                actions = {
                    BadgedBox(
                        badge = { Badge { Text("3") } },
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notificaciones")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                    label = { Text("Buscar") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = { Text("Perfil") }
                )
            }
        }
    ) { paddingValues ->
        // IA generated: LazyColumn para mostrar eficientemente los 8 items del catálogo
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(componentList) { item ->
                ComponentRow(item = item, onClick = { onItemClick(item) })
            }
        }
    }
}

// IA generated: Composable para representar cada fila de la lista de forma sencilla y clara
@Composable
fun ComponentRow(item: ComponentItem, onClick: () -> Unit) {
    ListItem(
        modifier = Modifier.clickable { onClick() },
        headlineContent = { Text(item.name) },
        supportingContent = { Text(item.subtitle) },
        leadingContent = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        },
        trailingContent = {
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null)
        }
    )
}
