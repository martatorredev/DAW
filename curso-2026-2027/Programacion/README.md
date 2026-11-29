# Programación · DAW 2026–2027

Apuntes y ejercicios de **Programación**, con Java como lenguaje de referencia. Este espacio recoge lo que voy aprendiendo, desde los fundamentos hasta el uso de clases, objetos y métodos.

**Entorno de trabajo:** Java 25 · Visual Studio Code · terminal de Ubuntu.

## Unidades

| Unidad | Contenidos | Material público |
| --- | --- | --- |
| UD01 | Introducción a la programación y puesta en marcha del entorno | Pendiente de preparar apuntes propios para compartir. |
| UD02 | Variables, tipos, expresiones y primeros programas | [Resumen de la UD02](UD02/UD02_Programacion_Java_Resumen.md) · [HolaMundo.java](UD02/HolaMundo.java) |
| UD03 | Utilización de objetos: clases, referencias, constructores, métodos, paquetes y consola | Material de estudio público en preparación. |
| UD04 | Siguiente unidad | Pendiente. |

## Cómo trabajo los ejercicios

1. Leo el enunciado e identifico los datos que recibe el programa y qué debe producir.
2. Intento resolverlo antes de consultar la solución.
3. Compilo y ejecuto desde Visual Studio Code o la terminal.
4. Compruebo los resultados y documento los errores y lo aprendido.

### Ejecutar el ejemplo de la UD02

Desde la carpeta `UD02`:

```bash
javac -encoding UTF-8 HolaMundo.java
java HolaMundo
```

En los proyectos que contienen varias clases y paquetes, la compilación se realiza desde la raíz del proyecto con las rutas correspondientes.

## Temas para repasar en la UD03

- Diferencia entre clase, objeto, referencia y estado.
- Objetos mutables e inmutables; `String` y `StringBuilder`.
- Alias, identidad (`==`) y comparación mediante `equals()`.
- Constructores, `this`, campos de instancia y miembros `static`.
- Paso de argumentos por valor y comportamiento de `final`.
- Paquetes, `import` y nombres cualificados.
- Lectura por consola con `Scanner`, `nextLine()` y conversiones numéricas.

Los ejercicios evaluables y las preguntas originales del campus se mantienen fuera de la documentación pública mientras corresponda.

[Volver al índice general](../../README.md).
