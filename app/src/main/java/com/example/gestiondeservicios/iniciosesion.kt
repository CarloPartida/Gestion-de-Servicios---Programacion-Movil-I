package com.example.gestiondeservicios

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import kotlin.jvm.java

class iniciosesion : AppCompatActivity() {

    private lateinit var userIni : EditText
    private lateinit var passIni : EditText
    private lateinit var botonIni : Button
    private lateinit var archivo: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_iniciosesion)

        userIni = findViewById<EditText>(R.id.iniUser)
        passIni = findViewById<EditText>(R.id.iniPass)
        botonIni = findViewById<Button>(R.id.iniBoton)

        botonIni.setOnClickListener { login() }

        archivo = getSharedPreferences("session", Context.MODE_PRIVATE)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun login() {
        val url = "http://192.168.100.169/ServicioBD/ingresar2.php";
        val parametros = JSONObject();
        parametros.put("user",userIni.text.toString());
        parametros.put("password", passIni.text.toString());

        val peticion = JsonObjectRequest(
            Request.Method.POST,
            url,
            parametros,
            {
                    response-> //etiqueta para enviar un error
                Log.d("RESPUESTA", response.toString());
                Toast.makeText(this,response.toString(), Toast.LENGTH_LONG).show();
                if(response.getInt("usr") != -1)
                {
                    val intento = Intent(this, registro::class.java)
                    val editor = archivo.edit();
                    editor.putInt("id", response.getInt("usr"));
                    editor.apply();
                    startActivity(intento);
                }
            }, {error->
                Log.e("ERROR_VOLLEY", error.toString());
                Toast.makeText(this,error.toString(),Toast.LENGTH_LONG).show();
            }
        )
        //Es quien hace el queue de peticiones
        Volley.newRequestQueue(this).add(peticion);
    }
}