package es.daw.calculadora;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraMainTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream salida;
    private final Calculadora calculadora = new Calculadora();

    @BeforeEach
    void preparar() {
        salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida));
    }

    @AfterEach
    void restaurar() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private String ejecutarMain(String entradaUsuario) {
        System.setIn(new ByteArrayInputStream(entradaUsuario.getBytes()));
        Calculadora.main(new String[]{});
        return salida.toString();
    }

    @Test
    void testSalirDirectamente() {
        String out = ejecutarMain("0\n");
        assertTrue(out.contains("CALCULADORA SUPER TOTAL"));
    }

    @Test
    void testSuma() {
        // opción 1, números 2 y 3, luego salir
        String out = ejecutarMain("1\n2\n3\n0\n");
        assertTrue(out.contains("El resultado de la suma es: 5.0"));
    }

    @Test
    void testDivisionPorCero() {
        String out = ejecutarMain("4\n5\n0\n0\n");
        assertTrue(out.contains("No se puede dividir por cero"));
    }

    @Test
    void testRaizNegativa() {
        String out = ejecutarMain("6\n-4\n0\n");
        assertTrue(out.contains("No se puede calcular la raíz cuadrada de un número negativo"));
    }

    @Test
    void testOpcionNoValida() {
        String out = ejecutarMain("99\n0\n");
        assertTrue(out.contains("Opción no válida"));
    }

    @Test
    void testEntradaNoNumericaVuelveAPedir() {
        // "abc" no es entero: leerEntero muestra error y repite; luego "0" sale
        String out = ejecutarMain("abc\n0\n");
        assertTrue(out.contains("Debes introducir un número entero"));
    }

    @Test
    void testConversionTemperatura() {
        String out = ejecutarMain("9\n100\n0\n");
        assertTrue(out.contains("La temperatura en Fahrenheit es: 212.0"));
    }

    @Test
    void testResta() {
        String out = ejecutarMain("2\n10\n4\n0\n");
        assertTrue(out.contains("El resultado de la resta es: 6.0"));
    }

    @Test
    void testMultiplicacion() {
        String out = ejecutarMain("3\n3\n4\n0\n");
        assertTrue(out.contains("El resultado de la multiplicacion es: 12.0"));
    }

    @Test
    void testPotencia() {
        String out = ejecutarMain("5\n2\n3\n0\n");
        assertTrue(out.contains("El resultado de la potencia es: 8.0"));
    }

    @Test
    void testSeno() {
        String out = ejecutarMain("7\n90\n0\n");
        assertTrue(out.contains("El seno de 90.0 grados es 1.0"));
    }

    @Test
    void testCoseno() {
        String out = ejecutarMain("8\n60\n0\n");
        assertTrue(out.contains("El coseno de 60.0 grados es"));
    }

    @Test
    void testFahrenheitACelsius() {
        String out = ejecutarMain("10\n212\n0\n");
        assertTrue(out.contains("La temperatura en Celsius es: 100.0"));
    }

    @Test
    void testKilometrosAMillas() {
        String out = ejecutarMain("11\n100\n0\n");
        assertTrue(out.contains("La distancia en millas es: 62.0"));
    }

    @Test
    void testMillasAKilometros() {
        String out = ejecutarMain("12\n10\n0\n");
        assertTrue(out.contains("La distancia en kilometros es: 16.0"));
    }

    @Test
    void testKilogramosALibras() {
        String out = ejecutarMain("13\n10\n0\n");
        assertTrue(out.contains("El peso en libras es: 22.0"));
    }

    @Test
    void testLibrasAKilogramos() {
        String out = ejecutarMain("14\n22\n0\n");
        assertTrue(out.contains("El peso en kilogramos es: 10.0"));
    }

    @Test
    void testDecimalNoValidoVuelveAPedir() {
        // "abc" no es decimal: leerDoble muestra error y repite; luego 2 y 3
        String out = ejecutarMain("1\nabc\n2\n3\n0\n");
        assertTrue(out.contains("Debes introducir un número válido"));
        assertTrue(out.contains("El resultado de la suma es: 5.0"));
    }

    @Test
    void testDivisionCorrecta() {
        String out = ejecutarMain("4\n10\n2\n0\n");
        assertTrue(out.contains("El resultado de la division es: 5.0"));
    }

    @Test
    void testRaizPositiva() {
        String out = ejecutarMain("6\n16\n0\n");
        assertTrue(out.contains("La raiz es: 4.0"));
    }
}
