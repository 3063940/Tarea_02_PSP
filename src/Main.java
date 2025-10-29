import java.util.Random;
import java.util.concurrent.Semaphore;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Cafeteria cafeteria = new Cafeteria();
        Thread[] hilos = new Thread[8];

        for (int i = 0; i < 8; i++) {
            int id = i + 1;
            hilos[i] = new Thread(()-> cafeteria.usarMicroondas(id));
            hilos[i].start();
        }

        for (Thread h : hilos) {
            h.join();
        }

    }

}
