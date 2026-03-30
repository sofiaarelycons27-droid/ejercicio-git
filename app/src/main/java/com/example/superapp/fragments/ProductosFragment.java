package com.example.superapp.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.superapp.R;
import com.example.superapp.models.Producto;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;

public class ProductosFragment extends Fragment {

    private EditText etBuscarProducto;
    private RecyclerView rvProductos;
    private ProductoAdapter adapter;
    private List<Producto> productosList;
    private List<Producto> productosFiltrados;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_productos, container, false);

        initViews(view);
        setupToolbar(view);
        setupRecyclerView();
        setupSearch();
        cargarProductos();

        return view;
    }

    private void initViews(View view) {
        etBuscarProducto = view.findViewById(R.id.etBuscarProducto);
        rvProductos = view.findViewById(R.id.rvProductos);
    }

    private void setupToolbar(View view) {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        });
    }

    private void setupRecyclerView() {
        productosList = new ArrayList<>();
        productosFiltrados = new ArrayList<>();
        adapter = new ProductoAdapter(productosFiltrados);
        rvProductos.setLayoutManager(new LinearLayoutManager(getContext()));
        rvProductos.setAdapter(adapter);
    }

    private void setupSearch() {
        etBuscarProducto.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrarProductos(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filtrarProductos(String query) {
        productosFiltrados.clear();
        if (query.isEmpty()) {
            productosFiltrados.addAll(productosList);
        } else {
            for (Producto producto : productosList) {
                if (producto.getNombre().toLowerCase().contains(query.toLowerCase()) ||
                        producto.getCodigo().toLowerCase().contains(query.toLowerCase())) {
                    productosFiltrados.add(producto);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void cargarProductos() {
        // Datos de ejemplo
        productosList.add(new Producto("Producto 1", "PROD001", 350, 20, R.drawable.ic_producto_placeholder));
        productosList.add(new Producto("Producto 2", "PROD002", 450, 10, R.drawable.ic_producto_placeholder));
        productosList.add(new Producto("Producto 3", "PROD003", 560, 23, R.drawable.ic_producto_placeholder));
        productosList.add(new Producto("Producto 4", "PROD004", 650, 100, R.drawable.ic_producto_placeholder));
        productosList.add(new Producto("Producto 5", "PROD005", 250, 15, R.drawable.ic_producto_placeholder));

        productosFiltrados.addAll(productosList);
        adapter.notifyDataSetChanged();
    }

    // Adaptador para el RecyclerView
    private class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

        private List<Producto> productos;

        public ProductoAdapter(List<Producto> productos) {
            this.productos = productos;
        }

        @NonNull
        @Override
        public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_producto, parent, false);
            return new ProductoViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
            Producto producto = productos.get(position);
            holder.ivImagen.setImageResource(producto.getImagenResId());
            holder.tvNombre.setText(producto.getNombre());
            holder.tvPrecio.setText("Precio: $" + producto.getPrecio());
            holder.tvCantidad.setText(String.valueOf(producto.getCantidad()));
        }

        @Override
        public int getItemCount() {
            return productos.size();
        }

        class ProductoViewHolder extends RecyclerView.ViewHolder {
            ImageView ivImagen;
            TextView tvNombre, tvPrecio, tvCantidad;

            ProductoViewHolder(View itemView) {
                super(itemView);
                ivImagen = itemView.findViewById(R.id.ivProductoImagen);
                tvNombre = itemView.findViewById(R.id.tvProductoNombre);
                tvPrecio = itemView.findViewById(R.id.tvProductoPrecio);
                tvCantidad = itemView.findViewById(R.id.tvProductoCantidad);
            }
        }
    }
}