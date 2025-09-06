package com.example.apppedidos

import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class reviewOrder : AppCompatActivity() {

    // Mapa de imágenes
    private val imagenesPlatillos = mapOf(
        "Hamburguesa" to R.drawable.hamburguesa,
        "Hot Dog" to R.drawable.hotdog,
        "Pizza" to R.drawable.pizza
    )

    private val imagenesExtras = mapOf(
        "Papas Fritas" to R.drawable.papas,
        "Helado" to R.drawable.helado,
        "Bebida" to R.drawable.bebidas
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_review_order)

        val tvNombrePlatillo = findViewById<TextView>(R.id.tvNombrePlatillo)
        val imgPlatillo = findViewById<ImageView>(R.id.imgPlatillo)
        val extraContainer = findViewById<LinearLayout>(R.id.extraContainer)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        val principalOpc = intent.getStringExtra("principalOpc") ?: "Ninguno"
        val extras = intent.getStringArrayListExtra("extras") ?: arrayListOf()
        val total = intent.getDoubleExtra("total", 0.0)

        // Mostrar platillo principal e imagen
        tvNombrePlatillo.text = principalOpc
        imgPlatillo.setImageResource(imagenesPlatillos[principalOpc] ?: R.drawable.ic_launcher_foreground)


        // Mostrar extras y calcular el total
        extraContainer.removeAllViews()
        if (extras.isEmpty()) {
            val noExtrasText = TextView(this).apply {
                text = "Sin extras"
                textSize = 14f
                setPadding(8, 8, 8, 8)
            }
            extraContainer.addView(noExtrasText)
        } else {
            for (extra in extras) {
                val container = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    gravity = Gravity.CENTER
                    val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT)
                    params.weight = 1f
                    layoutParams = params
                    setPadding(8, 8, 8, 8)
                }

                val img = ImageView(this).apply {
                    layoutParams = LinearLayout.LayoutParams(64, 64)
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    setImageResource(imagenesExtras[extra] ?: R.drawable.ic_launcher_foreground)
                }

                val txt = TextView(this).apply {
                    text = extra
                    textSize = 14f
                    gravity = Gravity.CENTER
                }

                container.addView(img)
                container.addView(txt)
                extraContainer.addView(container)
            }
        }

        // Total
        tvTotal.text = "💵 Total: $${"%.2f".format(total)}"

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Botón de retroceso en Toolbar
        val toolbar: MaterialToolbar = findViewById(R.id.toolbarReview)
        toolbar.title = "Resumen de tu Pedido"
        toolbar.setTitleTextColor(resources.getColor(android.R.color.white, theme))
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }
}
