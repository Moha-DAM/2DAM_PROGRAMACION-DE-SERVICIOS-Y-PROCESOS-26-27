package PSP_UD02_Ejercicio_03;

public class Escritora extends Thread {

	private Boolean isNumber ;
	
	/**
	 * @param name
	 */
	public Escritora(Boolean isNumber) {
		this.isNumber = isNumber ;
	}

	
	public void run () {
		
		while(true) {
			if(isNumber) {
	
				for(int i = 1 ; i<=30 ; i++) {
					System.out.println(getName() + " Numero : "+i);
					
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}	
				
			}else {
				for(char letra = 'a' ; letra <= 'z' ; letra++) {
					System.out.println(getName() + " Letra : "+ letra);	
					
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}
	}


	public Boolean getIsNumber() {
		return isNumber;
	}


	public void setIsNumber(Boolean isNumber) {
		this.isNumber = isNumber;
	}
	
	
}
