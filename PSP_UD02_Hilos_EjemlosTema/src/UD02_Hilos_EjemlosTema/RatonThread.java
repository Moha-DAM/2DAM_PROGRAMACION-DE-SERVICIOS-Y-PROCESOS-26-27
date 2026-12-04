package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 2.1: CREAR UN HILO HEREDANDO DE THREAD (diapositivas 7, 8 y 14)
 *
 * - La clase hereda de Thread y sobrescribe el método run().
 * - El hilo se arranca con start() (heredado de Thread).
 * - start() se puede llamar desde el main o desde el propio constructor.
 *
 * Ahora los ratones comen A LA VEZ: el tiempo total es el del más lento (5 s).
 */
public class RatonThread extends Thread {

    private int tiempo;

    public RatonThread(String nombre, int tiempo) {
        super(nombre); // nombre del hilo
        this.tiempo = tiempo;
    }

    @Override
    public void run() { // lo que hace el hilo
        try {
            System.out.printf("El ratón %s empieza a comer%n", getName());
            Thread.sleep(tiempo * 1000);
            System.out.printf("El ratón %s ha terminado de comer%n", getName());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        RatonThread raton1 = new RatonThread("1", 4);
        RatonThread raton2 = new RatonThread("2", 2);
        RatonThread raton3 = new RatonThread("3", 5);

        // Forma 1: arrancamos los hilos desde el main
        raton1.start();
        raton2.start();
        raton3.start();

        // Forma 2: el hilo se arranca solo al hacer new (start() está en el constructor)
        new RatonAutoArranque("4", 3);

        // OJO: este mensaje sale ANTES de que terminen de comer,
        // porque main no espera a los hilos (se arregla con join(), punto 4)
        System.out.printf("Todos los ratones han comido%n");
    }
}

/**
 * Hilo que se arranca en su propio constructor.
 */
class RatonAutoArranque extends Thread {

    private int tiempo;

    public RatonAutoArranque(String nombre, int tiempo) {
        super(nombre);
        this.tiempo = tiempo;
        start(); // el hilo arranca en cuanto hacemos new
    }

    @Override
    public void run() {
        try {
            System.out.printf("El ratón %s (auto-arranque) empieza a comer%n", getName());
            Thread.sleep(tiempo * 1000);
            System.out.printf("El ratón %s (auto-arranque) ha terminado de comer%n", getName());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
