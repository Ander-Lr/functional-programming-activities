package com.example.demo.actividades;

import java.util.function.Function;

public class Actividad4 {

    public static void main(String[] args) {

        Function<String, String> trimStr = String::trim;

        Function<String, String> toLowerCase = String::toLowerCase;

        Function<String, String> capitalize = s -> {
            if (s == null || s.isEmpty())
                return s;
            return s.substring(0, 1).toUpperCase() + s.substring(1);
        };

        Function<String, String> addTitle = s -> "Sr./Sra. " + s;

        String input = "   jUaN pErEz  ";
        System.out.println("Entrada original: '" + input + "'");

        Function<String, String> pipeline1 = trimStr
                .andThen(toLowerCase)
                .andThen(capitalize)
                .andThen(addTitle);

        String resultado1 = pipeline1.apply(input);
        System.out.println("\nOrden 1 (Lógico): " + resultado1);
        Function<String, String> pipeline2 = toLowerCase
                .compose(addTitle) // 1. addTitle -> 2. toLowerCase
                .andThen(capitalize) // 3. capitalize
                .andThen(trimStr); // 4. trim

        String resultado2 = pipeline2.apply(input);
        System.out.println("\nOrden 2 (Alterado): '" + resultado2 + "'");
    }
}
