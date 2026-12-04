package UD02_Ejercicio_07;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;

public class GanadorVentana extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	
	/**
	 * Create the frame.
	 */
	public GanadorVentana(String nombre, JFrame ventanaCarrera) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
	    JLabel lblGanador = new JLabel(nombre);   // muestra el nombre del ganador
		lblGanador.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		lblGanador.setBounds(79, 94, 257, 21);
		contentPane.add(lblGanador);
		
		JLabel lblNewLabel = new JLabel("Caballo Ganador : ");
		lblNewLabel.setForeground(new Color(0, 255, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		lblNewLabel.setBounds(79, 40, 212, 21);
		contentPane.add(lblNewLabel);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnVolver.setBounds(161, 190, 84, 20);
		contentPane.add(btnVolver);

		btnVolver.addActionListener(e -> {
	        ventanaCarrera.setVisible(true);   // se ve otra vez la carrera
	        dispose();                         // se cierra esta ventana
	    });
	}
}
