package com.example.proyecto_final.ui.theme


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@Composable
fun DetalleNotaTareaScreen(onBack: () -> Unit, onEdit: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Nota/Tarea") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                },
                actions = {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Default.Edit, contentDescription = "Editar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Título de la nota/tarea", style = MaterialTheme.typography.titleLarge)
            Text("Descripción completa de la nota o tarea.")
            Spacer(Modifier.height(12.dp))
            Text("Archivos adjuntos:", fontWeight = FontWeight.Bold)

            LazyRow {
                items(3) {
                    Card(
                        Modifier
                            .size(100.dp)
                            .padding(4.dp)
                    ) {
                        Icon(Icons.Default.Image, contentDescription = "Archivo")
                    }
                }
            }
        }
    }
}
