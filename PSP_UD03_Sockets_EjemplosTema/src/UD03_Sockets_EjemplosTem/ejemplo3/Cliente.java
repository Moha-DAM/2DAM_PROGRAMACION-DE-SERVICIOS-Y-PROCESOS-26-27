package UD03_Sockets_EjemplosTem.ejemplo3;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * EJEMPLO 3 - CLIENTE QUE RECIBE UN ARCHIVO (diapositivas 29 y 30)
 *
 *   1. Se conecta al servidor.
 *   2. Crea el stream de entrada del socket (DataInputStream).
 *   3. Crea el archivo nuevo donde va a guardar lo que reciba (FileOutputStream).
 *   4. Lee del socket a trozos y escribe cada trozo en el archivo,
 *      hasta que read() devuelve -1 (el servidor ha terminado y ha cerrado).
 *   5. Cierra todo.
 *
 * Guarda el archivo en archivos/recibido.txt
 * (en Eclipse pulsa F5 sobre el proyecto para verlo).
 */
public class Cliente {

	static final String HOST = "localhost";
	static final int PUERTO = 5002;
	static final int TAM_PAQUETE = 1024;                  // no tiene que ser igual que el del servidor
	static final String ARCHIVO = "archivos/recibido.txt"; // archivo nuevo que vamos a crear

	public static void main(String[] args) {

		try {
			// 1. Nos conectamos al servidor
			Socket client = new Socket(HOST, PUERTO);
			System.out.println("CLIENTE: conectado al servidor " + HOST + ":" + PUERTO);

			// 2. Stream de entrada del socket: por aquí llegan los bytes del archivo
			DataInputStream socketIS = new DataInputStream(client.getInputStream());

			// 3. Archivo nuevo donde guardamos lo recibido
			File file = new File(ARCHIVO);
			FileOutputStream fileOS = new FileOutputStream(file);

			// 4. Leemos a trozos y escribimos cada trozo en el archivo
			byte[] buffer = new byte[TAM_PAQUETE];
			int bytesRead;
			int total = 0;
			while ((bytesRead = socketIS.read(buffer)) != -1) {
				fileOS.write(buffer, 0, bytesRead);
				total += bytesRead;
			}

			// 5. Cerramos: primero los streams y después el socket
			fileOS.close();
			socketIS.close();
			client.close();
			System.out.println("CLIENTE: archivo recibido y guardado en " + ARCHIVO + " (" + total + " bytes)");
			System.out.println("CLIENTE: en Eclipse pulsa F5 sobre el proyecto para verlo.");

		} catch (IOException e) {
			System.out.println("CLIENTE: error: " + e);
		}
	}
}
