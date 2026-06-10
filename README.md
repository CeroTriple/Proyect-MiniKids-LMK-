# MiniKids

MiniKids es un lenguaje de programación educativo en español, diseñado para que niños de 8 a 12 años lean y entiendan el código fácilmente.

## ¿Qué puede hacer?

- `DECIR "Hola Mundo"` muestra texto en pantalla.
- `NUMERO edad = 10` crea una variable numérica.
- `TEXTO nombre = "Juan"` crea una variable de texto.
- `SI edad >= 10` ejecuta un bloque solo si la condición es verdadera.
- `REPETIR 5` repite un bloque varias veces.
- `FIN` cierra `SI` y `REPETIR`.

## Ejemplos

### hola.mk
```
DECIR "Hola Mundo"
```

### variables.mk
```
NUMERO edad = 10
DECIR edad
```

### if.mk
```
NUMERO edad = 12
SI edad >= 10
DECIR "Puedes jugar"
FIN
```

### repetir.mk
```
REPETIR 5
DECIR "Hola"
FIN
```

## Cómo compilar

```bash
mvn package
```

## Cómo ejecutar

```bash
java -jar target/minikids-1.0.0.jar hola.mk
```

## Menú interactivo

Ejecuta `java -jar target/minikids-1.0.0.jar` sin argumentos para ver el menú de consola y usar las opciones "Ejecutar Programa", "Mostrar Tokens", "Mostrar AST", "Generar Java" y "Mostrar Variables".
