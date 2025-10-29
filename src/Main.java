import java.util.Random;
import java.util.concurrent.Semaphore;

public class Main {

    private static final int NUM_ESTUDIANTES = 8;

    public static void main(String[] args) throws InterruptedException {

        Cafeteria cafeteria = new Cafeteria();
        Thread[] hilos = new Thread[NUM_ESTUDIANTES];

        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            int id = i + 1;
            hilos[i] = new Thread(new EstudianteRunnable(id, cafeteria), "Estudiante: " + id);
            hilos[i].start();
        }

        for (Thread h : hilos) {
            h.join();
        }

    }

    public static class EstudianteRunnable implements Runnable{

        private final int id;
        private final Cafeteria cafeteria;

        public EstudianteRunnable(int id, Cafeteria cafeteria) {
            this.id =id;
            this.cafeteria = cafeteria;
        }

        @Override
        public void run() {
            cafeteria.usarMicroondas(id);
        }
    }


}
