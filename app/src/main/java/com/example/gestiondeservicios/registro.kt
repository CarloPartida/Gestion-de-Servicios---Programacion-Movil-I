package com.example.gestiondeservicios

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

private val opcionesTipodisp = arrayOf("Selecciona el tipo", "Lenovo", "HP", "Thinkpad")
private val opcionesPrioridad = arrayOf("Selecciona la prioridad", "Baja", "Media", "Alta")

class registro : AppCompatActivity() {

    private lateinit var NombreReg: EditText
    private lateinit var ApePaternoReg: EditText
    private lateinit var HoraReg: EditText
    private lateinit var LocalidadReg: EditText
    private lateinit var TipoDispReg: Spinner
    private lateinit var ModeloReg: EditText
    private lateinit var PrecioReg: EditText
    private lateinit var FechaReg: EditText
    private lateinit var TelefonoReg: EditText
    private lateinit var PriorReg: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        NombreReg = findViewById<EditText>(R.id.regNombre)
        ApePaternoReg = findViewById<EditText>(R.id.regApepat)
        HoraReg = findViewById<EditText>(R.id.regHora)
        LocalidadReg = findViewById<EditText>(R.id.regLocalidad)
        ModeloReg = findViewById<EditText>(R.id.regModelo)
        PrecioReg = findViewById<EditText>(R.id.regPrecio)
        FechaReg = findViewById<EditText>(R.id.regFecha)
        TelefonoReg = findViewById<EditText>(R.id.regTelefono)

        TipoDispReg = findViewById(R.id.regTipodisp)
        //Crea el adaptador y vuelve el Array opcionesTipodisp visibles para el Spinner
        val adapter1 = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesTipodisp
        )
        //Define el diseño visual al desplegar las opciones
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        TipoDispReg.adapter = adapter1 //Se asigna el adaptador con su Spinner

        PriorReg = findViewById(R.id.regPrior)
        //Crea el adaptador y vuelve el Array opcionesPrioridad visibles para el Spinner
        val adapter2 = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesPrioridad
        )
        //Define el diseño visual al desplegar las opciones
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        PriorReg.adapter = adapter2 //Se asigna el adaptador con su Spinner

        val Guardar = findViewById<Button>(R.id.btnguardar)
        val Ver = findViewById<Button>(R.id.btnver)

        val toolbar: Toolbar=findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        Guardar.setOnClickListener { guardar() }
        Ver.setOnClickListener { ver() }

        setContentView(R.layout.activity_registro)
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
                Toast.makeText(this,"Ya estas en esta pestaña", Toast.LENGTH_LONG).show()
                return true
            }

            R.id.opc2->
            {
                val ver = Intent(this, mostrar::class.java)
                startActivity(ver)
            }

            R.id.opc3->
            {
                val mod = Intent(this, modificar::class.java)
                startActivity(mod)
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

    private fun ver() {
        TODO("Not yet implemented")
    }

    private fun guardar() {
        TODO("Not yet implemented")
    }
}