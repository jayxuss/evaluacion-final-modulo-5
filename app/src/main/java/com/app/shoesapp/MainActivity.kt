package com.app.shoesapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setupNavigation()
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Ajuste navegación manual para controlar el comportamiento
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.productListFragment -> {
                    if (navController.currentDestination?.id != R.id.productListFragment) {
                        navController.navigate(R.id.action_global_productListFragment)
                    }
                    true
                }
                R.id.cartFragment -> {
                    // Navegar al carrito
                    if (navController.currentDestination?.id != R.id.cartFragment) {
                        NavigationUI.onNavDestinationSelected(item, navController)
                    }
                    true
                }
                else -> false
            }
        }

        // Sincronizar el ítem seleccionado con el destino actual
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.productListFragment -> {
                    bottomNavigation.menu.findItem(R.id.productListFragment)?.isChecked = true
                }
                R.id.cartFragment -> {
                    bottomNavigation.menu.findItem(R.id.cartFragment)?.isChecked = true
                }
                R.id.productDetailFragment -> {
                    bottomNavigation.menu.findItem(R.id.productListFragment)?.isChecked = true
                }
            }
        }
    }
}