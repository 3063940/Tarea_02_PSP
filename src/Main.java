import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 * Tarea RA2: Concurrencia en Java Cafetería con Microondas Compartidos
 * <p>
 * Sincronización con @Semaphore (la opción a de la tarea)
 * Creo los hilos 1 a 1 con Thread y la clase interna, opción 1.
 * <p>
 * He incluido una variable estática, NUM_ESTUDIANTES, porque no cambia.
 * Instancio una nueva Cafeteria, generando los 8 hilos con la variable y espera a que todos terminen (con h.join())
 *
 * @author maria
 */

public class Main {

    private static final int NUM_ESTUDIANTES = 8;

    public static void main(String[] args) throws InterruptedException {

        Cafeteria cafeteria = new Cafeteria();
        Thread[] hilos = new Thread[NUM_ESTUDIANTES];

        // Se crean y se lanzan los 8 estudiantes.
        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            int id = i + 1;
            hilos[i] = new Thread(new EstudianteRunnable(id, cafeteria), "Estudiante: " + id);
            hilos[i].start();
        }
        //Con el for each se espera a que terminen todos los estudiantes.
        for (Thread h : hilos) {
            h.join();
        }

    }

    /**
     * Clase interna, que implementa la interfaz Runnable.
     * Esta clase es la que hace el comportamiento del estudiante.
     * Cada instancia tiene un id y la Cafeteria.
     */

    public static class EstudianteRunnable implements Runnable {

        private final int id;
        private final Cafeteria cafeteria;

        public EstudianteRunnable(int id, Cafeteria cafeteria) {
            this.id = id;
            this.cafeteria = cafeteria;
        }

        @Override
        public void run() {
            cafeteria.usarMicroondas(id);
        }
    }


}
