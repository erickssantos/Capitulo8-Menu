package com.example.capitulo8

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.example.capitulo8.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView


class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var toogle: ActionBarDrawerToggle
    private lateinit var fragmnetManager: FragmentManager


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        //Modo imersivo = o app ficar em tela cheia

        WindowCompat.setDecorFitsSystemWindows(window,false)
        WindowInsetsControllerCompat(window, window.decorView).hide(WindowInsetsCompat.Type.statusBars())

        setSupportActionBar(binding.toolbar)

        toogle = ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar, R.string.abrir, R.string.fechar)
        binding.drawerLayout.addDrawerListener(toogle)
        //sincroniza o icone
        toogle.syncState()
        supportActionBar?.title="Magazine Luiza" //MUDAR O NOME PARA O APP

        binding.navView.setNavigationItemSelectedListener(this)

        binding.bottomNaviation.setOnItemSelectedListener { item ->
            when(item.itemId){
                R.id.bottom_podcast -> openFragment(PodcastFragment())
                R.id.bottom_beneficios -> openFragment(BeneficiosFragment())
                R.id.bottom_market -> openFragment(MarketFragment())
                R.id.bottom_blog -> openFragment(BlogFragment())
            }
            true
        }
        fragmnetManager = supportFragmentManager
        openFragment(PodcastFragment())

        binding.fab.setOnClickListener{
            Toast.makeText(this,"Adicionar", Toast.LENGTH_SHORT).show()
        }

        onBackPressedDispatcher.addCallback(this){
            if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)){
                binding.drawerLayout.closeDrawer(GravityCompat.START)
            }else{
                finish()
            }
        }
    }



    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_market -> openFragment(MarketFragment())
            R.id.nav_negocio -> openFragment(NegocioFragment())
            R.id.nav_beneficios -> openFragment(BeneficiosFragment())
            R.id.nav_unimagalu -> openFragment(UnimagaluFragment())
            R.id.nav_podcast -> openFragment(PodcastFragment())
            R.id.nav_blog -> openFragment(BlogFragment())
            R.id.nav_mulheres -> Toast.makeText(this, "Mulheres", Toast.LENGTH_SHORT).show()

        }
        binding.drawerLayout.closeDrawer((GravityCompat.START))
        return true
    }

    private fun openFragment(fragment: Fragment){
        val fragmentTransaction = fragmnetManager.beginTransaction()
        fragmentTransaction.replace(R.id.fragment_container,fragment)
        fragmentTransaction.commit()
    }
}