package UD02_Ejercicio_07;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

public class Caballo extends Thread {
	
	private JFrame ventanaC;
	private JProgressBar progreso ;
	private JLabel ganador ;
	private  boolean terminado = false  ;

	public Caballo(String caballo , JProgressBar progreso , JLabel ganador , JFrame ventanaC) {
		super(caballo);
		this.progreso = progreso ;
		this.ganador = ganador ;
		this.ventanaC = ventanaC;
	}
	
	public void run() {
	
		while(!terminado) {
			ganado();
			
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}	
		}
	}
	
	public void terminar() {
		terminado = true ;	
	}
	
	public void ganado() {
		synchronized (ganador) {
			if(ganador.getText().equals("Ganador")) {
				
				int avance = (int) (Math.random()*10)+1;
				progreso.setValue(progreso.getValue() + avance);
		
				if(progreso.getValue() == 100) {
					ganador.setText("Ganador : "+ getName());
					
				 GanadorVentana vg = new GanadorVentana(getName(), ventanaC);  // abre la del ganador
				    vg.setVisible(true);
				    ventanaC.setVisible(false); 
				}	
			}else {
				terminar();
			}
		}
	}
	
	public void limpiar() {
		progreso.setValue(0);
	}
	
}
