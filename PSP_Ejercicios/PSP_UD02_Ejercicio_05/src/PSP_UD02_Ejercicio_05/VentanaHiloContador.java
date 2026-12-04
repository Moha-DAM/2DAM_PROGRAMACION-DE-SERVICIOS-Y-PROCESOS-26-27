package PSP_UD02_Ejercicio_05;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class VentanaHiloContador extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textCountH1;
	private JTextField textCountH2;
	private JTextField textCountH3;
	private JTextField textPriH1;
	private JTextField textPriH2;
	private JTextField textPriH3;
	
	private JButton btnFinHilo1 ;
	private JButton btnFinHilo2 ;
	private JButton btnFinHilo3 ;
	private JButton btnMinHilo1 ;
	private JButton btnMinHilo2 ;
	private JButton btnMinHilo3 ;
	private JButton btnMasHilo1 ;
	private JButton btnMasHilo2 ;
	private JButton btnMasHilo3 ;
	private JButton btnFinalizarTodosHilos ;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
	
		EventQueue.invokeLater(new Runnable() {
			
			public void run() {				
				try {
					VentanaHiloContador ventanaHilo = new VentanaHiloContador();
					ventanaHilo.setVisible(true);
					
				} catch (Exception e) {
					e.printStackTrace();
				}								
			}
			
		});		
	}

	/**
	 * Create the frame.
	 */
	public VentanaHiloContador() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 427, 414);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnFinHilo1 = new JButton("Fin Hilo 1");
		btnFinHilo1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnFinHilo1.setBounds(159, 30, 97, 21);
		contentPane.add(btnFinHilo1);
		
		btnFinHilo2 = new JButton("Fin Hilo 2");
		btnFinHilo2.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnFinHilo2.setBounds(159, 85, 97, 21);
		contentPane.add(btnFinHilo2);
		
		btnFinHilo3 = new JButton("Fin Hilo 3");
		btnFinHilo3.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnFinHilo3.setBounds(159, 138, 97, 21);
		contentPane.add(btnFinHilo3);
		
		btnMinHilo1 = new JButton("- -");
		btnMinHilo1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMinHilo1.setBounds(99, 30, 54, 21);
		contentPane.add(btnMinHilo1);
		
		btnMinHilo3 = new JButton("- -");
		btnMinHilo3.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMinHilo3.setBounds(99, 137, 54, 21);
		contentPane.add(btnMinHilo3);
		
		btnMinHilo2 = new JButton("- -");
		btnMinHilo2.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMinHilo2.setBounds(99, 85, 54, 21);
		contentPane.add(btnMinHilo2);
		
		btnMasHilo1 = new JButton("++");
		btnMasHilo1.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMasHilo1.setBounds(266, 30, 54, 21);
		contentPane.add(btnMasHilo1);
		
		btnMasHilo2 = new JButton("++");
		btnMasHilo2.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMasHilo2.setBounds(266, 85, 54, 21);
		contentPane.add(btnMasHilo2);
		
		btnMasHilo3 = new JButton("++");
		btnMasHilo3.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMasHilo3.setBounds(266, 138, 54, 21);
		contentPane.add(btnMasHilo3);
		
		btnFinalizarTodosHilos = new JButton("FinalizarTodos Hilos");
		btnFinalizarTodosHilos.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnFinalizarTodosHilos.setBounds(133, 186, 163, 21);
		contentPane.add(btnFinalizarTodosHilos);
		
		JLabel lblHilo1 = new JLabel("Hilo 1 :");
		lblHilo1.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblHilo1.setBounds(80, 229, 66, 28);
		contentPane.add(lblHilo1);
		
		JLabel lblHilo2 = new JLabel("Hilo 2 :");
		lblHilo2.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblHilo2.setBounds(80, 267, 66, 28);
		contentPane.add(lblHilo2);
		
		JLabel lblHilo3 = new JLabel("Hilo 3 :");
		lblHilo3.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblHilo3.setBounds(80, 305, 66, 28);
		contentPane.add(lblHilo3);
		
		JLabel lblPriHilo1 = new JLabel("Prioridad :");
		lblPriHilo1.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblPriHilo1.setBounds(210, 229, 91, 28);
		contentPane.add(lblPriHilo1);
		
		JLabel lblPriHilo2 = new JLabel("Prioridad :");
		lblPriHilo2.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblPriHilo2.setBounds(210, 267, 91, 28);
		contentPane.add(lblPriHilo2);
		
		JLabel lblPriHilo3 = new JLabel("Prioridad :");
		lblPriHilo3.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblPriHilo3.setBounds(210, 305, 91, 28);
		contentPane.add(lblPriHilo3);
		
		textCountH1 = new JTextField();
		textCountH1.setBounds(139, 236, 54, 18);
		contentPane.add(textCountH1);
		textCountH1.setColumns(10);
		
		textCountH2 = new JTextField();
		textCountH2.setColumns(10);
		textCountH2.setBounds(139, 274, 54, 18);
		contentPane.add(textCountH2);
		
		textCountH3 = new JTextField();
		textCountH3.setColumns(10);
		textCountH3.setBounds(139, 312, 54, 18);
		contentPane.add(textCountH3);
		
		textPriH1 = new JTextField();
		textPriH1.setColumns(10);
		textPriH1.setBounds(298, 236, 54, 18);
		contentPane.add(textPriH1);
		
		textPriH2 = new JTextField();
		textPriH2.setColumns(10);
		textPriH2.setBounds(298, 274, 54, 18);
		contentPane.add(textPriH2);
		
		textPriH3 = new JTextField();
		textPriH3.setColumns(10);
		textPriH3.setBounds(298, 312, 54, 18);
		contentPane.add(textPriH3);
	
//------------------------------------------------------------------------------

		HiloContador hilo1 = new HiloContador("Hilo 1", textCountH1, textPriH1);
		HiloContador hilo2 = new HiloContador("Hilo 2", textCountH2, textPriH2);
		HiloContador hilo3 = new HiloContador("Hilo 3", textCountH3, textPriH3);

		//ActionListeners de los botones Finalizar
		btnFinHilo1.addActionListener(e -> hilo1.stopHilo());
		btnFinHilo2.addActionListener(e -> hilo2.stopHilo());
		btnFinHilo3.addActionListener(e -> hilo3.stopHilo());

		//ActionListeners de los botones -- prioridad min
		btnMinHilo1.addActionListener(e -> hilo1.setPriority(Thread.MIN_PRIORITY));
		btnMinHilo2.addActionListener(e -> hilo2.setPriority(Thread.MIN_PRIORITY));
		btnMinHilo3.addActionListener(e -> hilo3.setPriority(Thread.MIN_PRIORITY));

		//ActionListeners de los botones ++ prioridad max
		btnMasHilo1.addActionListener(e -> hilo1.setPriority(Thread.MAX_PRIORITY));
		btnMasHilo2.addActionListener(e -> hilo2.setPriority(Thread.MAX_PRIORITY));
		btnMasHilo3.addActionListener(e -> hilo3.setPriority(Thread.MAX_PRIORITY));

		//Boton Finalizar todos
		btnFinalizarTodosHilos.addActionListener(e -> {
		    hilo1.stopHilo();
		    hilo2.stopHilo();
		    hilo3.stopHilo();
		});

		//Arrancar los hilos
		hilo1.start();
		hilo2.start();
		hilo3.start();

	}
	
	
	
	
}
