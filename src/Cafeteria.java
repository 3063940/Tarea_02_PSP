import java.util.Random;
import java.util.concurrent.Semaphore;

public class Cafeteria {

    private static final Semaphore microondas = new Semaphore(3, true);
    private static final Random random = new Random();

    public void usarMicroondas(int idEstudiante) {
        int microondasID = -1;

        try {
            System.out.println("Estudiante: " + idEstudiante + " esperando microondas.");
            microondas.acquire();

            microondasID = asignarID();
            System.out.println("Estudiante: " + idEstudiante + " tiene el microondas: #" + microondasID);
            System.out.println("Estudiante: " + idEstudiante + " usa el microondas: #" + microondasID);

            int tiempo = 1000 + random.nextInt(4000);
            Thread.sleep(tiempo);

            System.out.println("Estudiante: " + idEstudiante + " terminó con el microondas: #" + microondasID);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (microondasID != -1) {
                System.out.println(" Estudiante: " + idEstudiante + " liberó el microondas: #" + microondasID);
            }
            microondas.release();
        }
    }

    private int asignarID() {
        int disponibles = microondas.availablePermits();
        int enUso = 3 - disponibles;
        return (enUso % 3) + 1;
    }
}
