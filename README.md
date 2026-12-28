# Guía 6 · Cola enlazada genérica

Implementación propia de una cola (FIFO) sobre una lista simplemente enlazada, con genéricos de Java. Ejercicio del curso Estructura de Datos, tercer semestre de Ingeniería de Software, Universidad Manuela Beltrán (2025).

## Qué contiene

| Archivo | Contenido |
|---|---|
| `colas/Cola.java` | Clase `Cola<T>`, con referencias al primer y al último nodo. |
| `colas/Nodo.java` | Nodo de la lista: el dato y la referencia al siguiente. |
| `mainProject/main.java` | Prueba corta: encola dos enteros e imprime el resultado de cada operación. |

Operaciones de `Cola<T>`:

- `push(dato)`: agrega un elemento al final.
- `pop()`: retira y devuelve el nodo del frente.
- `peek()`: devuelve el nodo del frente sin retirarlo.
- `length()`: cantidad de elementos.
- `isEmpty()`: indica si la cola está vacía.

`pop`, `peek` y `length` lanzan `RuntimeException` cuando la cola está vacía.

## Cómo ejecutarlo

Requiere JDK 24 o posterior y Maven.

```bash
mvn compile exec:java -Dexec.mainClass=mainProject.main
```

El programa abre primero un cuadro de diálogo; al aceptarlo, imprime los resultados en la consola.

## Pendiente

El constructor de copia `Cola(Cola cola)` está declarado, pero todavía no copia los elementos.
