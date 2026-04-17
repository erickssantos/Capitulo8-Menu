package com.example.capitulo8

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.capitulo8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var toogle: ActionBarDrawerToggle


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        toogle = ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar, R.string.abrir, R.string.fechar)
        binding.drawerLayout.addDrawerListener(toogle)
        //sincroniza o icone
        toogle.syncState()
        supportActionBar?.title="Aplicativo" //MUDAR O NOME PARA O APP

        //Modo imersivo = o app ficar em tela cheia

        WindowCompat.setDecorFitsSystemWindows(window,false)

        WindowInsetsControllerCompat(window, window.decorView).hide(WindowInsetsCompat.Type.statusBars())

        binding.navView.setNavigationItemSelectedListener {
            when (it.itemId){
                R.id.nav_import -> Toast.makeText(applicationContext,"Clicou no import", Toast.LENGTH_SHORT).show()
                R.id.nav_ferramenta -> Toast.makeText(applicationContext,"Clicou em ferramentas", Toast.LENGTH_SHORT).show()
            }
            true
        }
    }
}