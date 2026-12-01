package com.example.gestiondeservicios

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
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
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import kotlin.jvm.java

import servicio.registroServicio
import datos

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
    private lateinit var guardarReg: Button
    private lateinit var verReg: Button
    private val opcionesTipodisp = arrayOf("Selecciona el tipo", "PC", "Laptop", "Tablet")
    private val opcionesPrioridad = arrayOf("Selecciona la prioridad", "Baja", "Media", "Alta")

    lateinit var archivo: SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)

        NombreReg = findViewById<EditText>(R.id.regNombre)
        ApePaternoReg = findViewById<EditText>(R.id.regApepat)
        HoraReg = findViewById<EditText>(R.id.regHora)
        LocalidadReg = findViewById<EditText>(R.id.regLocalidad)
        ModeloReg = findViewById<EditText>(R.id.regModelo)
        PrecioReg = findViewById<EditText>(R.id.regPrecio)
        FechaReg = findViewById<EditText>(R.id.regFecha)
        TelefonoReg = findViewById<EditText>(R.id.regTelefono)

        guardarReg = findViewById<Button>(R.id.regGuardar)
        verReg = findViewById<Button>(R.id.regVer)

        TipoDispReg = findViewById<Spinner>(R.id.regTipodisp)
        PriorReg = findViewById<Spinner>(R.id.regPrior)

        guardarReg.setOnClickListener { guardar() }
        verReg.setOnClickListener { ver() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        archivo = getSharedPreferences("sesion", Context.MODE_PRIVATE)

        //Crea el adaptador y vuelve el Array opcionesTipodisp visibles para el Spinner
        val adapter1 = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesTipodisp
        )
        //Define el diseño visual al desplegar las opciones
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        TipoDispReg.adapter = adapter1 //Se asigna el adaptador con su Spinner

        //Crea el adaptador y vuelve el Array opcionesPrioridad visibles para el Spinner
        val adapter2 = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesPrioridad
        )
        //Define el diseño visual al desplegar las opciones
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        PriorReg.adapter = adapter2 //Se asigna el adaptador con su Spinner

        val toolbar: Toolbar=findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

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
                if (archivo.contains("id_usuario")){
                    //Remueve la key de id usuario si la variable Archivo la contiene
                    val editor = archivo.edit()
                    editor.remove("id_usuario")
                    editor.commit()
                }
                val x = Intent(this, iniciosesion::class.java)
                startActivity(x)
                finish()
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
        val mostrar = Intent(this, mostrar::class.java);
        startActivity(mostrar);
    }

    private fun guardar() {
        val nomDats = NombreReg.text.toString()
        val apePDats = ApePaternoReg.text.toString()
        val horaDats = HoraReg.text.toString()
        val localiDats = LocalidadReg.text.toString()
        val tipoDats = TipoDispReg.selectedItem.toString()
        val modDats = ModeloReg.text.toString()
        val fecDat = FechaReg.text.toString()
        val telTexto = TelefonoReg.text.toString()
        val precioTexto = PrecioReg.text.toString()
        val prioDats = PriorReg.selectedItem.toString()

        // Validamos que ninguno esté vacío
        if (nomDats.isEmpty() || apePDats.isEmpty() || horaDats.isEmpty() ||
            localiDats.isEmpty() || tipoDats.isEmpty() || modDats.isEmpty() ||
            fecDat.isEmpty() || prioDats.isEmpty() || telTexto.isEmpty() ||
            precioTexto.isEmpty()
        ) {
            Toast.makeText(this, "Complete todas las casillas de datos", Toast.LENGTH_LONG).show()
        } else {
            // Validamos que los campos de texto no sean números
            if (nomDats.toDoubleOrNull() != null || apePDats.toDoubleOrNull() != null ||
                localiDats.toDoubleOrNull() != null || modDats.toDoubleOrNull() != null ||
                prioDats.toDoubleOrNull() != null
            ) {
                Toast.makeText(this, "Deben de tener solo texto", Toast.LENGTH_LONG).show()
            } else {
                val telDats = telTexto.toLongOrNull()
                val precioDats = precioTexto.toDoubleOrNull()

                // Validamos que teléfono y precio sean números válidos
                if (telDats == null || precioDats == null) {
                    Toast.makeText(this, "Debe ingresar numeros", Toast.LENGTH_LONG).show()
                } else {
                    val infoReg = datos(
                        nombreDatos = nomDats,
                        apePaDatos = apePDats,
                        horaDatos = horaDats,
                        localidadDatos = localiDats,
                        tipoDispDatos = tipoDats,
                        modeloDatos = modDats,
                        fechaDatos = fecDat,
                        telefonoDatos = telDats,
                        precioDatos = precioDats,
                        prioridadDatos = prioDats
                    )
                    guardarenbd()
                    registroServicio.add(infoReg)
                    Toast.makeText(this, "Agregaste el servicio", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun guardarenbd()
    {
        val url = "http://192.168.100.169/ServicioBD/insertar.php"
        val parametros = JSONObject()
        parametros.put("nombre", NombreReg.text.toString());
        parametros.put("apepat", ApePaternoReg.text.toString());
        parametros.put("hora", HoraReg.text.toString());
        parametros.put("localidad", LocalidadReg.text.toString());
        parametros.put("tipoDisp", TipoDispReg.selectedItem.toString());
        parametros.put("modelo", ModeloReg.text.toString());
        parametros.put("precio", PrecioReg.text.toString().toDoubleOrNull() ?: 0.0);
        parametros.put("fecha", FechaReg.text.toString());
        parametros.put("telefono", TelefonoReg.text.toString().toLongOrNull() ?: 0);
        parametros.put("prioridad", PriorReg.selectedItem.toString());

        val pet = JsonObjectRequest(
            Request.Method.POST,
            url,
            parametros,
            { response ->
                Log.d("RESPUESTA", response.toString())
                Toast.makeText(this, response.toString(), Toast.LENGTH_LONG).show()
            }, { error ->
                Log.e("ERROR_VOLLEY", error.toString())
                Toast.makeText(this, error.toString(), Toast.LENGTH_LONG).show()
            }
        )

        Volley.newRequestQueue(this).add(pet)
    }
}