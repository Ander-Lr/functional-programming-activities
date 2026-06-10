package com.example.demo.actividades;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Actividad2 {

    public static void main(String[] args) {
        List<Producto> productos = Arrays.asList(
                new Producto("Laptop", 1200.0, "Electrónica"),
                new Producto("Mouse", 25.0, "Electrónica"),
                new Producto("Silla", 150.0, "Muebles"));

        Predicate<Producto> filtroElectronica = p -> p.getCategoria().equals("Electrónica");

        Predicate<Producto> filtroCaro = p -> p.getPrecio() > 100.0;

        Function<Producto, String> transformarANombre = p -> "Producto: " + p.getNombre().toUpperCase();

        Function<Producto, String> transformarAInfoCompleta = Producto::obtenerInfo;

        System.out.println("--- Productos Electrónicos ---");
        List<Producto> electronicos = filtrarProductos(productos, filtroElectronica);
        for (Producto p : electronicos) {
            System.out.println(transformarANombre.apply(p));
        }

        System.out.println("\n--- Productos Caros (> $100) (usando Method Reference) ---");
        List<Producto> caros = filtrarProductos(productos, filtroCaro);
        for (Producto p : caros) {
            System.out.println(transformarAInfoCompleta.apply(p));
        }
    }

    public static List<Producto> filtrarProductos(List<Producto> productos, Predicate<Producto> condicion) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (condicion.test(p)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
