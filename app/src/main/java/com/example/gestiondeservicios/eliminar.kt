package com.example.gestiondeservicios

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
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
import eliminaradapter
import org.json.JSONObject

class eliminar : AppCompatActivity() {
    private lateinit var EliminarBtn: Button
    private lateinit var ReclyclerEli: RecyclerView

    lateinit var archivo: SharedPreferences
    var ideliminar: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_eliminar)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        EliminarBtn = findViewById<Button>(R.id.btneliminar)
        ReclyclerEli = findViewById<RecyclerView>(R.id.recvieweli)

        ReclyclerEli.layoutManager = LinearLayoutManager(this)
        ReclyclerEli.adapter = eliminaradapter(servicio.registroServicio)

        archivo = getSharedPreferences("sesion", Context.MODE_PRIVATE)

        EliminarBtn.setOnClickListener { eliminar() }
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
                val mod = Intent(this, modificar::class.java)
                startActivity(mod)
            }

            R.id.opc4->
            {
                Toast.makeText(this,"Ya estas en esta pestaña", Toast.LENGTH_LONG).show()
                return true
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

    private fun eliminar(){
        if (servicio.seleccionados.isEmpty()) {
            Toast.makeText(this, "Selecciona al menos un registro", Toast.LENGTH_SHORT).show()
            return
        }
        for (item in servicio.seleccionados) {
            ideliminar = item.idDatos
            eliminarenbd()
            servicio.registroServicio.remove(item)
        }

        servicio.seleccionados.clear()
        ReclyclerEli.adapter = eliminaradapter(servicio.registroServicio)
        Toast.makeText(this, "Registros eliminados", Toast.LENGTH_SHORT).show()
    }

    private fun eliminarenbd() {
        val url = "http://192.168.100.169/ServicioBD/eliminar.php"

        val parametros = JSONObject()
        parametros.put("id", ideliminar)

        val pet = JsonObjectRequest(
            Request.Method.POST,
            url,
            parametros,
            { response ->
                Log.d("RESPUESTA", response.toString())
            },
            { error ->
                Log.e("ERROR_VOLLEY", error.toString())
                Toast.makeText(this, error.toString(), Toast.LENGTH_LONG).show()
            }
        )

        Volley.newRequestQueue(this).add(pet)
    }
}