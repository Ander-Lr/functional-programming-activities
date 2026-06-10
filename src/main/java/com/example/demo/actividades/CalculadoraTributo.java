package com.example.demo.actividades;

@FunctionalInterface
public interface CalculadoraTributo {
    /**
     * Calcula un impuesto o retención basado en un monto y una tasa.
     * @param monto El monto base sobre el cual calcular.
     * @param tasa La tasa a aplicar (puede ser ignorada si la implementación fija una tasa propia).
     * @return El valor del impuesto calculado.
     */
    double calcular(double monto, double tasa);
}
