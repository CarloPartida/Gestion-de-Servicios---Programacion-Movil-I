package com.example.gestiondeservicios

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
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
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import datos
import org.json.JSONObject
import kotlin.collections.set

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

    lateinit var archivo: SharedPreferences

    var posactual: Int = 0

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

        posactual = intent.getIntExtra("posicion", 0)
        if (servicio.registroServicio.isNotEmpty()) {
            cargarRegistro()
        }

        Anteriorbtn.setOnClickListener { anterior() }
        Guardarbtn.setOnClickListener { guardar() }
        Siguientebtn.setOnClickListener { siguiente() }

        archivo = getSharedPreferences("sesion", Context.MODE_PRIVATE)

    }

    private fun siguiente() {
        posactual++
        if (posactual >= servicio.registroServicio.size)
        {
            posactual = 0
        }
        cargarRegistro()
    }

    private fun guardar() {
        // Extraemos todos los textos de tus EditText
        val nom = NombreMod.text.toString()
        val apePa = ApePaternoMod.text.toString()
        val hora = HoraMod.text.toString()
        val local = LocalidadMod.text.toString()
        val tipodisp = TipoDispMod.text.toString()
        val model = ModeloMod.text.toString()
        val precio = PrecioMod.text.toString()
        val fecha = FechaMod.text.toString()
        val tel = TelefonoMod.text.toString()
        val prior = PriorMod.text.toString()

        // Validamos que ningún campo esté vacío
        if (nom.isEmpty() || apePa.isEmpty() || hora.isEmpty() ||
            local.isEmpty() || tipodisp.isEmpty() || model.isEmpty() ||
            precio.isEmpty() || fecha.isEmpty() || tel.isEmpty() || prior.isEmpty())
        {
            Toast.makeText(this, "Debe tener datos", Toast.LENGTH_LONG).show()
        }
        else
        {
            // Funciones de conversión
            val precioNum = precio.toDoubleOrNull()
            val telfNum = tel.toLongOrNull()

            // Validamos que los numéricos sean válidos
            if (precioNum == null || telfNum == null)
            {
                Toast.makeText(this, "Ingresa números válidos en Precio y Teléfono",
                    Toast.LENGTH_LONG).show()
            }
            // Validamos que Nombre, Apellidos y Forma de pago sean texto
            else if (nom.toDoubleOrNull() != null || apePa.toDoubleOrNull() != null ||
                hora.toDoubleOrNull() != null || model.toDoubleOrNull() != null ||
                local.toDoubleOrNull() != null || tipodisp.toDoubleOrNull() != null ||
                fecha.toDoubleOrNull() != null || prior.toDoubleOrNull() != null)
            {
                Toast.makeText(this, "Ingresa datos validos",
                    Toast.LENGTH_LONG).show()
            }
            else
            {
                val idActual = servicio.registroServicio[posactual].idDatos
                // Si todo es válido, armamos objetoModificado y lo guardamos en la posición actual
                val objetoModificado = datos(
                    idDatos = idActual,
                    nombreDatos = nom,
                    apePaDatos = apePa,
                    horaDatos = hora,
                    localidadDatos = local,
                    tipoDispDatos = tipodisp,
                    modeloDatos = model,
                    precioDatos = precioNum,
                    fechaDatos = fecha,
                    telefonoDatos = telfNum,
                    prioridadDatos = prior
                )
                servicio.registroServicio.set(posactual, objetoModificado)

                modificarenbd()

                Toast.makeText(this, "Registro modificado", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun modificarenbd()
    {
        val url = "http://192.168.100.169/ServicioBD/modificar.php"

        val parametros = JSONObject()
        parametros.put("id", servicio.registroServicio[posactual].idDatos)
        parametros.put("nombre", NombreMod.text.toString());
        parametros.put("apepat", ApePaternoMod.text.toString());
        parametros.put("hora", HoraMod.text.toString());
        parametros.put("localidad", LocalidadMod.text.toString());
        parametros.put("tipoDisp", TipoDispMod.text.toString());
        parametros.put("modelo", ModeloMod.text.toString());
        parametros.put("precio", PrecioMod.text.toString().toDoubleOrNull() ?: 0.0);
        parametros.put("fecha", FechaMod.text.toString());
        parametros.put("telefono", TelefonoMod.text.toString().toLongOrNull() ?: 0);
        parametros.put("prioridad", PriorMod.text.toString());

        val pet = JsonObjectRequest(
            Request.Method.POST,
            url,
            parametros,
            { response ->
                Log.d("RESPUESTA", response.toString())
                Toast.makeText(this, "Registro modificado", Toast.LENGTH_SHORT).show()
            }, { error ->
                Log.e("ERROR_VOLLEY", error.toString())
                Toast.makeText(this, error.toString(), Toast.LENGTH_LONG).show()
            }
        )

        Volley.newRequestQueue(this).add(pet)
    }

    private fun anterior() {
        posactual--
        if (posactual < 0) {
            posactual = servicio.registroServicio.size - 1
        }
        cargarRegistro()
    }

    private fun cargarRegistro() {
        val objeto = servicio.registroServicio[posactual]
        NombreMod.setText(objeto.nombreDatos)
        ApePaternoMod.setText(objeto.apePaDatos)
        HoraMod.setText(objeto.horaDatos)
        LocalidadMod.setText(objeto.localidadDatos)
        TipoDispMod.setText(objeto.tipoDispDatos)
        ModeloMod.setText(objeto.modeloDatos)
        PrecioMod.setText(objeto.precioDatos.toString())
        FechaMod.setText(objeto.fechaDatos)
        TelefonoMod.setText(objeto.telefonoDatos.toString())
        PriorMod.setText(objeto.prioridadDatos)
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

}