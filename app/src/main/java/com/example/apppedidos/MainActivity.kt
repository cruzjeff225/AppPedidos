package com.example.apppedidos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    // Precios
    private val PRECIO_HAMBURGUESA = 5.00
    private val PRECIO_HOTDOG = 3.00
    private val PRECIO_PIZZA = 7.00
    private val PRECIO_EXTRA_PAPAS = 2.00
    private val PRECIO_EXTRA_HELADO = 2.50
    private val PRECIO_EXTRA_BEBIDA = 1.50

    // Componentes UI
    private lateinit var rbHamburguesa: RadioButton
    private lateinit var rbHotDog: RadioButton
    private lateinit var rbPizza: RadioButton

    private lateinit var cbExtra1: CheckBox
    private lateinit var cbExtra2: CheckBox
    private lateinit var cbExtra3: CheckBox

    private lateinit var btnConfirmar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        rbHamburguesa = findViewById(R.id.rbHamburguesa)
        rbHotDog = findViewById(R.id.rbHotDog)
        rbPizza = findViewById(R.id.rbPizza)

        cbExtra1 = findViewById(R.id.cbExtra1)
        cbExtra2 = findViewById(R.id.cbExtra2)
        cbExtra3 = findViewById(R.id.cbExtra3)

        btnConfirmar = findViewById(R.id.btnConfirmarPedido)

        // Establecer selección exclusiva
        setExclusiveSelection()

        // Botón confirmar
        btnConfirmar.setOnClickListener {
            confirmarPedido()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Toolbar
        val toolbar: MaterialToolbar = findViewById(R.id.inicialToolbar)
        toolbar.title = "Bienvenido!"
        toolbar.setTitleTextColor(resources.getColor(android.R.color.white, theme))
    }

    private fun setExclusiveSelection() {
        val opciones = listOf(rbHamburguesa, rbHotDog, rbPizza)
        for (rb in opciones) {
            rb.setOnClickListener {
                opciones.forEach { it.isChecked = false }
                rb.isChecked = true
            }
        }
    }

    private fun confirmarPedido() {
        var total = 0.0
        var opcionPrincipal = "Ninguno"

        // Evaluar selección principal
        when {
            rbHamburguesa.isChecked -> {
                opcionPrincipal = rbHamburguesa.text.toString()
                total += PRECIO_HAMBURGUESA
            }
            rbHotDog.isChecked -> {
                opcionPrincipal = rbHotDog.text.toString()
                total += PRECIO_HOTDOG
            }
            rbPizza.isChecked -> {
                opcionPrincipal = rbPizza.text.toString()
                total += PRECIO_PIZZA
            }
        }

        // Extras seleccionados
        val extrasSeleccionados = ArrayList<String>()

        if (cbExtra1.isChecked) {
            extrasSeleccionados.add(cbExtra1.text.toString())
            total += PRECIO_EXTRA_PAPAS
        }
        if (cbExtra2.isChecked) {
            extrasSeleccionados.add(cbExtra2.text.toString())
            total += PRECIO_EXTRA_HELADO
        }
        if (cbExtra3.isChecked) {
            extrasSeleccionados.add(cbExtra3.text.toString())
            total += PRECIO_EXTRA_BEBIDA
        }

        // Enviar a reviewOrder por Intent
        val intent = Intent(this, reviewOrder::class.java)
        intent.putExtra("principalOpc", opcionPrincipal)
        intent.putStringArrayListExtra("extras", extrasSeleccionados)
        intent.putExtra("total", total)
        startActivity(intent)

    }
}
