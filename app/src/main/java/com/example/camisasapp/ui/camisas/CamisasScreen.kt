package com.example.camisasapp.ui.camisas

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.camisasapp.data.CamisaResponseDto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CamisasScreen(
    navController: NavController,
    viewModel: CamisasViewModel = hiltViewModel()
) {
    val camisas by viewModel.camisas.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val context = LocalContext.current

    // Efecto para mostrar errores en un Toast
    LaunchedEffect(error) {
        error?.let { Toast.makeText(context, it, Toast.LENGTH_LONG).show() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listado de Camisas") },
                actions = {
                    // Botón para refrescar la lista
                    IconButton(onClick = { viewModel.loadCamisas() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refrescar")
                    }
                    // Botón para añadir una nueva camisa
                    IconButton(onClick = { /* TODO: Abrir diálogo para CREAR */ }) {
                        Icon(Icons.Default.Add, contentDescription = "Añadir Camisa")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(camisas) { camisa ->
                        CamisaItem(
                            camisa = camisa,
                            onEdit = { /* TODO: Abrir diálogo para EDITAR */ },
                            onDelete = { /* TODO: Llamar a la función de eliminar en el ViewModel */ }
                        )
                    }
                }
            }
        }
    }
}
