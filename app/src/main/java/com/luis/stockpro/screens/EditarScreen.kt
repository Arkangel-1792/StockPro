package com.luis.stockpro.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.luis.stockpro.viewmodel.StockViewModel

// Pantalla para actualización de stock
@Composable
fun EditarScreen(
    productoId: Int,
    viewModel: StockViewModel,
    onGuardarVolver: () -> Unit
) {
    val producto = viewModel.obtenerProducto(productoId)

    if (producto == null) {
        Text("Producto no encontrado")
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = producto.descripcion)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Stock actual: ${producto.stockActual}",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    viewModel.actualizarStock(
                        producto.id,
                        producto.stockActual - 1
                    )
                },
                enabled = producto.stockActual > 0
            ) {
                Text("-1")
            }

            Button(
                onClick = {
                    viewModel.actualizarStock(
                        producto.id,
                        producto.stockActual + 1
                    )
                }
            ) {
                Text("+1")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onGuardarVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar y Volver")
        }
    }
}
