package ejercicios_1;

public class Ej3Run implements Runnable{

	String nombre ; 
	
	public Ej3Run(String nombre) {
		this.nombre  = nombre ;
		
	}

	
	@Override
	public void run() {

		for(int op = 1 ; op<=3 ; op++) {
			System.out.println(nombre + " Operacion : "+op);
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(nombre + " Ha Terminado sus 3 Operaciones ");
		
	}


// Main --------------------------------------------------------------------	
	public static void main(String[] args) {
		
		Thread persona1 = new Thread(new Ej3Run("Persona1"));
		Thread persona2 = new Thread(new Ej3Run("Persona2"));
	
		persona1.start();
		persona2.start();
	}
}
