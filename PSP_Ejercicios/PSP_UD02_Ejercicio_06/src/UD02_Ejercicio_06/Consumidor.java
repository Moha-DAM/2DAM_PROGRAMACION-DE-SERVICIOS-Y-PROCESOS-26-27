package UD02_Ejercicio_06;

public class Consumidor extends Thread{
	
	//private Buffer br ;
	Buffer_WaitNotify br ;
	
	/**
	 * @param br
	 * @param pausa
	 */
	public Consumidor(String nombre, Buffer_WaitNotify br) {
		super(nombre);
		this.br = br;
	}


	public void run() {
		
		for(int i = 0 ; i < 10 ; i++ ) {
			
			char c = br.recoger();
			System.out.println( getName() + " a coge char : "+ c);
			
			try {
				Thread.sleep(1100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		 System.out.println( getName() + " ha terminado");
	}
	
	
}
