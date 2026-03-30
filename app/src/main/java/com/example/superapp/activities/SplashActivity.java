package com.example.superapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.superapp.R;
import com.example.superapp.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {

    private SessionManager sessionManager;
    private static final int SPLASH_DURATION = 2000; // 2 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        sessionManager = new SessionManager(this);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Verificar si hay sesión guardada
                if (sessionManager.isLoggedIn()) {
                    // Validar con base de datos remota
                    String username = sessionManager.getUsername();
                    String password = sessionManager.getPassword();

                    if (com.example.superapp.database.DatabaseHelper.validarUsuario(username, password)) {
                        // Credenciales válidas, ir al MainActivity
                        startActivity(new Intent(SplashActivity.this, MainActivity.class));
                    } else {
                        // Credenciales inválidas, ir al Login
                        sessionManager.logout();
                        startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                    }
                } else {
                    // Primera vez, ir al Login
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                }
                finish();
            }
        }, SPLASH_DURATION);
    }
}