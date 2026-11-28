package com.example.gestiondeservicios

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class tarjeta : AppCompatActivity() {
    private val REQUEST_CALL=1
    private lateinit var NombreCard: TextView
    private lateinit var ApepatCard: TextView
    private lateinit var ApematCard: TextView
    private lateinit var LocalidadCard: TextView
    private lateinit var TipodispCard: TextView
    private lateinit var ModeloCard: TextView
    private lateinit var PrecioCard: TextView
    private lateinit var FechaCard: TextView
    private lateinit var TelefonoCard: TextView
    private lateinit var PriorCard: TextView
    private lateinit var MarcarCard: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        NombreCard = findViewById<TextView>(R.id.tarjNomb)
        ApepatCard = findViewById<TextView>(R.id.tarjApepat)
        ApematCard = findViewById<TextView>(R.id.tarjApemat)
        LocalidadCard = findViewById<TextView>(R.id.tarjLocalidad)
        TipodispCard = findViewById<TextView>(R.id.tarjDisp)
        ModeloCard = findViewById<TextView>(R.id.tarjModelo)
        PrecioCard = findViewById<TextView>(R.id.tarjPrecio)
        FechaCard = findViewById<TextView>(R.id.tarjFecha)
        TelefonoCard = findViewById<TextView>(R.id.tarjTelefono)
        PriorCard = findViewById<TextView>(R.id.tarjPrior)

        MarcarCard = findViewById<Button>(R.id.btnMarcar)

        MarcarCard.setOnClickListener { llamar() }

        setContentView(R.layout.activity_tarjeta)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun llamar() {
        TODO("Not yet implemented")
    }
}