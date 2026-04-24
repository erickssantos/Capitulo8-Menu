package com.example.capitulo8

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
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

        // 1. Configuração da Toolbar e Toggle
        setSupportActionBar(binding.toolbar) // Garante que a toolbar funcione como ActionBar
        toogle = ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar, R.string.abrir, R.string.fechar)
        binding.drawerLayout.addDrawerListener(toogle)
        toogle.syncState()

        supportActionBar?.title = "Magazine Luiza"

        // 2. FORÇAR AS BOLINHAS AZUIS A APARECEREM
        // Isso remove a "máscara" cinza que o Android coloca em submenus
        binding.navView.itemIconTintList = null

        // 3. Modo imersivo
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).hide(WindowInsetsCompat.Type.statusBars())

        // 4. Listener de Cliques
        binding.navView.setNavigationItemSelectedListener { item ->
            val id = item.itemId

            // Se clicar em itens que têm submenu, não fechamos o Drawer e deixamos expandir
            if (item.hasSubMenu()) {
                // Para algumas versões do Material Design, retornar false é o suficiente.
                // Se ainda não abrir, o Android tratará o clique automaticamente se não fizermos nada.
                false
            } else {
                // Aqui colocamos as ações dos itens que REALMENTE fazem algo
                when (id) {
                    R.id.nav_negocio -> Toast.makeText(this, "Negócio Azul!", Toast.LENGTH_SHORT).show()
                    R.id.nav_beneficios -> Toast.makeText(this, "Benefícios!", Toast.LENGTH_SHORT).show()
                    R.id.nav_unimagalu -> Toast.makeText(this, "UniMagalu!", Toast.LENGTH_SHORT).show()
                    R.id.nav_podcast -> Toast.makeText(this, "Podcast!", Toast.LENGTH_SHORT).show()
                    R.id.nav_blog -> Toast.makeText(this, "Blog!", Toast.LENGTH_SHORT).show()
                    R.id.nav_mulheres -> Toast.makeText(this, "Mulheres de Luiza!", Toast.LENGTH_SHORT).show()
                }

                // Só fechamos o menu lateral se o item for um "filho" (final)
                binding.drawerLayout.closeDrawers()
                true
            }
        }
    }
}