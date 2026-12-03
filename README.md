# Refactorización de `Calculadora.java`

Este documento compara la **versión original** de la calculadora con la **versión refactorizada**, explica cada cambio y el motivo por el que se hizo. Al final se incluyen las pruebas realizadas y los puntos que todavía se pueden mejorar.

---

## Índice

1. [Resumen de cambios](#1-resumen-de-cambios)
2. [Errores de cálculo corregidos](#2-errores-de-cálculo-corregidos)
3. [Lectura de datos robusta](#3-lectura-de-datos-robusta)
4. [El menú: de 15 `println` a un array](#4-el-menú-de-15-println-a-un-array)
5. [De la cadena de `if` con `||` a un `switch`](#5-de-la-cadena-de-if-con--a-un-switch)
6. [Eliminación del método "todo en uno" `calcular()`](#6-eliminación-del-método-todo-en-uno-calcular)
7. [Gestión de errores con excepciones](#7-gestión-de-errores-con-excepciones)
8. [Mensajes de error con formato visual](#8-mensajes-de-error-con-formato-visual)
9. [Constantes y valores mágicos](#9-constantes-y-valores-mágicos)
10. [Documentación con Javadoc](#10-documentación-con-javadoc)
11. [Pruebas: comparación de resultados](#11-pruebas-comparación-de-resultados)
12. [Puntos que todavía se pueden mejorar](#12-puntos-que-todavía-se-pueden-mejorar)
13. [Conclusión](#13-conclusión)

---

## 1. Resumen de cambios

| Aspecto | Versión original | Versión refactorizada |
|---|---|---|
| Cálculos | Un único método `calcular(opcion, a, b)` con 14 `if/else if` | Un método por operación (`suma`, `division`, `seno`…) |
| Selección de opción | Cadenas de `if` con muchos &#124;&#124; | `switch` con un `case` por opción |
| Menú | 15 `System.out.println` seguidos | Array `OPERACIONES` recorrido con un `for-each` |
| Lectura de datos | `nextInt()` / `nextDouble()` sin control | `leerEntero()` / `leerDoble()` con validación y reintento |
| Entrada no numérica | El programa se cierra con `InputMismatchException` | Se muestra un error y se vuelve a pedir el dato |
| División entre 0 | Devuelve `0` (resultado falso) | Lanza `ArithmeticException` con mensaje claro |
| Raíz de un negativo | Calcula la raíz del valor positivo (resultado falso) | Lanza `ArithmeticException` con mensaje claro |
| Seno | Interpreta los grados como radianes (**bug**) | Convierte con `Math.toRadians()` |
| Coseno | Convierte usando `3.14` (impreciso) | Convierte con `Math.toRadians()` |
| Fahrenheit → Celsius | `primero - 32 / 1.8` (**bug de precedencia**) | `(fahrenheit - 32) / 1.8` |
| Valor "centinela" | `r = -999` y `opcion = 88` | Eliminados |
| Mensajes de error | Texto plano | Caja con texto rojo sobre fondo blanco (ANSI) |
| Documentación | Ninguna | Javadoc en todos los métodos |

---

## 2. Errores de cálculo corregidos

Esta es la parte **más importante** de la refactorización: la versión original daba **resultados incorrectos sin avisar**. Un programa que se cierra es molesto, pero uno que devuelve un número equivocado como si fuera correcto es peor, porque el usuario se lo cree.

### 2.1. Fahrenheit a Celsius: error de precedencia de operadores

**Antes:**
```java
} else if (opcion == 10) {
    r = primero - 32 / 1.8;
}
```

**Después:**
```java
public static double fahrenheitACelsius(double fahrenheit) {
    return (fahrenheit - 32) / 1.8;
}
```

**Por qué:** en Java (como en matemáticas) la división tiene más prioridad que la resta. La expresión original se evaluaba como `primero - (32 / 1.8)`, es decir, `primero - 17.78`. Para 212 °F (el punto de ebullición del agua) el programa original devolvía **194,22 °C** en lugar de **100 °C**. Los paréntesis fuerzan el orden correcto: primero se resta 32 y después se divide.

### 2.2. Seno: grados tratados como radianes

**Antes:**
```java
} else if (opcion == 7) {
    r = Math.sin(primero);
}
```

**Después:**
```java
public static double seno(double grados) {
    return Math.sin(Math.toRadians(grados));
}
```

**Por qué:** `Math.sin()` trabaja en **radianes**, pero el menú dice "Seno (grados)". El original pasaba los grados directamente, así que `sen(90)` devolvía **0,894** (el seno de 90 radianes) en vez de **1**. `Math.toRadians()` hace la conversión correcta.

### 2.3. Coseno: aproximación de π a 3.14

**Antes:**
```java
} else if (opcion == 8) {
    r = Math.cos(primero * 3.14 / 180);
}
```

**Después:**
```java
public static double coseno(double grados) {
    return Math.cos(Math.toRadians(grados));
}
```

**Por qué:** aquí la idea era buena (convertir a radianes), pero usar `3.14` en lugar de π introduce un error. Por ejemplo, `cos(90°)` debería ser prácticamente 0 y con `3.14` da aproximadamente `0.0008`. Además, el seno y el coseno estaban implementados de forma **inconsistente** (uno convertía y el otro no). Con `Math.toRadians()` ambos usan el mismo mecanismo, que internamente usa `Math.PI` con precisión completa.

### 2.4. División entre cero: devolvía 0

**Antes:**
```java
} else if (opcion == 4) {
    if (segundo == 0) {
        r = 0;
    } else {
        r = primero / segundo;
    }
}
```

**Después:**
```java
public static double division(double numero, double numero2) {
    if (numero2 == 0) {
        throw new ArithmeticException("No se puede dividir por cero");
    } else {
        return numero / numero2;
    }
}
```

**Por qué:** `5 / 0` **no es 0**: es una operación no definida. Devolver 0 "oculta" el problema y el usuario ve `El resultado final es: 0.0` como si fuera válido. Lanzar una excepción con un mensaje descriptivo hace que el error sea **visible** y que el programa no mienta.

### 2.5. Raíz cuadrada de un negativo: se "arreglaba" en silencio

**Antes:**
```java
} else if (opcion == 6) {
    if (primero < 0) {
        r = Math.sqrt(primero * -1);
    } else {
        r = Math.sqrt(primero);
    }
}
```

**Después:**
```java
public static double raizCuadrada(double numero) {
    if (numero < 0) {
        throw new ArithmeticException("No se puede calcular la raíz cuadrada de un número negativo");
    } else {
        return Math.sqrt(numero);
    }
}
```

**Por qué:** el original cambiaba el signo y devolvía `√9 = 3` cuando el usuario pedía `√-9`. Eso es matemáticamente falso (en los números reales no existe la raíz de un negativo). Igual que con la división, es mejor **informar del error** que inventarse un resultado.

---

## 3. Lectura de datos robusta

**Antes:**
```java
System.out.print("Elige una opcion: ");
opcion = teclado.nextInt();
...
primero = teclado.nextDouble();
```

**Después:**
```java
opcion = leerEntero(teclado, "Elige una opcion: ");
...
primero = leerDoble(teclado, "Escribe el primer numero: ");
```

```java
public static int leerEntero(Scanner teclado, String mensaje) {
    while (true) {
        System.out.print(mensaje);
        try {
            int numero = Integer.parseInt(teclado.nextLine());
            return numero;
        } catch (NumberFormatException e) {
            mostrarMensajeError("Error: Debes introducir un número entero.");
        }
    }
}

public static double leerDoble(Scanner teclado, String mensaje) {
    while (true) {
        System.out.print(mensaje);
        try {
            double numero = Double.parseDouble(teclado.nextLine());
            return numero;
        } catch (NumberFormatException e) {
            System.out.println("Error: Debes introducir un número válido.");
        }
    }
}
```

**Por qué:**

- **El original se cerraba con cualquier error de escritura.** Si el usuario escribía `abc` al elegir opción, `nextInt()` lanzaba `InputMismatchException`, nadie la capturaba y el programa terminaba con una traza de error. Se comprobó en las pruebas (ver apartado 11).
- **Reintento automático:** el bucle `while (true)` solo termina con un `return` cuando el dato es válido. Si no lo es, se muestra el error y se vuelve a preguntar.
- **`nextLine()` + `parseXxx()` en lugar de `nextInt()`/`nextDouble()`:** al leer la línea completa se evita el problema clásico de `Scanner`, donde un dato inválido se queda en el búfer y provoca bucles infinitos o lecturas "saltadas".
- **Reutilización (principio DRY):** el patrón "mostrar mensaje → leer → validar" se escribe una sola vez y se usa en todos los `case`.


---

## 4. El menú: de 15 `println` a un array

**Antes:**
```java
System.out.println("1. Sumar");
System.out.println("2. Restar");
System.out.println("3. Multiplicar");
// ... 11 líneas más iguales
System.out.println("14. Libras a kilogramos");
```

**Después:**
```java
private static final String[] OPERACIONES = {
    "1. Sumar",
    "2. Restar",
    // ...
    "14. Libras a kilogramos"};

for (String operacion : OPERACIONES) {
    System.out.println(operacion);
}
```

**Por qué:**

- **Separa los datos de la lógica:** las opciones del menú son *datos*; la forma de mostrarlas es *lógica*. Ahora están separadas.
- **Más fácil de mantener:** para añadir una operación basta con añadir una línea al array, no hay que tocar el código que pinta el menú.
- **Menos repetición:** 14 llamadas casi idénticas se reducen a un bucle de 3 líneas.
- Se declara `private static final` porque el menú no cambia durante la ejecución y solo se usa dentro de la clase.

---

## 5. De la cadena de `if` con `||` a un `switch`

**Antes:**
```java
if (opcion == 1 || opcion == 2 || opcion == 3 || opcion == 4 || opcion == 5) {
    // pedir dos números
    resultado = calcular(opcion, primero, segundo);
    System.out.println("El resultado final es: " + resultado);
} else if (opcion == 6 || opcion == 7 || opcion == 8 || opcion == 9
        || opcion == 10 || opcion == 11 || opcion == 12 || opcion == 13
        || opcion == 14) {
    // pedir un número
    resultado = calcular(opcion, primero, segundo);
    if (opcion == 6) { ... }
    if (opcion == 7) { ... }
    // ... 7 if más
}
```

**Después:**
```java
switch (opcion) {
    case 1:
        primero = leerDoble(teclado, "Escribe el primer numero: ");
        segundo = leerDoble(teclado, "Escribe el segundo numero: ");
        resultado = suma(primero, segundo);
        System.out.println("El resultado de la suma es: " + resultado);
        break;
    // ...
    case 5:
        primero = leerDoble(teclado, "Escribe la base: ");
        segundo = leerDoble(teclado, "Escribe el exponente: ");
        resultado = potencia(primero, segundo);
        System.out.println("El resultado de la potencia es: " + resultado);
        break;
    // ...
}
```

**Por qué:**

- **Se comprobaba la opción dos veces:** el original primero agrupaba con `||` y después, dentro del grupo, volvía a preguntar `if (opcion == 6)`, `if (opcion == 7)`… (además dentro de `calcular()` se preguntaba una tercera vez). Con `switch` cada opción se evalúa **una sola vez**.
- **Legibilidad:** cada `case` contiene todo lo que pasa en esa opción (pedir datos, calcular y mostrar). Para entender la opción 5 no hay que saltar entre tres sitios distintos del código.
- **Mensajes específicos:** antes las opciones 1 a 5 mostraban un genérico `"El resultado final es"`; ahora cada una dice qué operación se hizo. En la potencia, además, se piden "base" y "exponente" en lugar de "primer/segundo número", que es más claro para el usuario.
- **No se piden datos innecesarios:** el original asignaba `segundo = 0` y lo pasaba a `calcular()` aunque las operaciones de un solo valor no lo usaran.

---

## 6. Eliminación del método "todo en uno" `calcular()`

**Antes:**
```java
public static double calcular(int opcion, double primero, double segundo) {
    double r = -999;
    if (opcion == 1) {
        r = primero + segundo;
    } else if (opcion == 2) {
    // ... 12 ramas más
    return r;
}
```

**Después:** un método pequeño por operación.
```java
public static double suma(double numero, double numero2) { return numero + numero2; }
public static double celsiusAFahrenheit(double celsius) { return celsius * 1.8 + 32; }
public static double seno(double grados) { return Math.sin(Math.toRadians(grados)); }
// ...
```

**Por qué:**

- **Principio de responsabilidad única (la "S" de SOLID):** `calcular()` hacía 14 cosas distintas. Ahora cada método hace **una sola cosa** y su nombre dice cuál.
- **Nombres que se explican solos:** `calcular(10, x, 0)` no dice nada; `fahrenheitACelsius(x)` se entiende sin leer el cuerpo del método. Además, los parámetros tienen nombres con significado (`grados`, `base`, `exponente`, `celsius`) en lugar de `primero` y `segundo` para todo.
- **Sin números mágicos de opción:** el método ya no depende de que "10" signifique Fahrenheit→Celsius. Si se reordena el menú, los métodos de cálculo no cambian.
- **Sin valor centinela `-999`:** si llegaba una opción no contemplada, `calcular()` devolvía `-999`, un número que podría confundirse con un resultado real. Al desaparecer el método, desaparece ese riesgo.
- **Facilita las pruebas unitarias:** se puede escribir un test JUnit como `assertEquals(100, fahrenheitACelsius(212), 0.001)` sin tener que simular el menú. Con este test, el bug del apartado 2.1 se habría detectado al momento.
- **Reutilización:** los métodos son `public static`, así que otras clases pueden usarlos directamente.

---

## 7. Gestión de errores con excepciones

**Antes:** los errores se "resolvían" devolviendo valores inventados (0, la raíz del positivo, -999) o, en el caso de la entrada, no se gestionaban y el programa se cerraba.

**Después:**
```java
try {
    opcion = leerEntero(teclado, "Elige una opcion: ");
    switch (opcion) {
        // ...
        default:
            throw new AssertionError("Opción no válida. Prueba otra vez.");
    }
} catch (AssertionError | ArithmeticException | NumberFormatException e) {
    System.out.println();
    mostrarMensajeError(e.getMessage());
    System.out.println();
}
```

**Por qué:**

- **Separa el cálculo de la presentación:** los métodos de cálculo (`division`, `raizCuadrada`) **detectan** el problema y lanzan una excepción, pero no imprimen nada. Es `main` quien decide **cómo mostrarlo**. Así los métodos se pueden reutilizar en otro programa (por ejemplo, con interfaz gráfica) sin que impriman cosas por consola.
- **El programa no se detiene:** el `try/catch` está **dentro** del bucle `do-while`, así que después de un error se vuelve a mostrar el menú.
- **Multi-catch (`|`):** se capturan varios tipos de excepción en un solo bloque porque todos se tratan igual, evitando repetir código.

---

## 8. Mensajes de error con formato visual

**Nuevo en la versión refactorizada:**
```java
public static final String ROJO = "\u001B[31m";
public static final String FONDO_BLANCO = "\u001B[47m";
public static final String RESET = "\u001B[0m";

public static void mostrarMensajeError(String mensaje) {
    int padding = 3;
    int longitudTexto = mensaje.length() + 7; // +7 para "Error: "
    int anchoContenido = longitudTexto + (padding * 2);
    String espaciosBlancos = " ".repeat(anchoContenido);
    String paddingStr = " ".repeat(padding);

    System.out.println();
    System.out.println(ROJO + FONDO_BLANCO + espaciosBlancos + RESET);
    System.out.println(ROJO + FONDO_BLANCO + paddingStr + "Error: " + mensaje + paddingStr + RESET);
    System.out.println(ROJO + FONDO_BLANCO + espaciosBlancos + RESET);
    System.out.println();
}
```

**Por qué:**

- **Visibilidad:** un error en rojo dentro de una caja destaca frente al resto de la salida; un `println` normal se pierde entre las líneas del menú.
- **Un único punto de formato:** todos los errores pasan por el mismo método, así que si se quiere cambiar el estilo (color, márgenes…) se cambia en un solo sitio.
- **Caja adaptativa:** el ancho se calcula a partir de la longitud del mensaje con `String.repeat()` (Java 11+), de modo que la caja siempre encaja con el texto.
- **Códigos ANSI como constantes con nombre:** `ROJO` se entiende; `"\u001B[31m"` no. Y `RESET` asegura que el color no "contamine" el texto que se imprime después.


---

## 9. Constantes y valores mágicos

| Antes | Después | Motivo |
|---|---|---|
| `int opcion = 88;` | `int opcion = 0;` | El `88` era un valor arbitrario sin significado. Como el bucle es `do-while` (se ejecuta al menos una vez), el valor inicial da igual y `0` es el valor neutro natural. |
| `double r = -999;` | Eliminado | Valor centinela que podía confundirse con un resultado real. |
| `3.14` | `Math.toRadians()` | Se delega en la librería estándar, que usa π con precisión completa. |
| Códigos ANSI sueltos | `ROJO`, `FONDO_BLANCO`, `RESET` | Las constantes con nombre hacen el código autoexplicativo. |

---

## 10. Documentación con Javadoc

**Antes:** ningún método tenía comentarios.

**Después:** todos los métodos tienen Javadoc, por ejemplo:
```java
/**
 * Realiza la división de dos números.
 *
 * @param numero Primer número.
 * @param numero2 Segundo número.
 * @return La división de los dos números.
 * @throws ArithmeticException Si el segundo número es cero.
 */
```

**Por qué:**

- Los IDE muestran esta documentación al pasar el ratón por encima de una llamada al método.
- Con la herramienta `javadoc` se puede generar documentación HTML automáticamente.
- La etiqueta `@throws` avisa a quien use el método de que puede lanzar una excepción y en qué caso, algo que no se ve en la firma porque `ArithmeticException` es una excepción no comprobada (*unchecked*).

---

## 11. Pruebas: comparación de resultados

Se compilaron y ejecutaron ambas versiones con las mismas entradas:

| Prueba | Resultado esperado | Versión original | Versión refactorizada |
|---|---|---|---|
| 212 °F → Celsius | 100 | ❌ `194.22` | ✅ `100.0` |
| Seno de 90° | 1 | ❌ `0.894` | ✅ `1.0` |
| 5 ÷ 0 | Error | ❌ `0.0` | ✅ "No se puede dividir por cero" |
| √-9 | Error | ❌ `3.0` | ✅ "No se puede calcular la raíz cuadrada de un número negativo" |
| Escribir `abc` en el menú | Pedir de nuevo | ❌ El programa se cierra con `InputMismatchException` | ✅ Muestra error y continúa |

La versión original falla en las **cinco** pruebas; la refactorizada las supera todas.

---

## 12. Conclusión

La refactorización consigue los dos objetivos principales de cualquier refactorización:

1. **Corrección:** se arreglaron **cinco errores reales** (precedencia de operadores, seno en radianes, aproximación de π, división entre cero y raíz de negativos) y el programa ya no se cierra ante una entrada incorrecta.
2. **Calidad del código:** se aplicaron buenas prácticas como la responsabilidad única, DRY (no repetirse), separación entre datos, lógica y presentación, gestión de errores con excepciones, nombres descriptivos, constantes con nombre y documentación Javadoc.

Con los ajustes del apartado 12 (sobre todo el `case 0` y el mensaje duplicado), la calculadora quedaría completamente pulida.
