package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 2: MÉTODO isAlive() (diapositiva 11)
 * (Las diapositivas no traen código: este ejemplo es nuevo)
 *
 * boolean isAlive() devuelve:
 * - false antes de start()
 * - true  mientras el hilo está en marcha
 * - false cuando run() ha terminado
 */
public class IsAliveEjemplo {

    public static void main(String[] args) {

        Tarea t = new Tarea();
        System.out.println("Antes de start():     isAlive = " + t.isAlive());

        t.start();
        System.out.println("Después de start():   isAlive = " + t.isAlive());

        // main pregunta cada medio segundo si el hilo sigue vivo
        while (t.isAlive()) {
            System.out.println("   main: el hilo sigue trabajando...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Cuando run() termina: isAlive = " + t.isAlive());
    }
}

class Tarea extends Thread {

    @Override
    public void run() {
        System.out.println("   Tarea: empiezo (tardo 2 segundos)");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("   Tarea: he terminado");
    }
}
