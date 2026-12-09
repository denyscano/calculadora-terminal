package es.daw.calculadora;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class CalculadoraTests {

    @Test
    void testLeerEntero() {
        Scanner sc = new Scanner("42\n");
        int resultado = Calculadora.leerEntero(sc, "Introduce un número: ");
        assertEquals(42, resultado);
    }

    @Test
    void testLeerDouble() {
        Scanner sc = new Scanner("3.14\n");
        double resultado = Calculadora.leerDoble(sc, "Introduce un número: ");
        assertEquals(3.14, resultado);
    }

    @Test
    public void testSuma() {
        double resultado = Calculadora.suma(2, 3);
        assertEquals(5, resultado);
    }

    @Test
    public void testResta() {
        double resultado = Calculadora.resta(5, 3);
        assertEquals(2, resultado);
    }

    @Test
    public void testMultiplicacion() {
        double resultado = Calculadora.multiplicacion(4, 3);
        assertEquals(12, resultado);
    }

    @Test
    public void testDivision() {
        double resultado = Calculadora.division(10, 2);
        assertEquals(5, resultado);
    }

    @Test
    void division_entre_cero_lanza_excepcion() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> Calculadora.division(5, 0));
        assertEquals("No se puede dividir por cero", exception.getMessage());
    }

    @Test
    void testPotencia() {
        double resultado = Calculadora.potencia(2, 3);
        assertEquals(8, resultado);
    }

    @Test
    void testRaizCuadrada() {
        double resultado = Calculadora.raizCuadrada(16);
        assertEquals(4, resultado);
    }

    @Test
    void testSeno() {
        double resultado = Calculadora.seno(30);
        assertEquals(0.5, resultado, 0.0001);
    }

    @Test
    void testCoseno() {
        double resultado = Calculadora.coseno(60);
        assertEquals(0.5, resultado, 0.0001);
    }

    @Test
    void testCelsiusAFarenheit() {
        double resultado = Calculadora.celsiusAFahrenheit(0);
        assertEquals(32, resultado);
    }

    @Test
    void testFarenheitACelsius() {
        double resultado = Calculadora.fahrenheitACelsius(50);
        assertEquals(10, resultado, 0.01);
    }

    @Test
    void testKmAMillas() {
        double resultado = Calculadora.kilometrosAMillas(25);
        assertEquals(15.53428, resultado, 0.1);
    }

    @Test
    void testMillasAKm() {
        double resultado = Calculadora.millasAKilometros(15.53428);
        assertEquals(24.9999381752, resultado, 0.01);
    }

    @Test
    void testKilogramosALibras() {
        double resultado = Calculadora.kilogramosALibras(10);
        assertEquals(22.0462, resultado, 0.1);
    }

    @Test
    void testLibrasAKilogramos() {
        double resultado = Calculadora.librasAKilogramos(22.0462);
        assertEquals(10, resultado, 0.1);
    }

    @Test
    public void testSumar() {
        double result = Calculadora.suma(2, 2);
        assertEquals(4.0, result);
    }

    @Test
    public void testRestar() {
        double result = Calculadora.resta(2, 2);
        assertEquals(0.0, result);
    }

    @Test
    void testMostrarMensajeError() {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(salida));
        try {
            Calculadora.mostrarMensajeError("Algo falló");
        } finally {
            System.setOut(original);
        }
        assertTrue(salida.toString().contains("Error: Algo falló"));
    }
}
