package com.example.gestiondeservicios

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import kotlin.jvm.java
import Adaptador
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import android.widget.Button
import com.android.volley.toolbox.JsonArrayRequest
import servicio.registroServicio
import datos

class mostrar : AppCompatActivity() {

    lateinit var ServiciosList: RecyclerView
    lateinit var btnAgregarMos: Button

    lateinit var archivo: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mostrar)

        ServiciosList = findViewById<RecyclerView>(R.id.recview);
        btnAgregarMos = findViewById<Button>(R.id.btnMosAgregar)

        ServiciosList.layoutManager = LinearLayoutManager(this);

        btnAgregarMos.setOnClickListener { registro() }

        consultarbd();

        val adapter = Adaptador(servicio.registroServicio);
        ServiciosList.adapter = adapter;
        adapter.notifyDataSetChanged();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        archivo = getSharedPreferences("sesion", Context.MODE_PRIVATE)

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
                val reg = Intent(this, registro::class.java)
                startActivity(reg)
            }

            R.id.opc2->
            {
                Toast.makeText(this,"Ya estas en esta pestaña", Toast.LENGTH_LONG).show()
                return true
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

    private fun consultarbd()
    {
        val url = "http://192.168.100.169/ServicioBD/mostrar.php"

        val pet = JsonArrayRequest(
            Request.Method.POST,
            url,
            null,
            { response ->
                Log.d("RESPUESTA", response.toString())
                servicio.registroServicio.clear()

                for (i in 0 until response.length()) {
                    val obj = response.getJSONObject(i)
                    val item = datos(
                        obj.getInt("id"),
                        obj.getString("nombre"),
                        obj.getString("apepat"),
                        obj.getString("hora"),
                        obj.getString("localidad"),
                        obj.getString("tipoDisp"),
                        obj.getString("modelo"),
                        obj.getDouble("precio"),
                        obj.getString("fecha"),
                        obj.getLong("telefono"),
                        obj.getString("prioridad")
                    )
                    servicio.registroServicio.add(item);
                }

                ServiciosList.adapter = Adaptador(servicio.registroServicio)
            }, { error ->
                Log.e("ERROR_VOLLEY", error.toString())
                Toast.makeText(this, error.toString(), Toast.LENGTH_LONG).show()
            }
        )

        Volley.newRequestQueue(this).add(pet)
    }

    private fun registro()
    {
        val regMos = Intent(this, registro::class.java)
        startActivity(regMos)
    }

}