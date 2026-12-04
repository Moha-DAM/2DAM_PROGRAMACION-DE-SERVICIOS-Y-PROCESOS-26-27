package UD02_EjemploRatonSinHilo;

public class RatonSinHilos {
	
    private String nombre;
    private int tiempo;

    public RatonSinHilos(String nombre, int tiempo) {   	
        this.nombre = nombre;
        this.tiempo = tiempo;
    }

    public void comer() {
        try {
            System.out.printf("El Ratón %s empieza a comer%n", nombre);
            Thread.sleep(tiempo * 1000); // Duerme el hilo n segundos
            System.out.printf("El Ratón %s ha terminado de comer%n", nombre);
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
    	
        RatonSinHilos raton1 = new RatonSinHilos("1", 4);
        RatonSinHilos raton2 = new RatonSinHilos("2", 2);
        RatonSinHilos raton3 = new RatonSinHilos("3", 5);

        raton1.comer();  // Espera 4s
        raton2.comer();  // Espera 2s (después del primero)
        raton3.comer();  // Espera 5s (después del segundo)

        System.out.println("Todos los Ratones han comido");
        
        /*
         * Sin hilos, cada ratón come secuencialmente. El programa tarda 11 segundos en total.
         *  El ratón 2 no empieza hasta que el 1 termine.
         */
    }
}