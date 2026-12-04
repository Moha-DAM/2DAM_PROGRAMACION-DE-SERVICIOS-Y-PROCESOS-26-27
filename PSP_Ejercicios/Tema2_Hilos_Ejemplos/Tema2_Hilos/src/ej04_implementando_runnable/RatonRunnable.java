package ej04_implementando_runnable;

/**
 * PUNTO 2.2: CREAR UN HILO IMPLEMENTANDO RUNNABLE (diapositivas 7, 9 y 14)
 *
 * - La clase implementa la interfaz Runnable y escribe el método run().
 * - Se usa cuando la clase YA HEREDA de otra (aquí, de Animal),
 *   porque Java no tiene herencia múltiple.
 * - Necesitamos un objeto Thread para arrancarlo. Hay dos formas:
 *     a) Creamos el Thread en el main:     new Thread(objeto, "nombre").start()
 *     b) Creamos el Thread dentro de nuestra clase
 * - Para saber el nombre del hilo dentro de run(): Thread.currentThread().getName()
 */
public class RatonRunnable extends Animal implements Runnable {

    private int tiempo;

    public RatonRunnable(int tiempo) {
        super("ratón");
        this.tiempo = tiempo;
    }

    @Override
    public void run() {
        // Como no heredamos de Thread, no tenemos getName() directamente
        String nombre = Thread.currentThread().getName();
        try {
            System.out.printf("El %s %s empieza a comer%n", especie, nombre);
            Thread.sleep(tiempo * 1000);
            System.out.printf("El %s %s ha terminado de comer%n", especie, nombre);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        // Forma a) el objeto Thread se crea en el main
        RatonRunnable r1 = new RatonRunnable(4);
        Thread hilo1 = new Thread(r1, "1"); // le pasamos nuestro objeto y el nombre
        hilo1.start();

        Thread hilo2 = new Thread(new RatonRunnable(2), "2"); // lo mismo en una línea
        hilo2.start();

        // Forma b) el objeto Thread se crea dentro de nuestra clase
        RatonRunnable2 r3 = new RatonRunnable2("3", 5);
        r3.arrancar();
    }
}

/**
 * Clase padre: por esto el ratón NO puede heredar también de Thread.
 */
class Animal {
    protected String especie;

    public Animal(String especie) {
        this.especie = especie;
    }
}

/**
 * Forma b): la instancia de Thread está DENTRO de nuestra clase.
 */
class RatonRunnable2 implements Runnable {

    private int tiempo;
    private Thread hilo; // el hilo que ejecutará este objeto

    public RatonRunnable2(String nombre, int tiempo) {
        this.tiempo = tiempo;
        this.hilo = new Thread(this, nombre); // this = este objeto Runnable
    }

    public void arrancar() {
        hilo.start();
    }

    @Override
    public void run() {
        String nombre = Thread.currentThread().getName();
        try {
            System.out.printf("El ratón %s (forma b) empieza a comer%n", nombre);
            Thread.sleep(tiempo * 1000);
            System.out.printf("El ratón %s (forma b) ha terminado de comer%n", nombre);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
