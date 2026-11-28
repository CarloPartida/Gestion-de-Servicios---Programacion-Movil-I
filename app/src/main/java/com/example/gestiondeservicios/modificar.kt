package com.example.gestiondeservicios

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class modificar : AppCompatActivity() {
    private lateinit var NombreMod: EditText
    private lateinit var ApePaternoMod: EditText
    private lateinit var HoraMod: EditText
    private lateinit var LocalidadMod: EditText
    private lateinit var TipoDispMod: EditText
    private lateinit var ModeloMod: EditText
    private lateinit var PrecioMod: EditText
    private lateinit var FechaMod: EditText
    private lateinit var TelefonoMod: EditText
    private lateinit var PriorMod: EditText

    private lateinit var Anteriorbtn: Button
    private lateinit var Guardarbtn: Button
    private lateinit var Siguientebtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_modificar)

        NombreMod = findViewById<EditText>(R.id.modNombre)
        ApePaternoMod = findViewById<EditText>(R.id.modApepat)
        HoraMod = findViewById<EditText>(R.id.modHora)
        LocalidadMod = findViewById<EditText>(R.id.modLocalidad)
        TipoDispMod = findViewById<EditText>(R.id.modTipodisp)
        ModeloMod = findViewById<EditText>(R.id.modModelo)
        PrecioMod = findViewById<EditText>(R.id.modPrecio)
        FechaMod = findViewById<EditText>(R.id.modFecha)
        TelefonoMod = findViewById<EditText>(R.id.modTelefono)
        PriorMod = findViewById<EditText>(R.id.modPrioridad)

        Anteriorbtn = findViewById<Button>(R.id.btnanterior)
        Guardarbtn = findViewById<Button>(R.id.btnguardar)
        Siguientebtn = findViewById<Button>(R.id.btnsiguiente)

        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean
    {
        menuInflater.inflate(R.menu.menu,menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean
    {
        when (item.itemId)
        {
            R.id.opc1->
            {
                val reg = Intent(this, registro::class.java)
                startActivity(reg)
            }

            R.id.opc2->
            {
                val ver = Intent(this, mostrar::class.java)
                startActivity(ver)
            }

            R.id.opc3->
            {
                Toast.makeText(this,"Ya estas en esta pestaña", Toast.LENGTH_LONG).show()
                return true
            }

            R.id.opc4->
            {
                val eli = Intent(this, eliminar::class.java)
                startActivity(eli)
            }

            R.id.opc5->
            {

            }

            R.id.opc6->
            {
                val crea = Intent(this, creadores::class.java)
                startActivity(crea)
            }

            R.id.opc7->
            {
                val cont = Intent(this, contacto::class.java)
                startActivity(cont)
            }

        }
        return super.onOptionsItemSelected(item)
    }

}