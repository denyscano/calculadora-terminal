package es.daw.calculadora;

import java.util.Scanner;

public class Calculadora {

    /**
     * Constante que representa el color rojo.
     */
    public static final String ROJO = "\u001B[31m";

    /**
     * Constante que representa el color de fondo blanco.
     */
    public static final String FONDO_BLANCO = "\u001B[47m";

    /**
     * Constante que representa el color de fondo blanco.
     */
    public static final String RESET = "\u001B[0m";

    /**
     * Constante que representa la conversión de kilómetros a millas.
     */
    public static final double KM_A_MILLAS = 1.60934;
    /**
     * Constante que representa la conversión de kilogramos a libras.
     */
    public static final double LIBRAS_POR_KILOGRAMOS = 2.20462;

    /**
     * Array con las operaciones disponibles en la calculadora.
     */
    private static final String[] OPERACIONES = {
        "1. Sumar",
        "2. Restar",
        "3. Multiplicar",
        "4. Dividir",
        "5. Potencia",
        "6. Raiz cuadrada",
        "7. Seno (grados)",
        "8. Coseno (grados)",
        "9. Celsius a Fahrenheit",
        "10. Fahrenheit a Celsius",
        "11. Kilometros a millas",
        "12. Millas a kilometros",
        "13. Kilogramos a libras",
        "14. Libras a kilogramos"};

    /**
     * Método principal que ejecuta la calculadora. Muestra un menú de
     * operaciones y permite al usuario seleccionar una opción para realizar
     * cálculos.
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        do {
            double resultado = 0;
            System.out.println();
            System.out.println("======================================");
            System.out.println("|       CALCULADORA SUPER TOTAL      |");
            System.out.println("======================================");

            for (String operacion : OPERACIONES) {
                System.out.println(operacion);
            }
            System.out.println();
            System.out.println("0. Salir");
            System.out.println();

            try {

                opcion = leerEntero(teclado, "Elige una opcion: ");

                switch (opcion) {
                    case 1 -> {
                        double primero = leerDoble(teclado, "Escribe el primer numero: ");
                        double segundo = leerDoble(teclado, "Escribe el segundo numero: ");
                        resultado = suma(primero, segundo);
                        System.out.println("El resultado de la suma es: " + resultado);
                    }
                    case 2 -> {
                        double primero = leerDoble(teclado, "Escribe el primer numero: ");
                        double segundo = leerDoble(teclado, "Escribe el segundo numero: ");
                        resultado = resta(primero, segundo);
                        System.out.println("El resultado de la resta es: " + resultado);
                    }
                    case 3 -> {
                        double primero = leerDoble(teclado, "Escribe el primer numero: ");
                        double segundo = leerDoble(teclado, "Escribe el segundo numero: ");
                        resultado = multiplicacion(primero, segundo);
                        System.out.println("El resultado de la multiplicacion es: " + resultado);
                    }
                    case 4 -> {
                        double primero = leerDoble(teclado, "Escribe el primer numero: ");
                        double segundo = leerDoble(teclado, "Escribe el segundo numero: ");
                        resultado = division(primero, segundo);
                        System.out.println("El resultado de la division es: " + resultado);
                    }
                    case 5 -> {
                        double primero = leerDoble(teclado, "Escribe la base: ");
                        double segundo = leerDoble(teclado, "Escribe el exponente: ");
                        resultado = potencia(primero, segundo);
                        System.out.println("El resultado de la potencia es: " + resultado);
                    }
                    case 6 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = raizCuadrada(primero);
                        System.out.println("La raiz es: " + resultado);
                    }
                    case 7 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = seno(primero);
                        System.out.println("El seno de " + primero + " grados es " + resultado);
                    }
                    case 8 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = coseno(primero);
                        System.out.println("El coseno de " + primero + " grados es " + resultado);
                    }
                    case 9 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = celsiusAFahrenheit(primero);
                        System.out.println("La temperatura en Fahrenheit es: " + resultado);
                    }
                    case 10 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = fahrenheitACelsius(primero);
                        System.out.println("La temperatura en Celsius es: " + resultado);
                    }
                    case 11 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = kilometrosAMillas(primero);
                        System.out.println("La distancia en millas es: " + resultado);
                    }
                    case 12 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = millasAKilometros(primero);
                        System.out.println("La distancia en kilometros es: " + resultado);
                    }
                    case 13 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = kilogramosALibras(primero);
                        System.out.println("El peso en libras es: " + resultado);
                    }
                    case 14 -> {
                        double primero = leerDoble(teclado, "Escribe el valor: ");
                        resultado = librasAKilogramos(primero);
                        System.out.println("El peso en kilogramos es: " + resultado);
                    }
                    case 0 -> {
                        System.out.println();
                        System.out.println("Saliendo de la calculadora. ¡Hasta luego!");
                        System.out.println();
                    }
                    default -> {
                        System.out.println();
                        mostrarMensajeError("Opción no válida. Por favor, elige una opción del 0 al 14.");
                        System.out.println();
                    }
                }
            } catch (ArithmeticException e) {
                System.out.println();
                mostrarMensajeError(e.getMessage());
                System.out.println();
            }

        } while (opcion != 0);

        teclado.close();
    }

    /**
     * Lee un número entero del usuario.
     *
     * @param teclado El Scanner desde el que se lee la entrada.
     * @param mensaje El mensaje a mostrar al usuario.
     * @return El número leído.
     */
    public static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int numero = Integer.parseInt(teclado.nextLine());
                return numero;
            } catch (NumberFormatException e) {
                mostrarMensajeError("Debes introducir un número entero.");
            }
        }
    }

    /**
     * Lee un número de tipo double del usuario.
     *
     * @param teclado El Scanner desde el que se lee la entrada.
     * @param mensaje El mensaje a mostrar al usuario.
     * @return El número leído.
     */
    public static double leerDoble(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double numero = Double.parseDouble(teclado.nextLine());
                return numero;
            } catch (NumberFormatException e) {
                mostrarMensajeError("Debes introducir un número válido.");
            }
        }
    }

    /**
     * Muestra un mensaje de error personalizado por consola con formato visual
     * predeterminado. La caja se adapta automáticamente al tamaño del texto
     * recibido por parámetro.
     *
     * @param mensaje El texto específico que describe el error ocurrido.
     */
    public static void mostrarMensajeError(String mensaje) {
        // 1. Definimos un margen estético a cada lado del texto (por ejemplo, 3
        // espacios)
        int padding = 3;

        // 2. Calculamos el ancho total de la línea de texto interior
        int longitudTexto = mensaje.length() + 7; // +7 para incluir "Error: " y los espacios
        int anchoContenido = longitudTexto + (padding * 2);

        // 3. Creamos una cadena con espacios en blanco exactamente del ancho calculado
        String espaciosBlancos = " ".repeat(anchoContenido);

        // 4. Construimos los márgenes izquierdo y derecho para centrar el texto
        String paddingStr = " ".repeat(padding);

        // 5. Imprimimos la caja con los colores
        System.out.println();
        System.out.println(ROJO + FONDO_BLANCO + espaciosBlancos + RESET);
        System.out.println(ROJO + FONDO_BLANCO + paddingStr + "Error: " + mensaje + paddingStr + RESET);
        System.out.println(ROJO + FONDO_BLANCO + espaciosBlancos + RESET);
        System.out.println();
    }

    /**
     * Realiza la suma de dos números.
     *
     * @param numero Primer número.
     * @param numero2 Segundo número.
     * @return La suma de los dos números.
     */
    public static double suma(double numero, double numero2) {
        return numero + numero2;
    }

    /**
     * Realiza la resta de dos números.
     *
     * @param numero Primer número.
     * @param numero2 Segundo número.
     * @return La resta de los dos números.
     */
    public static double resta(double numero, double numero2) {
        return numero - numero2;
    }

    /**
     * Realiza la multiplicación de dos números.
     *
     * @param numero Primer número.
     * @param numero2 Segundo número.
     * @return La multiplicación de los dos números.
     */
    public static double multiplicacion(double numero, double numero2) {
        return numero * numero2;
    }

    /**
     * Realiza la división de dos números.
     *
     * @param numero Primer número.
     * @param numero2 Segundo número.
     * @return La división de los dos números.
     * @throws ArithmeticException Si el segundo número es cero.
     */
    public static double division(double numero, double numero2) {
        if (numero2 == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        } else {
            return numero / numero2;
        }
    }

    /**
     * Calcula la potencia de un número.
     *
     * @param base La base.
     * @param exponente El exponente.
     * @return La base elevada al exponente.
     */
    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    /**
     * Calcula la raíz cuadrada de un número.
     *
     * @param numero El número del que se quiere calcular la raíz cuadrada.
     * @return La raíz cuadrada del número.
     * @throws ArithmeticException Si el número es negativo.
     */
    public static double raizCuadrada(double numero) {
        if (numero < 0) {
            throw new ArithmeticException("No se puede calcular la raíz cuadrada de un número negativo");
        } else {
            return Math.sqrt(numero);
        }
    }

    /**
     * Calcula el seno de un ángulo dado en grados.
     *
     * @param grados El ángulo en grados.
     * @return El seno del ángulo.
     */
    public static double seno(double grados) {
        return Math.sin(Math.toRadians(grados));
    }

    /**
     * Calcula el coseno de un ángulo dado en grados.
     *
     * @param grados El ángulo en grados.
     * @return El coseno del ángulo.
     */
    public static double coseno(double grados) {
        return Math.cos(Math.toRadians(grados));
    }

    /**
     * Convierte una temperatura de Celsius a Fahrenheit.
     *
     * @param celsius La temperatura en grados Celsius.
     * @return La temperatura convertida a grados Fahrenheit.
     */
    public static double celsiusAFahrenheit(double celsius) {
        return celsius * 1.8 + 32;
    }

    /**
     * Convierte una temperatura de Fahrenheit a Celsius.
     *
     * @param fahrenheit La temperatura en grados Fahrenheit.
     * @return La temperatura convertida a grados Celsius.
     */
    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    /**
     * Convierte una distancia de kilómetros a millas.
     *
     * @param kilometros La distancia en kilómetros.
     * @return La distancia convertida a millas.
     */
    public static double kilometrosAMillas(double kilometros) {
        return kilometros / KM_A_MILLAS;
    }

    /**
     * Convierte una distancia de millas a kilómetros.
     *
     * @param millas La distancia en millas.
     * @return La distancia convertida a kilómetros.
     */
    public static double millasAKilometros(double millas) {
        return millas * KM_A_MILLAS;
    }

    /**
     * Convierte un peso de kilogramos a libras.
     *
     * @param kilogramos El peso en kilogramos.
     * @return El peso convertido a libras.
     */
    public static double kilogramosALibras(double kilogramos) {
        return kilogramos * LIBRAS_POR_KILOGRAMOS;
    }

    /**
     * Convierte un peso de libras a kilogramos.
     *
     * @param libras El peso en libras.
     * @return El peso convertido a kilogramos.
     */
    public static double librasAKilogramos(double libras) {
        return libras / LIBRAS_POR_KILOGRAMOS;
    }

}
