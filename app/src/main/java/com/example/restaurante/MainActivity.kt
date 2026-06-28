package com.example.restaurante

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurante.model.LineaPedido
import com.example.restaurante.model.Pedido
import com.example.restaurante.model.Platillo
import java.text.NumberFormat
import java.util.Locale

/**
 * Pantalla principal de la aplicación de toma de pedidos.
 *
 * Responsabilidades de esta clase:
 *  1. Mostrar la interfaz (activity_main.xml).
 *  2. Escuchar los eventos del usuario (cambios de cantidad y switch de propina).
 *  3. Pedirle al modelo (Pedido) que haga los cálculos.
 *  4. Mostrar los montos formateados como dólares en la pantalla.
 *
 * Los cálculos NO se hacen aquí: viven en las clases del paquete "model".
 */
class MainActivity : AppCompatActivity() {

    // Formateador de moneda estadounidense (ej: $15.00). Locale.US -> formato US$.
    private val formatoMoneda: NumberFormat = NumberFormat.getCurrencyInstance(Locale.US)

    // ---- Datos del negocio ----

    // Los dos platillos del menú con su precio fijo (val porque no cambian).
    private val pastelDeCholo = Platillo("Pastel de Choclo", 15.0)
    private val cazuela = Platillo("Cazuela", 10.0)

    // Una línea de pedido por cada platillo. La cantidad inicia en 0.
    private val lineaPastel = LineaPedido(pastelDeCholo)
    private val lineaCazuela = LineaPedido(cazuela)

    // El pedido de la mesa, que agrupa ambas líneas.
    private val pedido = Pedido()

    // ---- Referencias a las vistas de la pantalla ----
    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var switchPropina: Switch
    private lateinit var tvTotalSinPropina: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalConPropina: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Agregamos las dos líneas a la lista interna del pedido.
        pedido.agregarLinea(lineaPastel)
        pedido.agregarLinea(lineaCazuela)

        enlazarVistas()
        configurarEventos()
        actualizarMontos() // Mostramos los valores iniciales ($0.00).
    }

    /**
     * Conecta cada variable con su vista del layout usando su id.
     */
    private fun enlazarVistas() {
        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        switchPropina = findViewById(R.id.switchPropina)
        tvTotalSinPropina = findViewById(R.id.tvTotalSinPropina)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalConPropina = findViewById(R.id.tvTotalConPropina)
    }

    /**
     * Registra los eventos del usuario:
     *  - TextChanged: cuando cambia la cantidad de un platillo.
     *  - CheckedChange: cuando se activa/desactiva la propina.
     */
    private fun configurarEventos() {

        // Evento TextChanged para la cantidad de "Pastel de Choclo".
        etCantidadPastel.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                lineaPastel.cantidad = leerCantidad(etCantidadPastel)
                actualizarMontos()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Evento TextChanged para la cantidad de "Cazuela".
        etCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                lineaCazuela.cantidad = leerCantidad(etCantidadCazuela)
                actualizarMontos()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Evento CheckedChange para el Switch de la propina.
        switchPropina.setOnCheckedChangeListener { _, estaActivada ->
            pedido.incluyePropina = estaActivada
            actualizarMontos()
        }
    }

    /**
     * Lee la cantidad escrita en un EditText y la convierte a número entero.
     * Si el campo está vacío o tiene un texto inválido, devuelve 0
     * (toIntOrNull() evita que la app se caiga).
     */
    private fun leerCantidad(editText: EditText): Int {
        return editText.text.toString().toIntOrNull() ?: 0
    }

    /**
     * Recalcula todos los montos y los muestra en pantalla, ya formateados
     * como dólares. Se llama cada vez que ocurre un evento del usuario.
     */
    private fun actualizarMontos() {
        // Subtotales por platillo.
        tvSubtotalPastel.text = formatoMoneda.format(lineaPastel.subtotal())
        tvSubtotalCazuela.text = formatoMoneda.format(lineaCazuela.subtotal())

        // Totales del pedido.
        tvTotalSinPropina.text = formatoMoneda.format(pedido.totalSinPropina())
        tvMontoPropina.text = formatoMoneda.format(pedido.montoPropina())
        tvTotalConPropina.text = formatoMoneda.format(pedido.totalConPropina())
    }
}
