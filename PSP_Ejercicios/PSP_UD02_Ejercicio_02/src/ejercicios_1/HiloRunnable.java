package ejercicios_1;

public class HiloRunnable implements Runnable {
	
	String nombre ;
	
	public HiloRunnable(String nombre) {
		this.nombre = nombre ;
	}
	

	@Override
	public void run() {
		
		for(int i = 0 ; i<10 ; i++) {
			System.out.println(nombre + " paso : "+i);
			
			try {
				Thread.sleep(200);
			}catch(InterruptedException e) {}
		}
		
		System.out.println(nombre + " ha terminado");
	}

	public static void main(String[] args) throws InterruptedException {
			
		Thread hilo1 = new Thread(new HiloRunnable("Hilo1"));
		Thread hilo2 = new Thread(new HiloRunnable("Hilo2"));
		
		hilo1.start();
		hilo2.start();
		
		while (hilo1.isAlive() || hilo2.isAlive()) {
	        System.out.println("Hilo1 isAlive = " + hilo1.isAlive() + " | Hilo2 isAlive = " + hilo2.isAlive());
	        Thread.sleep(300);
	    }

	   System.out.println( "Hilo1 isAlive = "+ hilo1.isAlive() + " | Hilo2 isAlive = " + hilo2.isAlive());
	   System.out.println(" Todos Los dos hilos han terminado");
	}
	
	
	
}
