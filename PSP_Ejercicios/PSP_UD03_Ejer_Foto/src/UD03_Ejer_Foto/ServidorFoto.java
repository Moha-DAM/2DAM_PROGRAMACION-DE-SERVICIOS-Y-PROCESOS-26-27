package UD03_Ejer_Foto;


import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorFoto {

	public static void main(String[] args) throws IOException {
		 
		final int PUERTO = 5002;
		final String RUTA_FOTO = "img/foto.jpg";

		ServerSocket server = new ServerSocket(PUERTO);
		System.out.println("Servidor esperando en el puerto " + PUERTO + "...");

		Socket cliente = server.accept();
		System.out.println("Cliente conectado");

		// Stream de salida del socket
		DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

		// Abrimos la foto para leerla
		File fich = new File(RUTA_FOTO);
		BufferedInputStream fileInput = new BufferedInputStream(new FileInputStream(fich));

		//Leemos la foto por trozos y enviamos cada trozo
		byte[] buffer = new byte[4096];
		int bytesRead;
		
		while ((bytesRead = fileInput.read(buffer)) != -1) {
			
			salida.write(buffer, 0, bytesRead);
		}
		
		System.out.println("Foto enviada: " + fich.length() + " bytes");

		//Cerramos: primero los streams, despues los sockets
		fileInput.close();
		salida.close();
		cliente.close();
		server.close();
		
	}
}
