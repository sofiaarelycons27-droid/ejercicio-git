package com.example.superapp.database;

import android.util.Log;
import com.example.superapp.models.Usuario;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    // Simulación de base de datos remota
    private static List<Usuario> usuarios = new ArrayList<>();

    static {
        // Datos de ejemplo
        usuarios.add(new Usuario("admin", "admin123", "Administrador", "admin@superapp.com"));
        usuarios.add(new Usuario("usuario1", "pass123", "Usuario Uno", "usuario1@email.com"));
        usuarios.add(new Usuario("vendedor", "ventas2024", "Vendedor Principal", "ventas@superapp.com"));
    }

    public static boolean validarUsuario(String username, String password) {
        // Simular llamada a base de datos remota
        Log.d("DatabaseHelper", "Validando usuario: " + username);

        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equals(username) &&
                    usuario.getPassword().equals(password)) {
                Log.d("DatabaseHelper", "Usuario válido encontrado");
                return true;
            }
        }

        Log.d("DatabaseHelper", "Usuario no válido");
        return false;
    }

    public static Usuario getUsuario(String username) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equals(username)) {
                return usuario;
            }
        }
        return null;
    }
}