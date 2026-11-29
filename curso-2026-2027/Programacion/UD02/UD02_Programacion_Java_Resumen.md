# UD02 — Programación en Java: resumen de estudio

> **DAW · Programación · Curso 2026–2027**  
> Apuntes de repaso basados en los apartados de la UD02 estudiados en clase. Incluyen ejemplos simplificados para consultar mientras practicamos.

## Índice

1. [Introducción](#1-introducción)
2. [Variables e identificadores](#2-variables-e-identificadores)
3. [Tipos de datos](#3-tipos-de-datos)
4. [Literales de los tipos primitivos](#4-literales-de-los-tipos-primitivos)
5. [Operadores y expresiones](#5-operadores-y-expresiones)
6. [Conversión de tipo](#6-conversión-de-tipo)
7. [Comentarios y Javadoc](#7-comentarios-y-javadoc)
8. [Chuleta de repaso](#8-chuleta-de-repaso)

---

## 1. Introducción

Java es un lenguaje de programación con tipos definidos. El código fuente se escribe en archivos `.java`, se compila con `javac` y se ejecuta mediante `java` sobre la JVM.

```bash
javac -encoding UTF-8 HolaMundo.java
java HolaMundo
```

Ejemplo mínimo:

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("Hola, mundo");
    }
}
```

- `System.out.println(...)` muestra información por consola.
- Las instrucciones suelen terminar en `;`.
- Las llaves `{ }` delimitan bloques.
- Java distingue mayúsculas y minúsculas: `edad` y `Edad` no son el mismo identificador.

## 2. Variables e identificadores

Una **variable** permite guardar un valor de un tipo determinado.

```java
int unidades = 3;
unidades = 5; // Cambiamos su valor
```

- **Declarar:** `int unidades;`
- **Inicializar:** `int unidades = 3;`
- **Asignar otro valor:** `unidades = 5;`
- `=` **asigna**; `==` **compara**.
- Los identificadores deben respetar las reglas de nombres de Java y no pueden ser palabras reservadas.
- Como convención, las variables y métodos usan `camelCase`, por ejemplo `precioCentimos`.

## 3. Tipos de datos

### Tipos primitivos

| Tipo | Uso habitual | Ejemplo |
|---|---|---|
| `byte` | Entero pequeño | `byte nivel = 10;` |
| `short` | Entero | `short cantidad = 100;` |
| `int` | Entero habitual | `int edad = 40;` |
| `long` | Entero de mayor rango | `long total = 3000000000L;` |
| `float` | Decimal de precisión simple | `float precio = 2.5f;` |
| `double` | Decimal de doble precisión | `double radio = 3.14;` |
| `char` | Unidad de carácter UTF-16 | `char inicial = 'M';` |
| `boolean` | Verdadero o falso | `boolean activo = true;` |

`String` **no es un tipo primitivo**: es una clase para trabajar con texto.

```java
String lenguaje = "Java";
```

**Atención:** `char` usa comillas simples (`'A'`); `String` usa comillas dobles (`"Java"`).

## 4. Literales de los tipos primitivos

Un **literal** es un valor escrito directamente en el código.

```java
int unidades = 25;       // Literal entero
long poblacion = 3000L;  // Sufijo L
float peso = 2.5f;       // Sufijo f
double medida = 2.5;     // Decimal habitual
char letra = 'A';        // char
boolean listo = false;   // boolean
```

- Los guiones bajos pueden facilitar la lectura de números: `16_777_217`.
- Los literales enteros pueden expresarse en distintas bases; no confundas su escritura con el valor que representan.
- `null` indica ausencia de objeto en una referencia; no es un valor de los tipos numéricos ni de `boolean`.

## 5. Operadores y expresiones

Una **expresión** combina valores, variables y operadores para producir un resultado.

### 5.1. Operadores aritméticos

| Operador | Operación | Ejemplo | Resultado |
|---|---|---|---|
| `+` | Suma | `5 + 2` | `7` |
| `-` | Resta | `5 - 2` | `3` |
| `*` | Multiplicación | `5 * 2` | `10` |
| `/` | División | `7 / 2` | `3` |
| `%` | Resto | `7 % 2` | `1` |

**División entera:** si ambos operandos son enteros, `7 / 2` da `3`, no `3.5`.

```java
System.out.println(7 / 2);   // 3
System.out.println(7.0 / 2); // 3.5
```

**`%` no significa porcentaje:** devuelve el resto de una división.

```java
System.out.println(25 % 3); // 1: 3 × 8 = 24; sobra 1
```

La división entera entre cero provoca una excepción. En cálculos decimales pueden aparecer valores especiales como `Infinity` y `NaN`.

### 5.2. Promoción numérica

En operaciones numéricas Java puede promocionar operandos a un tipo común. Para las operaciones aritméticas binarias estudiadas, la jerarquía relevante es:

`double` → `float` → `long` → `int`

`byte`, `short` y `char` suelen promocionarse a `int` al operar. La promoción ocurre **durante la operación**; no depende del tipo de la variable donde se guarda después el resultado.

### 5.3. Incremento y decremento

- `++` suma **1** a su variable.
- `--` resta **1** a su variable.
- **Prefijo:** `++x` modifica primero y utiliza después.
- **Postfijo:** `x++` utiliza primero y modifica después.

```java
int x = 3;
int y = x++;
// y = 3; x = 4
```

```java
int x = 3;
int y = ++x;
// y = 4; x = 4
```

**Truco:** el incremento afecta a `x`, no a `y`. Lo que cambia es el valor que se asigna a `y`.

Como instrucciones independientes, `x++;` y `++x;` dejan el mismo valor final.

### 5.4. Asignación compuesta

```java
int unidades = 3;
unidades += 2; // 5
unidades *= 4; // 20
unidades -= 1; // 19
unidades /= 2; // 9: división entera
unidades %= 4; // 1: resto
```

`x += 2` significa sumar 2 a `x` y guardar el resultado. La asignación compuesta incorpora una conversión al tipo de destino y no siempre es literalmente equivalente a escribir `x = x + 2`.

```java
short cantidad = 10;
// cantidad = cantidad + 5; // No compila: la suma produce int
cantidad += 5;             // Sí compila
```

### 5.5. Comparaciones

Todas estas comparaciones producen un `boolean` (`true` o `false`).

| Operador | Significado | Ejemplo |
|---|---|---|
| `<` | Menor que | `3 < 8` |
| `<=` | Menor o igual que | `3 <= 3` |
| `>` | Mayor que | `8 > 3` |
| `>=` | Mayor o igual que | `8 >= 8` |
| `==` | Igual a | `3 == 3` |
| `!=` | Distinto de | `3 != 8` |

**Truco personal:** pico hacia la **derecha** `>` = **mayor que**; pico hacia la **izquierda** `<` = **menor que**. Comprueba siempre la lectura completa: `8 > 3` se lee «8 es mayor que 3».

```java
int unidades = 3;
boolean hayStock = unidades > 0;    // true
boolean esUnaUnidad = unidades == 1; // false
```

**Texto:** con `String`, `==` compara identidad de referencias, no el contenido. Para comparar contenido usa `.equals()`.

```java
String a = new String("Java");
String b = new String("Java");
System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

Si una referencia puede ser `null`, una alternativa segura es `"Java".equals(a)`.

### 5.6. Operadores lógicos y cortocircuito

| Operador | Significado | Cuándo es `true` |
|---|---|---|
| `!` | NO | Invierte un booleano |
| `&&` | Y | Ambas condiciones son verdaderas |
| `\|\|` | O | Al menos una condición es verdadera |
| `^` | O exclusiva | Los dos booleanos son diferentes |

**Cortocircuito:**

- `&&` no evalúa la segunda condición si la primera es `false`.
- `||` no evalúa la segunda condición si la primera es `true`.

```java
int divisor = 0;
boolean resultado = divisor != 0 && 10 / divisor > 1;
// false, sin intentar dividir entre cero
```

Los operadores booleanos `&` y `|` evalúan ambos operandos, sin cortocircuito.

Para comprobar intervalos:

```java
boolean notaValida = nota >= 0 && nota <= 10;
```

No escribas `0 <= nota <= 10` en Java.

### 5.7. Concatenación y métodos de texto

Si interviene un `String`, `+` puede **concatenar** (unir textos). La agrupación importa:

```java
System.out.println("Total: " + 2 + 3);   // Total: 23
System.out.println("Total: " + (2 + 3)); // Total: 5
System.out.println(2 + 3 + " elementos"); // 5 elementos
```

Métodos importantes de `String`:

| Método | Función |
|---|---|
| `length()` | Devuelve la longitud en unidades UTF-16 |
| `equals(...)` | Compara contenido |
| `substring(inicio, fin)` | Extrae texto desde `inicio` incluido hasta `fin` excluido |

```java
String texto = "Programacion";
System.out.println(texto.length());        // 12
System.out.println(texto.substring(0, 4)); // Prog
```

**Los índices empiezan en 0.** El rango de `substring` debe existir dentro del texto.

### 5.8. Precedencia, asociatividad y evaluación

- **Precedencia:** determina cómo se agrupan operadores de distintas prioridades.
- **Asociatividad:** resuelve agrupaciones entre operadores de igual precedencia.
- **Evaluación:** Java evalúa los operandos de izquierda a derecha, con las excepciones de cortocircuito que correspondan.

Orden simplificado de mayor a menor precedencia: postfijos; unarios/cast; `* / %`; `+ -`; desplazamientos; relacionales; igualdad; `&`, `^`, `|`; `&&`; `||`; `?:`; asignación.

```java
System.out.println(5 + 2 * 3 - 1); // 10
System.out.println(10 / 2 * 5);    // 25
```

Los paréntesis permiten dejar clara la agrupación. `instanceof` comprueba compatibilidad con un tipo de referencia; se estudiará con objetos.

---

## 6. Conversión de tipo

**Convertir no garantiza conservar exactamente el valor.** También hay que distinguir entre convertir números e interpretar texto.

### 6.1. Conversión numérica frente a interpretación de texto

```java
int cantidad = 5;
double cantidadDecimal = cantidad; // Conversión numérica
int leido = Integer.parseInt("5"); // Texto a número
```

### 6.2. Ampliación (*widening*)

Recorridos de conversiones permitidas:

```text
byte → short → int → long → float → double
char ─────────→ int → long → float → double
```

Se permiten saltos hacia delante, pero **mayor rango no garantiza precisión exacta**.

```java
int original = 16_777_217;
float aproximado = original;
System.out.println((int) aproximado); // 16777216
```

### 6.3. Reducción y cast (*narrowing*)

El cast tiene la forma `(tipo) expresion`:

```java
double pi = 3.14159;
int parteEntera = (int) pi; // 3
byte reducido = (byte) 130; // -126
```

Convertir `double` a `int` descarta la parte fraccionaria **hacia cero**: `(int) -3.9` es `-3`. No es redondeo. Una reducción puede cambiar el valor por desbordamiento o pérdida de información.

### 6.4. Importa cuándo se convierte

```java
int suma = 7;
int cantidad = 2;
double a = suma / cantidad;           // 3.0
double b = (double) (suma / cantidad); // 3.0
double c = (double) suma / cantidad;   // 3.5
```

En `a` y `b`, la división entera ocurre antes de convertir. En `c`, un operando se convierte antes de dividir.

### 6.5. El contexto importa

```java
byte a = 10; // Constante que cabe en byte
int dato = 10;
// byte b = dato; // No compila
byte b = (byte) dato;
```

No puedes convertir `boolean` en un número mediante un cast, ni convertir `(int) "125"` para interpretar texto.

### 6.6. Texto ↔ dato

```java
int unidades = Integer.parseInt("125");
double radio = Double.parseDouble("3.1415");
boolean activo = Boolean.parseBoolean("true");
String salida = String.valueOf(unidades);
```

- `Integer.parseInt(...)` puede lanzar `NumberFormatException` por formato inválido o fuera de rango.
- `Double.parseDouble(...)` usa **punto decimal**, no coma; puede interpretar `NaN` e infinito.
- `Boolean.parseBoolean(...)` solo devuelve `true` para `"true"`, sin distinguir mayúsculas/minúsculas; otros textos, incluido `null`, dan `false`.

### 6.7. Cast frente a redondeo

| Expresión | Resultado |
|---|---|
| `(int) 3.5` | `3` |
| `Math.round(3.5)` | `4` |
| `Math.ceil(3.5)` | `4.0` |
| `Math.floor(3.5)` | `3.0` |
| `Math.round(-3.5)` | `-3` |

`Math.round(double)` devuelve `long`; `Math.round(float)` devuelve `int`. `ceil` y `floor` devuelven `double`. `printf("%.2f", valor)` da formato a la salida, pero **no modifica** el valor almacenado.

---

## 7. Comentarios y Javadoc

Los comentarios **no se ejecutan**. Deben explicar decisiones, propósito y limitaciones, no repetir instrucciones obvias.

### 7.1. Formatos

```java
// Comentario de una línea

/*
 * Comentario de bloque
 * de varias líneas.
 */

/**
 * Comentario de documentación Javadoc.
 */
```

- `//` llega hasta el final de la línea.
- `/* ... */` puede ocupar varias líneas y no admite anidamiento de comentarios de bloque.
- `/** ... */` permite documentar declaraciones y generar documentación con `javadoc`.
- Java moderno admite `///` para documentación Markdown; en el módulo se usa el formato tradicional.

### 7.2. Etiquetas Javadoc

| Etiqueta | Uso |
|---|---|
| `@author` | Autoría de clase o interfaz |
| `@version` | Versión de clase o interfaz |
| `@param nombre` | Describe un parámetro, con su nombre exacto |
| `@return` | Describe el resultado de un método no `void` |
| `@throws` | Explica cuándo puede lanzarse una excepción |
| `{@code texto}` | Muestra código dentro de la descripción |

### 7.3. Ejemplo documentado

```java
/**
 * Ejemplo didáctico de diferencia entre años, no de edad exacta.
 * @version 1.0
 */
public class CalculadoraEdad {
    private CalculadoraEdad() {
    }

    /**
     * Calcula la diferencia entre dos años.
     * Precondición: {@code 0 <= anioNacimiento <= anioReferencia <= 9999}.
     * No comprueba si ya se ha celebrado el cumpleaños.
     * @param anioNacimiento año de nacimiento
     * @param anioReferencia año de referencia
     * @return diferencia entre años, no necesariamente edad cumplida
     */
    public static int calcularEdadAproximada(int anioNacimiento,
                                             int anioReferencia) {
        return anioReferencia - anioNacimiento;
    }

    /**
     * Muestra una prueba fija.
     * @param args argumentos no utilizados
     */
    public static void main(String[] args) {
        int diferencia = calcularEdadAproximada(2008, 2026);
        System.out.println("Diferencia de años: " + diferencia);
    }
}
```

**Precondición documentada ≠ validación implementada.** Restar años no calcula necesariamente la edad exacta porque faltan mes y día.

### 7.4. Compilar, ejecutar y generar documentación

```bash
javac -encoding UTF-8 CalculadoraEdad.java
java CalculadoraEdad
javadoc -encoding UTF-8 -docencoding UTF-8 -charset UTF-8 -author -version -d docs CalculadoraEdad.java
```

Abre `docs/index.html` para consultar la documentación generada. Antes de entregar, revisa que los comentarios sean actuales, útiles, correctos y no contengan datos personales innecesarios.

---

## 8. Chuleta de repaso

### Errores que conviene evitar

| Confusión | Regla para recordarla |
|---|---|
| `=` y `==` | `=` asigna; `==` compara |
| `<` y `>` | `3 < 8` (menor); `8 > 3` (mayor) |
| `x++` y `++x` | Detrás: usa y luego incrementa. Delante: incrementa y luego usa |
| `7 / 2` | Si ambos son enteros, da `3` |
| `%` | Es **resto**, no porcentaje |
| `&&` y `||` | Y: deben cumplirse ambas. O: basta una |
| `String ==` y `.equals()` | `.equals()` compara el contenido del texto |
| `substring(0, 4)` | Incluye posición 0 y excluye posición 4 |
| `(int) 3.5` | Da `3`; no redondea |
| `Math.round(3.5)` | Da `4` |
| `(double) (7 / 2)` | Da `3.0`: la división entera ya ocurrió |
| `(double) 7 / 2` | Da `3.5`: se convierte antes de dividir |
| `"125"` y `125` | El primero es texto; el segundo, número |
| `@return` en `main` | No corresponde: `main` devuelve `void` |

### Preparación para la práctica

1. Crear un archivo `.java` con una clase y `main`.
2. Declarar variables e imprimir sus valores.
3. Probar operaciones aritméticas, división entera y resto.
4. Comparar `x++` y `++x` con resultados visibles.
5. Practicar comparaciones y operadores lógicos.
6. Concatenar textos y usar `length()`, `equals()` y `substring()`.
7. Probar conversiones y diferencias entre cast y redondeo.
8. Añadir comentarios y generar Javadoc.

> **Nota de estudio:** el objetivo no es memorizar toda la tabla de precedencia o cada caso excepcional, sino comprender los conceptos y comprobarlos escribiendo programas pequeños. Los ejercicios se realizarán después de terminar la teoría.

### Referencias del material estudiado

- [JLS 25 — Expresiones y operadores](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html)
- [JLS 25 — Conversiones](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html)
- [Java 25 — API String](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html)
- [Javadoc — Especificación](https://docs.oracle.com/en/java/javase/25/docs/specs/javadoc/doc-comment-spec.html)

