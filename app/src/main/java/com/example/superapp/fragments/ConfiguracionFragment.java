package com.example.superapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.superapp.R;
import com.example.superapp.activities.LoginActivity;
import com.example.superapp.database.DatabaseHelper;
import com.example.superapp.models.Usuario;
import com.example.superapp.utils.SessionManager;
import com.google.android.material.button.MaterialButton;

public class ConfiguracionFragment extends Fragment {

    private TextView tvUsername, tvNombre, tvEmail;
    private MaterialButton btnCerrarSesion;
    private SessionManager sessionManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_configuracion, container, false);

        sessionManager = new SessionManager(getContext());

        initViews(view);
        cargarDatosUsuario();
        setupListeners();

        return view;
    }

    private void initViews(View view) {
        tvUsername = view.findViewById(R.id.tvUsername);
        tvNombre = view.findViewById(R.id.tvNombre);
        tvEmail = view.findViewById(R.id.tvEmail);
        btnCerrarSesion = view.findViewById(R.id.btnCerrarSesion);
    }

    private void cargarDatosUsuario() {
        String username = sessionManager.getUsername();
        Usuario usuario = DatabaseHelper.getUsuario(username);

        if (usuario != null) {
            tvUsername.setText("Usuario: " + usuario.getUsername());
            tvNombre.setText("Nombre: " + usuario.getNombre());
            tvEmail.setText("Email: " + usuario.getEmail());
        }
    }

    private void setupListeners() {
        btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sessionManager.logout();
                startActivity(new Intent(getActivity(), LoginActivity.class));
                getActivity().finish();
            }
        });
    }
}