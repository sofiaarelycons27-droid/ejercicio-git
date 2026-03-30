package com.example.superapp.models;

public class Producto {
    private String nombre;
    private String codigo;
    private double precio;
    private int cantidad;
    private int imagenResId;

    // Constructor con parámetros
    public Producto(String nombre, String codigo, double precio, int cantidad, int imagenResId) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
        this.cantidad = cantidad;
        this.imagenResId = imagenResId;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getImagenResId() {
        return imagenResId;
    }

    // Setters (opcionales)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setImagenResId(int imagenResId) {
        this.imagenResId = imagenResId;
    }
}
