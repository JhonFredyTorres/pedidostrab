package com.example.restaurante.model

/**
 * Representa una LÍNEA del pedido: la unión de un platillo con la cantidad
 * que el cliente pidió de ese platillo.
 *
 * Por ejemplo: 2 "Cazuela" sería una LineaPedido con platillo = Cazuela y
 * cantidad = 2.
 *
 * @property platillo  El platillo asociado a esta línea (su precio no cambia -> val).
 * @property cantidad  Cantidad pedida. Es "var" porque el mesero la modifica
 *                     mientras toma el pedido.
 */
class LineaPedido(
    val platillo: Platillo,
    var cantidad: Int = 0
) {

    /**
     * Calcula el subtotal de esta línea.
     * Subtotal = cantidad * precio unitario del platillo.
     *
     * @return el monto en dólares correspondiente a esta línea.
     */
    fun subtotal(): Double {
        return cantidad * platillo.precioUnitario
    }
}
