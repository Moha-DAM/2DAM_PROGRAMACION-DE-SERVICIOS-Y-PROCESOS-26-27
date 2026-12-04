package UD03_Sockets_EjemplosTem.ejemplo3;

import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * EJEMPLO 3 - SERVIDOR QUE ENVÍA UN ARCHIVO (diapositivas 25 a 28)
 *
 *   1. Abre el ServerSocket y espera a un cliente (accept).
 *   2. Crea el stream de salida del socket (DataOutputStream).
 *   3. Abre el archivo para leerlo (BufferedInputStream + FileInputStream).
 *   4. Lee el archivo a trozos (paquetes de TAM_PAQUETE bytes) y envía cada trozo.
 *   5. Cierra todo. Al cerrar, el cliente sabe que el archivo se ha terminado.
 *
 * Envía el archivo archivos/original.txt (está en la carpeta "archivos" del proyecto).
 * EJECUTA PRIMERO EL SERVIDOR y después el Cliente.
 */
public class Servidor {

	static final int PUERTO = 5002;
	static final int TAM_PAQUETE = 4096;                 // tamaño de cada trozo (buffer), en bytes
	static final String RUTA = "archivos/original.txt";  // archivo que vamos a enviar

	public static void main(String[] args) {

		try {
			// 1. Abrimos el puerto y esperamos a un cliente
			ServerSocket ss = new ServerSocket(PUERTO);
			System.out.println("SERVIDOR: esperando a un cliente en el puerto " + PUERTO + "...");
			Socket cliente = ss.accept();

			// 2. Stream de salida del socket: por aquí van los bytes al cliente
			DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

			// 3. Abrimos el archivo para leerlo
			File fich = new File(RUTA);
			System.out.println("SERVIDOR: cliente conectado. Envío " + RUTA + " (" + fich.length() + " bytes)");
			BufferedInputStream fileInput = new BufferedInputStream(new FileInputStream(fich));

			// 4. Leemos el archivo a trozos y enviamos cada trozo
			//    read(buffer) llena el buffer y devuelve cuántos bytes ha leído (-1 = fin del archivo)
			//    write(buffer, 0, bytesRead) envía SOLO los bytes leídos (el último trozo suele ser más pequeño)
			byte[] buffer = new byte[TAM_PAQUETE];
			int bytesRead;
			int total = 0;
			while ((bytesRead = fileInput.read(buffer)) != -1) {
				salida.write(buffer, 0, bytesRead);
				total += bytesRead;
			}

			// 5. Cerramos. Al cerrar la salida, el read() del cliente devuelve -1: "ya no hay más"
			fileInput.close();
			salida.close();
			cliente.close();
			ss.close();
			System.out.println("SERVIDOR: archivo enviado (" + total + " bytes). Fin.");

		} catch (IOException e) {
			System.out.println("SERVIDOR: error: " + e);
		}
	}
}
