package UD02_Hilos_EjemlosTema;

/**
 * EJEMPLO RATÓN HILO ÚNICO (diapositiva 6)
 *
 * Todo se ejecuta en UN SOLO HILO (main):
 * los ratones comen uno detrás de otro.
 * Tiempo total = 4 + 2 + 5 = 11 segundos.
 */
public class Raton {

    private String nombre = "";
    private int tiempo = 0;

    public Raton(String nombre, int tiempo) {
        this.nombre = nombre;
        this.tiempo = tiempo;
    }

    // Cada vez que el ratón come, espera "tiempo" segundos
    public void comer() {
        try {
            System.out.printf("El ratón %s empieza a comer%n", nombre);
            Thread.sleep(tiempo * 1000); // duerme el hilo "tiempo" segundos
            System.out.printf("El ratón %s ha terminado de comer%n", nombre);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();

        Raton raton1 = new Raton("1", 4);
        Raton raton2 = new Raton("2", 2);
        Raton raton3 = new Raton("3", 5);

        raton1.comer();
        raton2.comer();
        raton3.comer();

        System.out.printf("Todos los ratones han comido%n");
        System.out.println("Tiempo total: " + (System.currentTimeMillis() - inicio) / 1000 + " segundos");
    }
}
