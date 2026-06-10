package com.example.demo.actividades;

import java.util.Arrays;
import java.util.List;

public class Actividad3 {

    public static void main(String[] args) {
        CalculadoraTributo iva15 = (monto, tasa) -> monto * 0.15;
        CalculadoraTributo retencion2 = (monto, tasa) -> monto * 0.02;
        CalculadoraTributo tasaVariable = (monto, tasa) -> monto * tasa;

        List<Double> facturas = Arrays.asList(100.0, 250.50, 50.0, 1500.0, 80.0);

        System.out.println("--- Aplicando Tributos a Facturas ---");

        for (int i = 0; i < facturas.size(); i++) {
            double monto = facturas.get(i);
            System.out.println("\nFactura " + (i + 1) + " (Monto base: $" + monto + ")");

            // IVA 15% (El segundo parámetro puede ser cualquier valor, no se usa)
            double impuestoIva = iva15.calcular(monto, 0);
            System.out.println("- IVA (15%): $" + impuestoIva);

            // Retención 2%
            double retencion = retencion2.calcular(monto, 0);
            System.out.println("- Retención (2%): $" + retencion);

            // Tasa variable (ejemplo 8%)
            double tasaVar = 0.08;
            double impuestoVariable = tasaVariable.calcular(monto, tasaVar);
            System.out.println("- Impuesto variable (" + (tasaVar * 100) + "%): $" + impuestoVariable);
        }
    }
}
