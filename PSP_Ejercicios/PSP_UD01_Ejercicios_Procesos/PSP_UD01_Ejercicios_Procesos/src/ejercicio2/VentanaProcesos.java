package ejercicio2;

import java.awt.EventQueue;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

/**
 * EJERCICIO 2
 * Ventana con 3 botones. Cada botón lanza procesos distintos:
 *   1. Un programa del sistema (Bloc de notas)           -> mostramos su PID
 *   2. Un comando en la consola de Windows (ipconfig)     -> su PID y su resultado
 *   3. 5 veces el programa EjemploLectura del Ejercicio 1 -> 5 PID y 5 resultados
 * Arriba mostramos también el PID del proceso PADRE (esta ventana).
 *
 * IMPORTANTE: el botón 3 usa la clase ejercicio1.EjemploLectura,
 * que ya está compilada en la carpeta "bin" del proyecto.
 */
public class VentanaProcesos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea txtResultado;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaProcesos frame = new VentanaProcesos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VentanaProcesos() {
		setTitle("Ejercicio 2 - Procesos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 660, 520);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		// PID del proceso padre = el PID de este programa (la ventana)
		JLabel lblPadre = new JLabel("PID del proceso padre (esta ventana): " + ProcessHandle.current().pid());
		lblPadre.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblPadre.setBounds(20, 15, 600, 25);
		contentPane.add(lblPadre);

		JButton btnPrograma = new JButton("1. Programa del sistema");
		btnPrograma.setBounds(20, 50, 190, 35);
		contentPane.add(btnPrograma);

		JButton btnComando = new JButton("2. Comando en cmd");
		btnComando.setBounds(225, 50, 190, 35);
		contentPane.add(btnComando);

		JButton btnLectura = new JButton("3. EjemploLectura x5");
		btnLectura.setBounds(430, 50, 190, 35);
		contentPane.add(btnLectura);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 100, 600, 360);
		contentPane.add(scrollPane);

		txtResultado = new JTextArea();
		txtResultado.setEditable(false);
		txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
		scrollPane.setViewportView(txtResultado);

		// Qué hace cada botón
		btnPrograma.addActionListener(e -> lanzarPrograma());
		btnComando.addActionListener(e -> lanzarComando());
		btnLectura.addActionListener(e -> lanzarEjemploLectura());

		escribir("Pulsa un botón para lanzar un proceso.");
	}

	// BOTÓN 1: abre el Bloc de notas y muestra su PID
	private void lanzarPrograma() {
		try {
			ProcessBuilder pb = new ProcessBuilder("notepad.exe");
			Process p = pb.start();

			escribir("\n=== 1. PROGRAMA DEL SISTEMA (Bloc de notas) ===");
			escribir("PID del Bloc de notas: " + p.pid());

		} catch (Exception e) {
			escribir("Error: " + e);
		}
	}

	// BOTÓN 2: ejecuta "ipconfig" en el cmd, muestra su PID y su resultado
	private void lanzarComando() {
		try {
			ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "ipconfig");
			Process p = pb.start();

			escribir("\n=== 2. COMANDO EN CMD (ipconfig) ===");
			escribir("PID del proceso: " + p.pid());

			// Primero leemos lo que escribe y después esperamos a que termine
			String salida = leerSalida(p);
			int codigo = p.waitFor();

			escribir("Resultado:");
			escribir(salida);
			escribir("Código de salida: " + codigo);

		} catch (Exception e) {
			escribir("Error: " + e);
		}
	}

	// BOTÓN 3: llama 5 veces a EjemploLectura (5 procesos distintos = 5 PID)
	private void lanzarEjemploLectura() {

		// Pedimos el dato que vamos a enviar a EjemploLectura
		String texto = JOptionPane.showInputDialog(this, "Texto para enviar a EjemploLectura:");
		if (texto == null) {
			return;   // el usuario ha pulsado Cancelar
		}

		escribir("\n=== 3. EJEMPLOLECTURA 5 VECES ===");

		// Ruta del java que usa Eclipse (en clase vale con poner "java")
		String java = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";

		for (int i = 1; i <= 5; i++) {
			try {
				ProcessBuilder pb = new ProcessBuilder(java, "ejercicio1.EjemploLectura");
				pb.directory(new File("bin"));     // carpeta donde están los .class
				Process p = pb.start();
				long pid = p.pid();

				// Le enviamos el texto (como si lo escribiera con el teclado)
				OutputStream os = p.getOutputStream();
				os.write((texto + "\n").getBytes());
				os.flush();
				os.close();

				// Leemos lo que contesta y esperamos a que termine
				String salida = leerSalida(p);
				int codigo = p.waitFor();

				escribir("--- Ejecución " + i + "  |  PID: " + pid + "  |  código de salida: " + codigo);
				escribir(salida);

			} catch (Exception e) {
				escribir("Error: " + e);
			}
		}
	}

	// Lee todo lo que escribe un proceso (su salida) y lo devuelve en un String
	private String leerSalida(Process p) throws IOException {
		InputStream is = p.getInputStream();
		String salida = "";
		int c;
		while ((c = is.read()) != -1) {
			salida += (char) c;
		}
		is.close();
		return salida;
	}

	// Añade una línea de texto al JTextArea
	private void escribir(String texto) {
		txtResultado.append(texto + "\n");
	}
}
