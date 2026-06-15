package com.luis.stockpro.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.luis.stockpro.model.Producto

class StockViewModel : ViewModel() {
    // Lista inicial de productos del inventario
    val productos = mutableStateListOf(
        Producto(1, "Filtro de aceite", "Filtro para mantenimiento preventivo de motor", 12.50, 10),
        Producto(2, "Aceite 15W40", "Galón de aceite para motores diésel", 28.75, 4),
        Producto(3, "Filtro de combustible", "Filtro principal para sistema de combustible", 18.00, 7),
        Producto(4, "Filtro de aire", "Filtro para ingreso de aire al motor", 22.30, 3),
        Producto(5, "Batería 12V", "Batería para vehículos livianos y maquinaria", 95.00, 2),
        Producto(6, "Pastillas de freno", "Juego de pastillas de freno delanteras", 35.40, 0)
    )

    fun obtenerProducto(id: Int): Producto? {
        return productos.find { it.id == id }
    }

    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val index = productos.indexOfFirst { it.id == id }

        if (index != -1 && nuevaCantidad >= 0) {
            val productoActual = productos[index]
            productos[index] = productoActual.copy(stockActual = nuevaCantidad)
        }
    }

    fun calcularValorTotalInventario(): Double {
        return productos.sumOf { it.precio * it.stockActual }
    }

    fun obtenerProductosEnRiesgo(): List<Producto> {
        return productos.filter { it.stockActual < 5 }
    }

    fun contarProductosSinStock(): Int {
        return productos.count { it.stockActual == 0 }
    }
}