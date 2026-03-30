package com.example.superapp.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.superapp.R;
import com.example.superapp.fragments.ConfiguracionFragment;
import com.example.superapp.fragments.PostListFragment;
import com.example.superapp.fragments.ProductosFragment;
import com.example.superapp.fragments.VentasFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int itemId = item.getItemId();

            if (itemId == R.id.navigation_productos) {
                selectedFragment = new ProductosFragment();
            } else if (itemId == R.id.navigation_ventas) {
                selectedFragment = new VentasFragment();
            } else if (itemId == R.id.navigation_posts) {
                selectedFragment = new PostListFragment();
            } else if (itemId == R.id.navigation_configuracion) {
                selectedFragment = new ConfiguracionFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.nav_host_fragment, selectedFragment)
                        .commit();
            }

            return true;
        });

        // Cargar fragmento inicial
        if (savedInstanceState == null) {
            // Cargar Productos por defecto
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, new ProductosFragment())
                    .commit();
            bottomNav.setSelectedItemId(R.id.navigation_productos);
        }
    }
}