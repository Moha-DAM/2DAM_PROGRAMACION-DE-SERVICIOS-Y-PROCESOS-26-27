package UD02_Ejercicio_07;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JProgressBar;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;

public class CarreraVentana extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtPrioC1;
	private JTextField txtPrioC2;
	private JTextField txtPrioC3;
	private JTextField txtPrioC4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CarreraVentana frame = new CarreraVentana();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CarreraVentana() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 410, 228);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblGanador = new JLabel("Ganador");
		lblGanador.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
		lblGanador.setBounds(121, 10, 199, 13);
		contentPane.add(lblGanador);
		
		JProgressBar progressBarC1 = new JProgressBar();
		progressBarC1.setForeground(new Color(255, 128, 255));
		progressBarC1.setBounds(105, 58, 158, 13);
		contentPane.add(progressBarC1);
		
		JLabel lblC1 = new JLabel("Caballo1");
		lblC1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblC1.setBounds(20, 58, 61, 12);
		contentPane.add(lblC1);
		
		JLabel lblC2 = new JLabel("Caballo2");
		lblC2.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblC2.setBounds(20, 81, 61, 12);
		contentPane.add(lblC2);
		
		JProgressBar progressBarC2 = new JProgressBar();
		progressBarC2.setForeground(new Color(0, 120, 212));
		progressBarC2.setBounds(105, 81, 158, 13);
		contentPane.add(progressBarC2);
		
		JLabel lblC3 = new JLabel("Caballo3");
		lblC3.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblC3.setBounds(20, 103, 61, 12);
		contentPane.add(lblC3);
		
		JProgressBar progressBarC3 = new JProgressBar();
		progressBarC3.setForeground(new Color(255, 0, 128));
		progressBarC3.setBounds(105, 103, 158, 13);
		contentPane.add(progressBarC3);
		
		JLabel lblC4 = new JLabel("Caballo4");
		lblC4.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblC4.setBounds(20, 124, 61, 12);
		contentPane.add(lblC4);
		
		JProgressBar progressBarC4 = new JProgressBar();
		progressBarC4.setForeground(new Color(0, 255, 0));
		progressBarC4.setBounds(105, 124, 158, 13);
		contentPane.add(progressBarC4);
		
		JButton btnEmpezar = new JButton("Empieza la Carrera");
		btnEmpezar.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 13));
		btnEmpezar.setBounds(110, 161, 169, 20);
		contentPane.add(btnEmpezar);

	
	JLabel lblPr = new JLabel("Progreso");
	lblPr.setFont(new Font("Tahoma", Font.BOLD, 12));
	lblPr.setBounds(145, 33, 61, 15);
	contentPane.add(lblPr);
	
	JLabel lblPrioredad = new JLabel("Prioredad");
	lblPrioredad.setFont(new Font("Tahoma", Font.BOLD, 12));
	lblPrioredad.setBounds(304, 33, 61, 15);
	contentPane.add(lblPrioredad);
	
	txtPrioC1 = new JTextField();
	txtPrioC1.setFont(new Font("Tahoma", Font.PLAIN, 12));
	txtPrioC1.setBounds(316, 58, 43, 13);
	contentPane.add(txtPrioC1);
	txtPrioC1.setColumns(10);
	txtPrioC1.setText("6") ;
	
	txtPrioC2 = new JTextField();
	txtPrioC2.setFont(new Font("Tahoma", Font.PLAIN, 12));
	txtPrioC2.setColumns(10);
	txtPrioC2.setBounds(316, 79, 43, 13);
	contentPane.add(txtPrioC2);
	txtPrioC2.setText("6") ;
	
	txtPrioC3 = new JTextField();
	txtPrioC3.setFont(new Font("Tahoma", Font.PLAIN, 12));
	txtPrioC3.setColumns(10);
	txtPrioC3.setBounds(316, 101, 43, 13);
	contentPane.add(txtPrioC3);
	txtPrioC3.setText("6") ;
	
	txtPrioC4 = new JTextField();
	txtPrioC4.setFont(new Font("Tahoma", Font.PLAIN, 12));
	txtPrioC4.setColumns(10);
	txtPrioC4.setBounds(316, 122, 43, 13);
	contentPane.add(txtPrioC4);
	txtPrioC4.setText("6") ;
	
//-------------------------------------------------------------------------		
		
	btnEmpezar.addActionListener(e -> {
		
		lblGanador.setText("Ganador");   // ¡importante!
		
		Caballo C1 = new Caballo("Caballo1", progressBarC1, lblGanador, this);
		Caballo C2 = new Caballo("Caballo2", progressBarC2, lblGanador, this);
		Caballo C3 = new Caballo("Caballo3", progressBarC3, lblGanador, this);
		Caballo C4 = new Caballo("Caballo4", progressBarC4, lblGanador, this);
		
		C1.limpiar() ; C2.limpiar() ;  C3.limpiar() ; C4.limpiar() ;
		
		C1.setPriority(Integer.parseInt(txtPrioC1.getText()));
		C2.setPriority(Integer.parseInt(txtPrioC2.getText()));
		C3.setPriority(Integer.parseInt(txtPrioC3.getText()));
		C4.setPriority(Integer.parseInt(txtPrioC4.getText()));
		
		C1.start();
		C2.start();
		C3.start();
		C4.start();
	});
	
	}
}
