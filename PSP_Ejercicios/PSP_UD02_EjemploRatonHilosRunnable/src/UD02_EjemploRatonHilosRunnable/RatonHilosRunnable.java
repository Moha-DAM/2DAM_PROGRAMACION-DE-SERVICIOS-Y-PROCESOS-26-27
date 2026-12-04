package UD02_EjemploRatonHilosRunnable;



	public class RatonHilosRunnable implements Runnable {

	 
	    private int tiempo;
	    private String nombre ;

	    public RatonHilosRunnable(String nombre, int tiempo) {
	       this.nombre = nombre ;
	       this.tiempo = tiempo;
	    }

	    @Override
	    public void run() {
	        comer();
	    }

	    public void comer() {
	        try {
	            System.out.printf("El Ratón %s empieza a comer%n", nombre);
	            Thread.sleep(tiempo * 1000);  // sleep() duerme el hilo actual, que será el hilo creado por Thread.
	            System.out.printf("El Ratón %s ha terminado de comer%n", nombre);
	            
	        } catch (InterruptedException e) {
	            System.err.println("El ratón " + nombre + " fue interrumpido");
	            Thread.currentThread().interrupt();
	        }
	    }

	    public static void main(String[] args) {
	        
	        new Thread(new RatonHilosRunnable("1", 4)).start(); // new Thread(new RatonHilosRunnable("1", 4), "RATON1").start() = new Thread(tarea, nombreHilo)
	        new Thread(new RatonHilosRunnable("2", 2)).start();
	        new Thread(new RatonHilosRunnable("3", 5)).start();
	        
	        /*
		    *   // 1. Crear las tareas (Runnable)
		    	RatonHilosRunnable tarea1 = new RatonHilosRunnable("1", 4);  // ← TAREA, no hilo
		    	RatonHilosRunnable tarea2 = new RatonHilosRunnable("2", 2);
		    	RatonHilosRunnable tarea3 = new RatonHilosRunnable("3", 5);
	
		        // 2. Envolver cada tarea en un Thread
		        Thread hilo1 = new Thread(tarea1);
		        Thread hilo2 = new Thread(tarea2);
		        Thread hilo3 = new Thread(tarea3);
	
		        // 3. Arrancar los hilos
		        hilo1.start();
		        hilo2.start();
		        hilo3.start();
	         */

	        System.out.println("Todos los Ratones han comido");
	    }
	}
