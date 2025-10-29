import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 * Clase que se comporta como la Cafetería. Tiene 3 microondas.
 * Utiliza un Semaphore para garantizar la exclusión mutua y que solo se puedan usar tres simultaneamente.
 * El permits 3 fair true es para garantizar justamente esto.
 * Luego, asigna los IDs de microondas de forma determinista y cíclica.
 * Gracias a Random me aseguro de que los tiempos de uso sean aleatorios, tal y como se marca en la tarea.
 */

public class Cafeteria {

    private static final Semaphore microondas = new Semaphore(3, true);
    private static final Random random = new Random();

    /**
     * Este es el método principal del uso de los microondas.
     *
     * Primero tenemos el -1, para cerciorarme de que no hay microondas disponibles.
     * Se anuncia que se está esperando el microondas, entonces adquiere un Semaforo (justo después con el
     * aquire()) y asigna un ID, esto lo hace 3 veces, luego connel sleep(tiempo) simula el tiempo de uso (Random)
     * y cuando termina, lo finaliza y libera el microondas.
     *
     * @param idEstudiante
     */
    public void usarMicroondas(int idEstudiante) {
        int microondasID = -1;

        try {
            System.out.println("Estudiante: " + idEstudiante + " esperando microondas.");
            microondas.acquire();

            microondasID = asignarID();
            System.out.println("Estudiante: " + idEstudiante + " tiene el microondas: #" + microondasID);
            System.out.println("Estudiante: " + idEstudiante + " usa el microondas: #" + microondasID);

            /**
             * Para que no se haga "eterno" he puesto 1 a 5 segundos, pero vamos
             * que se podrían poner aquí los minutos necesarios.
             */
            int tiempo = 1000 + random.nextInt(4000);
            Thread.sleep(tiempo);

            System.out.println("Estudiante: " + idEstudiante + " terminó con el microondas: #" + microondasID);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (microondasID != -1) {
                System.out.println("Estudiante: " + idEstudiante + " liberó el microondas: #" + microondasID);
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
