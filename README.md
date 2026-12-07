# Planificador de procesos de CPU

Simuladores en **Java** de tres algoritmos clásicos de planificación de procesos de un sistema operativo. Cada programa recibe los procesos por consola, decide en qué orden los atiende la CPU y muestra:

- el **diagrama de Gantt** de la ejecución,
- el **tiempo de espera** de cada proceso,
- el **tiempo de retorno** de cada proceso,
- los **promedios** de ambos.

Desarrollado para la materia de Sistemas Operativos.

## Algoritmos

| Algoritmo | Carpeta | Tipo | Cómo elige el siguiente proceso |
|---|---|---|---|
| **SJF** (Shortest Job First) | [`sjf/`](sjf/SJF.java) | No expropiativo | Entre los procesos que ya llegaron, el de **ráfaga más corta**. |
| **Prioridad** | [`prioridad/`](prioridad/Prioridad.java) | No expropiativo | Entre los que ya llegaron, el de **menor número de prioridad** (1 = más importante). Si empatan, el que llegó antes y luego por nombre. |
| **Round Robin** | [`round-robin/`](round-robin/RoundRobinSimple.java) | Expropiativo | Cola **FIFO**: cada proceso usa la CPU como máximo un **quantum** (`q`); si no termina, vuelve al final de la cola. |

Detalles de la implementación:

- Los tres programas avanzan un **reloj simulado**: si ningún proceso ha llegado todavía, la CPU queda inactiva y el tiempo avanza en 1.
- Round Robin usa `Queue<Proceso>` (`LinkedList`) y registra cada turno como un bloque del Gantt, así que un mismo proceso puede aparecer varias veces.
- Fórmulas usadas:
  - **Espera** = instante en que empieza a ejecutarse − llegada (en Round Robin: fin − llegada − ráfaga, para sumar todos los ratos en cola).
  - **Retorno** = instante en que termina − llegada (tiempo total que el proceso pasa en el sistema). Siempre se cumple retorno = espera + ráfaga.

## Comparación con el mismo conjunto de procesos

Entrada (en [`ejemplos/`](ejemplos/)):

| Proceso | Ráfaga | Llegada | Prioridad |
|---|---|---|---|
| P1 | 6 | 0 | 3 |
| P2 | 8 | 1 | 1 |
| P3 | 7 | 2 | 4 |
| P4 | 3 | 3 | 2 |

Round Robin con quantum `q = 4`.

**SJF**
```
| P1 | P4 | P3 | P2 |
0    6    9    16   24
```

**Prioridad**
```
| P1 | P2 | P4 | P3 |
0    6    14   17   24
```

**Round Robin (q = 4)**
```
| P1 | P2 | P3 | P4 | P1 | P2 | P3 |
0    4    8    12   15   17   21   24
```

| Algoritmo | Espera promedio | Retorno promedio |
|---|---|---|
| SJF | **6.25** | **12.25** |
| Prioridad | 7.75 | 13.75 |
| Round Robin (q = 4) | 11.75 | 17.75 |

**Qué muestra la comparación:** SJF da el menor tiempo de espera promedio porque atiende primero los trabajos cortos. Round Robin espera más en promedio, pero ningún proceso se queda mucho tiempo sin CPU, que es lo que importa en sistemas interactivos. Prioridad favorece a los procesos importantes (P2 y P4), aunque un proceso de prioridad baja como P3 puede quedar al final.

Las salidas completas están en [`ejemplos/`](ejemplos/).

## Cómo ejecutarlo

**Requisitos:** JDK 11 o superior.

Cada algoritmo es un programa independiente:

```bash
cd sjf
javac SJF.java
java SJF
```

```bash
cd round-robin
javac RoundRobinSimple.java
java RoundRobinSimple
```

```bash
cd prioridad
javac Prioridad.java
java Prioridad
```

Para usar la entrada de ejemplo sin escribirla a mano:

```bash
java SJF < ../ejemplos/entrada-sjf.txt
```

## Estructura

```
planificador-cpu/
├── sjf/SJF.java
├── prioridad/Prioridad.java
├── round-robin/RoundRobinSimple.java
└── ejemplos/            # entradas de prueba y salidas generadas
```

## Posibles mejoras

- Unificar los tres algoritmos en un solo programa con menú y una clase `Proceso` compartida.
- Agregar SRTF (SJF expropiativo) y Prioridad expropiativa.
- Mostrar en el Gantt los ratos en que la CPU queda inactiva.
- Pruebas unitarias con JUnit.

## Tecnologías

Java · Colecciones (`ArrayList`, `Queue`/`LinkedList`) · Comparadores con lambdas
