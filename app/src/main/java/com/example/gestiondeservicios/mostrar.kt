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
import androidx.recyclerview.widget.RecyclerView

class mostrar : AppCompatActivity() {

    lateinit var ServiciosList: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mostrar)

        ServiciosList = findViewById<RecyclerView>(R.id.recview)

        val toolbar: Toolbar=findViewById(R.id.toolbar)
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
                Toast.makeText(this,"Ya estas en esta pestaña", Toast.LENGTH_LONG).show()
                return true
            }

            R.id.opc3->
            {
                val mod = Intent(this, mostrar::class.java)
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
}