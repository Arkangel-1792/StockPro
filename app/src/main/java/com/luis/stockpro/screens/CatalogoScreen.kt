package com.luis.stockpro.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.luis.stockpro.model.Producto
import com.luis.stockpro.viewmodel.StockViewModel

// Pantalla principal de catálogo de inventario
@Composable
fun CatalogoScreen(
    nombreOperario: String,
    viewModel: StockViewModel,
    onProductoClick: (Int) -> Unit,
    onReporteClick: () -> Unit
) {
    var verCritico by remember { mutableStateOf(false) }

    val listaProductos = if (verCritico) {
        viewModel.obtenerProductosEnRiesgo()
    } else {
        viewModel.productos
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onReporteClick) {
                Text("Reporte")
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Operario: $nombreOperario",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(onClick = { verCritico = false }) {
                    Text("Ver Todo")
                }

                Button(onClick = { verCritico = true }) {
                    Text("Stock Crítico")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(listaProductos) { producto ->
                    ProductoCard(
                        producto = producto,
                        onClick = { onProductoClick(producto.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductoCard(
    producto: Producto,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = producto.nombre,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Precio unitario: $${producto.precio}"
            )

            Text(
                text = "Stock actual: ${producto.stockActual}",
                color = if (producto.stockActual < 5) Color.Red else Color.Unspecified
            )
        }
    }
}