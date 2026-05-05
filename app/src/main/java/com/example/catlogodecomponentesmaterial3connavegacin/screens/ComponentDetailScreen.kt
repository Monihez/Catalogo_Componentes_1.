package com.example.catlogodecomponentesmaterial3connavegacin.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.catlogodecomponentesmaterial3connavegacin.data.componentList

// IA generated: Pantalla de detalle que muestra la descripción y una demostración del componente seleccionado por su ID
/**
 * Pantalla de detalle que muestra la descripción y una demostración del componente.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDetailScreen(componentId: String?, onBack: () -> Unit) {
    // IA generated: Búsqueda del componente en la lista de datos usando el ID recibido
    val component = componentList.find { it.id == componentId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(component?.name ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        // IA generated: Uso de Icons.AutoMirrored para mejor soporte de idiomas RTL
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = component?.description ?: "No hay descripción disponible.",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(32.dp))

            // IA generated: Uso de HorizontalDivider (versión actualizada de Divider)
            HorizontalDivider()

            Spacer(modifier = Modifier.height(32.dp))

            Text(text = "Vista Previa", style = MaterialTheme.typography.titleMedium)

            Spacer(modifier = Modifier.height(16.dp))

            // IA generated: Selector de vista previa que carga el demo correspondiente al ID del componente
            when (componentId) {
                "appbars" -> AppBarsDemo()
                "badges" -> BadgesDemo()
                "bottomsheet" -> BottomSheetDemo()
                "buttons" -> ButtonsDemo()
                "card" -> CardDemo()
                "carousel" -> CarouselDemo()
                "chip" -> ChipsDemo()
                "dialog" -> DialogDemo()
                else -> Text("Demo no disponible")
            }
        }
    }
}

// IA generated: Demo simple de App Bars (BottomAppBar)
@Composable
fun AppBarsDemo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Top App Bar y Bottom App Bar:")
        Spacer(modifier = Modifier.height(8.dp))
        BottomAppBar {
            IconButton(onClick = { }) { Icon(Icons.Default.Menu, contentDescription = null) }
            Spacer(Modifier.weight(1f))
            FloatingActionButton(onClick = { }, containerColor = BottomAppBarDefaults.bottomAppBarFabColor) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    }
}

// IA generated: Demo simple de Badges usando BadgedBox
@Composable
fun BadgesDemo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        BadgedBox(badge = { Badge { Text("5") } }) {
            Icon(Icons.Default.Email, contentDescription = null)
        }
        Spacer(modifier = Modifier.width(24.dp))
        BadgedBox(badge = { Badge() }) {
            Icon(Icons.Default.Settings, contentDescription = null)
        }
    }
}

// IA generated: Demo de Bottom Sheet usando ModalBottomSheet y estado recordado
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetDemo() {
    var showSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()

    Button(onClick = { showSheet = true }) {
        Text("Abrir Bottom Sheet")
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState
        ) {
            Column(Modifier.padding(32.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Esta es una hoja inferior (Bottom Sheet)")
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { showSheet = false }) { Text("Cerrar") }
            }
        }
    }
}

// IA generated: Demo de diferentes tipos de botones (Button, Outlined, Icon, FAB)
@Composable
fun ButtonsDemo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Button(onClick = { }) { Text("Elevated Button") }
        OutlinedButton(onClick = { }) { Text("Outlined Button") }
        IconButton(onClick = { }) { Icon(Icons.Default.Favorite, contentDescription = null) }
        FloatingActionButton(onClick = { }) { Icon(Icons.Default.Add, contentDescription = null) }
    }
}

// IA generated: Demo simple de una Card de Material 3
@Composable
fun CardDemo() {
    Card(modifier = Modifier.size(width = 240.dp, height = 100.dp)) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Esto es una Tarjeta (Card)")
        }
    }
}

// IA generated: Demo de Carousel usando LazyRow para desplazamiento horizontal
@Composable
fun CarouselDemo() {
    val items = listOf("Elemento 1", "Elemento 2", "Elemento 3", "Elemento 4", "Elemento 5")
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(items) { item ->
            Card(modifier = Modifier.size(100.dp)) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(item)
                }
            }
        }
    }
}

// IA generated: Demo de FilterChip con estado de selección
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipsDemo() {
    var selected by remember { mutableStateOf(false) }
    FilterChip(
        selected = selected,
        onClick = { selected = !selected },
        label = { Text("Filtro Seleccionable") },
        leadingIcon = if (selected) {
            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) }
        } else null
    )
}

// IA generated: Demo de AlertDialog básico para mostrar mensajes críticos
@Composable
fun DialogDemo() {
    var showDialog by remember { mutableStateOf(false) }

    Button(onClick = { showDialog = true }) {
        Text("Mostrar Diálogo")
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) { Text("Aceptar") }
            },
            title = { Text("Atención") },
            text = { Text("Este es un ejemplo de AlertDialog básico.") }
        )
    }
}
