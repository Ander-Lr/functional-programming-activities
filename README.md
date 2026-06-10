# Proyecto de Programación Funcional en Java

Este proyecto demuestra los conceptos fundamentales de la Programación Funcional en Java, incluyendo expresiones Lambda, Interfaces Funcionales estándar (`java.util.function`), funciones de orden superior y composición de funciones.

## Requisitos y Versión de Java Utilizada

- **Versión de Java configurada:** Java 21 (Declarado en el `pom.xml`).
- **Versión mínima recomendada:** Java 16+ para soportar la sintaxis de *Records* y Java 8+ para el soporte fundamental de *Expresiones Lambda* e *Interfaces Funcionales*.
- **Herramienta de construcción:** Maven (se incluye Maven Wrapper `mvnw` en el proyecto).

---

## Instrucciones para Compilar y Ejecutar

Este proyecto no requiere arrancar la aplicación de Spring Boot completa para probar las actividades. Cada actividad está autocontenida y cuenta con su propio método `main()`.

Puedes ejecutarlas directamente desde tu IDE (IntelliJ, Eclipse, VS Code) haciendo clic en el botón de "Run" junto a cada método `main()`, o puedes utilizar la terminal con **Maven** siguiendo estos pasos:

### 1. Compilación
Asegúrate de estar posicionado en el directorio raíz del proyecto (donde se encuentra el archivo `pom.xml`) y ejecuta:
```bash
./mvnw clean compile
```

### 2. Ejecutar Actividad 2: Refactorización de código heredado
Esta actividad demuestra el uso de `Predicate<T>` y `Function<T, R>` junto con *Method References* para filtrar y transformar datos.

**Comando:**
```bash
./mvnw exec:java -Dexec.mainClass="com.example.demo.actividades.Actividad2" -q
```

**Salida en consola:**
![Salida de la Actividad 2 en Consola](Capturas/image-1.png)

### 3. Ejecutar Actividad 3: Construcción de una interfaz funcional propia
Esta actividad demuestra la creación de la interfaz personalizada `@FunctionalInterface CalculadoraTributo` y su uso mediante múltiples expresiones Lambda.

**Comando:**
```bash
./mvnw exec:java -Dexec.mainClass="com.example.demo.actividades.Actividad3" -q
```

**Salida en consola:**
![Salida de la Actividad 3 en Consola](Capturas/image-2.png)

### 4. Ejecutar Actividad 4: Composición de funciones
Esta actividad demuestra cómo encadenar lógicas usando `.andThen()` y `.compose()` de la interfaz estandarizada `Function<String, String>`, evaluando cómo el orden de ejecución altera matemáticamente el resultado.

**Comando:**
```bash
./mvnw exec:java -Dexec.mainClass="com.example.demo.actividades.Actividad4" -q
```

**Salida en consola:**
![Salida de la Actividad 4 en Consola](Capturas/image-3.png)
