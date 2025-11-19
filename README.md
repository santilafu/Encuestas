# 📄 Actividad de Evaluación U2: Gestión de Encuestas
### Programación Multihilo – UD2

- Trabajo realizado por Santiago Lafuente Hernández

## 🧠 Objetivo

Desarrollar una aplicación multitarea usando hilos Productores y Consumidores que comparten un buffer sincronizado.
El programa simula encuestas de calidad del sueño con datos generados al azar.

## 🧩 Funcionamiento general del programa
Productor

- Genera encuestas con respuestas aleatorias (1, 2 o 3).

- Envía cada encuesta al buffer compartido.

- Duerme 500 ms entre encuesta y encuesta.

Consumidor

- Saca encuestas del buffer.

- Muestra los datos completos (toString()).

- Muestra la valoración (valoracion()).

- Duerme 700 ms entre lecturas.

BufferEncuestas

- Implementado con una cola (Queue).

- Capacidad máxima de 5 encuestas.

- wait() cuando está lleno o vacío.

- notifyAll() para despertar hilos.

Principal

- Crea un único buffer.

- Lanza varios productores y consumidores.

- Establece prioridades aleatorias.

- Espera a que finalicen los hilos.

## 🧵 Estados por los que pasan los hilos

- NEW → Cuando se crean.

- RUNNABLE → Al llamar a start().

- WAITING → Al usar sleep() o wait().

- RUNNABLE → Cuando vuelven a ejecutarse.

- TERMINATED → Cuando termina run().

## 🛠 Tres casos reales donde usar hilos es útil

1. Aplicaciones que realizan cálculos mientras el usuario sigue usando la interfaz.

2. Servidores que atienden muchas peticiones simultáneas (web, APIs…).

3. Programas que descargan o suben archivos en segundo plano sin bloquearse.

## 🔐 Sincronización

La sincronización evita:

- condiciones de carrera

- inconsistencias
 
- accesos simultáneos al buffer

El uso de synchronized, wait() y notifyAll() garantiza que solo un hilo accede a la cola cada vez.

## ⭐ Prioridad aleatoria

Cada hilo recibe una prioridad distinta usando:
```java
setPriority((int)(Math.random() * 10) + 1);
```

Simula un reparto real de carga de CPU.

## ✔ Resultado final

El programa funciona correctamente usando multitarea real, sincronización, buffer compartido, hilos de distinto tipo y prioridades aleatorias.