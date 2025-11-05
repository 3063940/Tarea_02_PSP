# Tarea RA2: Concurrencia en Java - Cafetería con Microondas Compartidos

## Ejercicio
En una cafetería universitaria hay **3 microondas** para calentar comida.  
Llegan **8 estudiantes** y todos quieren usarlos, pero solo 3 pueden hacerlo al mismo tiempo.  

Cada estudiante necesita calentar su comida durante un **tiempo aleatorio**.  
Se requiere **modelar el acceso concurrente** garantizando exclusión mutua y orden.

---

## Objetivo
Simular el uso concurrente de los microondas asegurando que, como máximo, **3 estudiantes calientan a la vez**.  
Cada estudiante debe anunciar por consola cuándo empieza y cuándo termina, indicando el **ID del microondas utilizado**.

---

## Requisitos
- Gestionar **IDs de microondas (1..3)** para informar qué microondas usa cada estudiante.  
- Simular tiempos de uso con `Thread.sleep(ms)`.  
- Implementar **una de las dos soluciones de sincronización**:  
  1. Con `Semaphore`  
  2. Con `synchronized` + `wait()/notifyAll()`  
- Creación de hilos mediante:  
  1. Creación de hilos uno a uno  
  2. `ExecutorService` (pool de hilos)  
- Mostrar mensajes de **espera / entrada / uso / salida** con el ID del microondas.

---
