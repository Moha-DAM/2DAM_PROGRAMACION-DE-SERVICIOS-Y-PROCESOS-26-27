package PSP_UD02_Ejercicio_03;

public class DetonadorConRetardo implements Runnable {

	private String name ;
	private int contador ;
	
	

	
	/**
	 * @param name
	 * @param contador
	 */
	public DetonadorConRetardo(String name, int contador) {
		this.name = name;
		this.contador = contador;
	}




	@Override
	public void run() {
		for(int i = contador ; i>0 ; i--) {
			
			System.out.println(name + " contador : "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(name + " ha finalizado");
		
	}

}
