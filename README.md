# Calculadora Super Total

Calculadora de terminal escrita en Java. Hace operaciones aritméticas, funciones trigonométricas y conversiones de unidades a través de un menú interactivo, y controla los errores de entrada sin que el programa se cierre.

---

## Funcionalidades

| Opción | Operación | Datos que pide |
|:---:|---|---|
| 1 | Sumar | Dos números |
| 2 | Restar | Dos números |
| 3 | Multiplicar | Dos números |
| 4 | Dividir | Dos números |
| 5 | Potencia | Base y exponente |
| 6 | Raíz cuadrada | Un número |
| 7 | Seno | Ángulo en grados |
| 8 | Coseno | Ángulo en grados |
| 9 | Celsius → Fahrenheit | Temperatura |
| 10 | Fahrenheit → Celsius | Temperatura |
| 11 | Kilómetros → Millas | Distancia |
| 12 | Millas → Kilómetros | Distancia |
| 13 | Kilogramos → Libras | Peso |
| 14 | Libras → Kilogramos | Peso |
| 0 | Salir | — |

### Control de errores

- **Entrada no numérica:** si se escribe algo que no es un número, se muestra un aviso y se vuelve a pedir el dato.
- **División entre cero:** se informa del error en lugar de devolver un resultado falso.
- **Raíz cuadrada de un número negativo:** se informa del error.
- **Mensajes destacados:** los errores aparecen en una caja de texto rojo sobre fondo blanco (códigos de color ANSI) que se adapta a la longitud del mensaje.

---

## Instalación y ejecución

1. Clona el repositorio:

   ```bash
   git clone https://github.com/denyscano/calculadora-terminal.git
   cd calculadora-terminal
   ```

2. Compila el código:

   ```bash
   javac -d out $(find . -name "Calculadora.java")
   ```

3. Ejecuta la calculadora:

   ```bash
   java -cp out es.daw.calculadora.Calculadora
   ```

>  Los números decimales se escriben con **punto**: `3.5`, no `3,5`.

---

## Ejemplo de uso

```
======================================
|       CALCULADORA SUPER TOTAL      |
======================================
1. Sumar
2. Restar
...
14. Libras a kilogramos

0. Salir

Elige una opcion: 10
Escribe el valor: 212
La temperatura en Celsius es: 100.0
```

Ejemplo de error:

```
Elige una opcion: 4
Escribe el primer numero: 5
Escribe el segundo numero: 0

   Error: No se puede dividir por cero
```

---

## Estructura del código

Todo el programa está en la clase `es.daw.calculadora.Calculadora`:

| Parte | Descripción |
|---|---|
| `main` | Muestra el menú en bucle y dirige cada opción con un `switch`. |
| `leerEntero` / `leerDoble` | Leen datos por teclado, los validan y los vuelven a pedir si no son correctos. |
| `mostrarMensajeError` | Muestra los errores con formato visual. |
| Métodos de cálculo | Un método para cada operación (`suma`, `division`, `seno`, `celsiusAFahrenheit`…), todos documentados con Javadoc. |
| Constantes | Colores ANSI y factores de conversión (`1.60934` km por milla, `2.20462` libras por kilogramo). |

---

## Ramas

| Rama | Uso |
|---|---|
| `main` | Versión estable |
| `develop` | Desarrollo y cambios en curso |

---

## Documentación (Javadoc)

Para generar la documentación en la carpeta `docs`:

```bash
javadoc -d docs -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -sourcepath src/main/java -subpackages es.daw

```

Después abre `docs/index.html` en el navegador.

## Autor

 Autor

**Roberto Guisado Garcia** · [GitHub](https://github.com/robertoguisado1)
**Denys D. Sifonte Cano** · [GitHub](https://github.com/denyscano)

