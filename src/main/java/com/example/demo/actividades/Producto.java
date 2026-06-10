package com.example.demo.actividades;

public class Producto {
    private String nombre;
    private double precio;
    private String categoria;

    public Producto(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    // Método para ser referenciado en el Method Reference (::)
    public String obtenerInfo() {
        return nombre + " - $" + precio + " (" + categoria + ")";
    }
}
