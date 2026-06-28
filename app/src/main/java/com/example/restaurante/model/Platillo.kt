package com.example.restaurante.model

/**
 * Representa un platillo del menú del restaurante.
 *
 * Se usa una "data class" porque un platillo es, esencialmente, un contenedor
 * de datos (nombre y precio). Kotlin nos genera automáticamente métodos útiles
 * como toString(), equals() y copy().
 *
 * @property nombre          Nombre del platillo, por ejemplo "Pastel de Choclo".
 * @property precioUnitario  Valor en dólares de UNA unidad del platillo.
 *
 * Ambas propiedades son "val" (inmutables) porque el precio y el nombre de un
 * platillo del menú no cambian durante el uso de la aplicación.
 */
data class Platillo(
    val nombre: String,
    val precioUnitario: Double
)
