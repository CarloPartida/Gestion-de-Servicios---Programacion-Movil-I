package com.example.gestiondeservicios

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.jar.Manifest

class tarjeta : AppCompatActivity() {
    private val REQUEST_CALL=1
    private lateinit var NombreCard: TextView
    private lateinit var ApepatCard: TextView
    private lateinit var HoraCard: TextView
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
        setContentView(R.layout.activity_tarjeta)

        NombreCard = findViewById<TextView>(R.id.tarjNomb)
        ApepatCard = findViewById<TextView>(R.id.tarjApepat)
        HoraCard = findViewById<TextView>(R.id.tarjHora)
        LocalidadCard = findViewById<TextView>(R.id.tarjLocalidad)
        TipodispCard = findViewById<TextView>(R.id.tarjDisp)
        ModeloCard = findViewById<TextView>(R.id.tarjModelo)
        PrecioCard = findViewById<TextView>(R.id.tarjPrecio)
        FechaCard = findViewById<TextView>(R.id.tarjFecha)
        TelefonoCard = findViewById<TextView>(R.id.tarjTelefono)
        PriorCard = findViewById<TextView>(R.id.tarjPrior)

        MarcarCard = findViewById<Button>(R.id.btnMarcar)

        MarcarCard.setOnClickListener { llamar() }

        val posicion: Int
        posicion = intent.getIntExtra("pos",-1)
        val item = servicio.registroServicio[posicion];
        NombreCard.text = item.nombreDatos;
        ApepatCard.text = item.apePaDatos;
        HoraCard.text = item.horaDatos;
        LocalidadCard.text = item.localidadDatos;
        TipodispCard.text = item.tipoDispDatos;
        ModeloCard.text = item.modeloDatos;
        PrecioCard.text = item.precioDatos.toString();
        FechaCard.text = item.fechaDatos;
        TelefonoCard.text = item.telefonoDatos.toString();
        PriorCard.text = item.prioridadDatos;

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun llamar() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CALL_PHONE)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this,
                arrayOf(android.Manifest.permission.CALL_PHONE),
                REQUEST_CALL)
        }else
        {
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse(
                "tel:" + TelefonoCard.text.toString())
            startActivity(intent) }
    }
}