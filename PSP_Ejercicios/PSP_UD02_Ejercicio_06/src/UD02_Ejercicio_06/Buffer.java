package UD02_Ejercicio_06;

public class Buffer {

	private char contenido ;
	private boolean bufferLleno ;
	

	public Buffer() {
		this.contenido = ' ';
		this.bufferLleno = false;
	}
	


	public void poner(char c) {
		contenido = c ;
		bufferLleno = true;
		
	}
	
	public char recoger () {
		
		char contenido ;
		
		if(bufferLleno) {
			contenido = this.contenido;
			bufferLleno = false ;
		}else {
			contenido = ' ' ;
		}
		return contenido;
	}
		
	
}
