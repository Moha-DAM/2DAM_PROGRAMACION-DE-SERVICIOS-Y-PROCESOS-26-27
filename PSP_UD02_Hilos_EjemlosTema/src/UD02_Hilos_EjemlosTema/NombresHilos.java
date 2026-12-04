package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 2: NOMBRE DE UN HILO (diapositiva 12)
 * (La diapositiva solo trae una línea: este ejemplo completa el código)
 *
 * - Constructor con nombre:  MiThread1 t1 = new MiThread1("NombreX");
 * - void setName(String nombre)  -> cambia el nombre
 * - String getName()             -> devuelve el nombre
 * - Si no le damos nombre, Java le pone uno automático: "Thread-0", "Thread-1"...
 */
public class NombresHilos {

    public static void main(String[] args) {

        MiThread1 t1 = new MiThread1("NombreX"); // nombre con el constructor
        MiThread1 t2 = new MiThread1();          // sin nombre

        System.out.println("t1 se llama: " + t1.getName());
        System.out.println("t2 se llama: " + t2.getName());

        t2.setName("Pepe"); // cambiamos el nombre
        System.out.println("t2 ahora se llama: " + t2.getName());

        System.out.println("El hilo principal se llama: " + Thread.currentThread().getName());

        t1.start();
        t2.start();
    }
}

class MiThread1 extends Thread {

    public MiThread1() {
        super(); // Java pone el nombre automático
    }

    public MiThread1(String nombre) {
        super(nombre); // llama al constructor Thread(String nombre)
    }

    @Override
    public void run() {
        System.out.println("Hola, soy el hilo " + getName());
    }
}
