package ejercicios_1;


public class HiloThread extends Thread{

 
   
	/**
	 * @param name
	 */
	public HiloThread(String nombre) {
		super(nombre);	
	}
	
	
	public void run() {
		
		for(int i = 0 ; i<10 ; i++) {
			System.out.println(getName() + " paso : "+i);
			
			try {
				Thread.sleep(200);
			}catch(InterruptedException e) {}
		}
		
		System.out.println(getName() + " ha terminado");
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		
		HiloThread hilo1 = new HiloThread("hilo1");
		HiloThread hilo2 = new HiloThread("hilo2");
		
		hilo1.start();
		hilo2.start();
		
		while (hilo1.isAlive() || hilo2.isAlive()) {
	        System.out.println("Hilo1 isAlive = " + hilo1.isAlive() + " | Hilo2 isAlive = " + hilo2.isAlive());
	        Thread.sleep(300);
	    }

	   System.out.println( "Hilo1 isAlive = "+ hilo1.isAlive() + " | Hilo2 isAlive = " + hilo2.isAlive());
		
	   System.out.println( "Todos los Hilos han terminado");
	}

}
