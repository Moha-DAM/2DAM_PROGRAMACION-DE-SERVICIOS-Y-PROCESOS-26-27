package PSP_UD02_Ejercicio_05;

import javax.swing.JTextField;

public class HiloContador extends Thread {

    private int contador;
    private boolean isParar;
    private JTextField textContador;   //recibe el campo de la ventana
    private JTextField textPrioridad;  //recibe el campo de prioridad

    public HiloContador(String name, JTextField textContador, JTextField textPrioridad) {
        super(name);
        this.textContador = textContador;
        this.textPrioridad = textPrioridad;
        
        this.contador = 0;
        this.isParar = false;
        setPriority(NORM_PRIORITY);
    }

    @Override
    public void run() {
        while (!isParar) {
            contador++;
            // actualiza los campos de texto en la ventana
            textContador.setText(String.valueOf(contador));
            textPrioridad.setText(String.valueOf(getPriority()));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void stopHilo() {
        isParar = true;
    }
}