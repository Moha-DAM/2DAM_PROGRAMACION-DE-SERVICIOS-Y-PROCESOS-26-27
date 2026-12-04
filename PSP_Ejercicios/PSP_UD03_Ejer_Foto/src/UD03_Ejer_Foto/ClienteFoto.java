package UD03_Ejer_Foto;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


public class ClienteFoto {

	public static void main(String[] args) throws Exception {
		final int PUERTO = 5002;
		final String IP = "localhost";
		final String RUTA_COPIA = "img_copia/copia.jpg";

		//Por defecto mostramos "No disponible". Solo cambia si todo va bien.
		String urlFoto = "img/no-diponible.jpg";

		try {
			//Conectamos al servidor
			Socket skt = new Socket(IP, PUERTO);
			System.out.println("Conectado al servidor");

			//Stream de entrada del socket y fichero nuevo
			DataInputStream socketIS = new DataInputStream(skt.getInputStream());
			
			File file = new File(RUTA_COPIA);
			FileOutputStream fileOS = new FileOutputStream(file);

			//Recibimos los trozos y los escribimos en la copia
			byte[] buffer = new byte[1024];
			int bytesRead;
			int total = 0;
			
			while ((bytesRead = socketIS.read(buffer)) != -1) {
				
				fileOS.write(buffer, 0, bytesRead);
				total = total + bytesRead;
			}

			//Cerramos: primero los streams, despues el socket
			fileOS.close();
			socketIS.close();
			skt.close();

			//Si ha llegado algo, mostramos la COPIA recibida
			if (total > 0) {				
				System.out.println("Foto recibida: " + total + " bytes. Guardada en " + RUTA_COPIA);
				urlFoto = RUTA_COPIA;		
			} else {
				System.out.println("El servidor no ha enviado nada");
			}

		} catch (IOException e) {
			System.out.println("No se ha podido recibir la foto: " + e.getMessage());
		}

		//Mostramos la foto
		ImageIcon fotoE = new ImageIcon(urlFoto);
		JLabel foto = new JLabel(fotoE);
		
		JOptionPane.showMessageDialog(null, foto, "Ejercicio Foto", JOptionPane.PLAIN_MESSAGE);
		
	}
}
