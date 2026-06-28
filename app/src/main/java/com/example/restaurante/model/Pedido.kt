package com.example.restaurante.model

/**
 * Representa el PEDIDO completo de la mesa.
 *
 * Internamente guarda una LISTA (colección) con todas las líneas del pedido.
 * Esta clase es el "cerebro" del negocio: sabe sumar los subtotales, calcular
 * la propina y entregar el total final. La Activity NO hace cálculos; solo le
 * pregunta a esta clase. Así separamos la lógica de la interfaz.
 */
class Pedido {

    // Lista mutable que almacena los datos de los platillos consumidos por la mesa.
    // Es "private" para que nadie modifique la lista por fuera sin control.
    private val lineas: MutableList<LineaPedido> = mutableListOf()

    // Indica si el cliente desea incluir la propina del 10%.
    // Es "var" porque cambia cuando el mesero activa/desactiva el Switch.
    var incluyePropina: Boolean = false

    companion object {
        // El porcentaje de propina es una constante del negocio (10%).
        const val PORCENTAJE_PROPINA: Double = 0.10
    }

    /**
     * Agrega una línea (un platillo con su cantidad) al pedido.
     */
    fun agregarLinea(linea: LineaPedido) {
        lineas.add(linea)
    }

    /**
     * Suma los subtotales de todas las líneas, SIN incluir propina.
     *
     * sumOf{} recorre la lista y va sumando el resultado de subtotal()
     * de cada línea. Es una forma corta y clara de recorrer una colección.
     */
    fun totalSinPropina(): Double {
        return lineas.sumOf { linea -> linea.subtotal() }
    }

    /**
     * Calcula el monto de la propina.
     * Si el cliente NO quiere propina, devuelve 0.
     */
    fun montoPropina(): Double {
        return if (incluyePropina) {
            totalSinPropina() * PORCENTAJE_PROPINA
        } else {
            0.0
        }
    }

    /**
     * Total final = total sin propina + monto de la propina.
     */
    fun totalConPropina(): Double {
        return totalSinPropina() + montoPropina()
    }
}
