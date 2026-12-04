package UD02_EjemploRatonHilosThread;


public class RatonHilosThread extends Thread {
	
    private int tiempo;

    public RatonHilosThread(String nombre, int tiempo) {
    	
        super(nombre) ;
        this.tiempo = tiempo;
    }

    @Override
    public void run() {
        try {
            System.out.printf("El Ratón %s empieza a comer%n", getName());
            Thread.sleep(tiempo * 1000);
            System.out.printf("El Ratón %s ha terminado de comer%n", getName());
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
    	
    	RatonHilosThread raton1 = new RatonHilosThread("1", 4);
    	RatonHilosThread raton2 = new RatonHilosThread("2", 2);
    	RatonHilosThread raton3 = new RatonHilosThread("3", 5);
    	
    	/*
    	 *  ¡start() Y no run()! : . start() crea un nuevo hilo y ejecuta run() en él.
    	 *  // run(): se ejecuta en el hilo actual (como un método normal).No crea hilo, se ejecuta en main
    	 */

        raton1.start(); // Crea Hilo-1, que ejecuta run() de raton1  
        raton2.start(); // Crea Hilo-2, que ejecuta run() de raton2
        raton3.start(); // Crea Hilo-3, que ejecuta run() de raton3

        System.out.println("Todos los Ratones han comido");
        
/*
 *  Los tres ratones comen concurrentemente. 
 *  El programa tarda ~5 segundos (el más lento), no 11.
 *  Resumen visual definitivo . se crean 3 hilos (además del hilo main)
 *  ANTES de start():
   ┌──────────────────────────┐
   │  Hilo main               │
   │  ├─ raton1 (NEW)         │
   │  ├─ raton2 (NEW)         │
   │  └─ raton3 (NEW)         │
   └──────────────────────────┘

DESPUÉS de los 3 start():
   ┌────────────┐  ┌────────────┐  ┌────────────┐  ┌────────────┐
   │ Hilo main  │  │ Hilo-1     │  │ Hilo-2     │  │ Hilo-3     │
   │            │  │            │  │            │  │            │
   │ println()  │  │ run() de   │  │ run() de   │  │ run() de   │
   │            │  │ raton1     │  │ raton2     │  │ raton3     │
   │ [termina]  │  │            │  │            │  │            │
   └────────────┘  └────────────┘  └────────────┘  └────────────┘
                        │               │               │
                        ▼               ▼               ▼
                    espera 4s       espera 2s       espera 5s
                        │               │               │
                        ▼               ▼               ▼
                    [termina]       [termina]       [termina]
   ┌──────────────────────────────────────────────────────────┐
   │  La JVM termina cuando TODOS los hilos terminan          │
   └──────────────────────────────────────────────────────────┘
         */
    }
}
