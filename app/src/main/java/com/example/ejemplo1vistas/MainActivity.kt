package com.example.ejemplo1vistas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnHome = findViewById<Button>(R.id.button)
        btnHome.setOnClickListener {
            val intent = Intent(this, HOME::class.java)
            startActivity(intent)
        }
        val btnPerfil = findViewById<Button>(R.id.button2)
        btnPerfil.setOnClickListener {
            startActivity(Intent(this, PerfilActivity::class.java))
        }
        val btnNoticia = findViewById<Button>(R.id.button3)
        btnNoticia.setOnClickListener {
            val intent = Intent(this, NoticiaActivity::class.java)
            startActivity(intent)
        }
        val btnLogin = findViewById<Button>(R.id.button4)
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
        val btnNotificacion = findViewById<Button>(R.id.button5)
        btnNotificacion.setOnClickListener {
            val intent = Intent(this, NotificacionActivity::class.java)
            startActivity(intent)
        }
        val btnCalculadora = findViewById<Button>(R.id.button6)
        btnCalculadora.setOnClickListener {
            val intent = Intent(this, CalculadoraActivity::class.java)
            startActivity(intent)
        }
    }
}