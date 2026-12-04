package UD03_Sockets_EjemplosTem.ejemplo1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 * EJEMPLO 1 - CLIENTE (diapositivas 11 a 18 y 21)
 *
 *   1. Se conecta al servidor con su IP y su puerto: new Socket(host, puerto).
 *   2. Crea los streams de entrada y salida.
 *   3. Pide un mensaje al usuario y se lo envía al servidor.
 *   4. Lee la respuesta del servidor.
 *   5. Cierra todo: primero los streams y después el socket.
 *
 * Antes de ejecutar el cliente, el Servidor tiene que estar arrancado.
 */
public class Cliente {

	// Dónde está el servidor. "localhost" = este mismo ordenador.
	// Para conectarte a otro PC, pon aquí su IP (la ves con ipconfig), por ejemplo "192.168.1.20"
	static final String HOST = "localhost";
	static final int PUERTO = 5000;      // tiene que ser EL MISMO puerto que el del servidor

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			// 1. Nos conectamos al servidor (IP + puerto)
			Socket miCliente = new Socket(HOST, PUERTO);
			System.out.println("CLIENTE: conectado al servidor " + HOST + ":" + PUERTO);

			// 2. Creamos los streams
			DataInputStream entrada = new DataInputStream(miCliente.getInputStream());
			DataOutputStream salida = new DataOutputStream(miCliente.getOutputStream());

			// 3. Pedimos un mensaje al usuario y lo enviamos al servidor
			System.out.print("CLIENTE: escribe un mensaje para el servidor: ");
			String mensaje = sc.nextLine();
			salida.writeUTF(mensaje);

			// 4. Leemos la respuesta del servidor (readUTF espera hasta que llega)
			String respuesta = entrada.readUTF();
			System.out.println("CLIENTE: el servidor responde: " + respuesta);

			// 5. Cerramos: primero los streams y después el socket
			salida.close();
			entrada.close();
			miCliente.close();
			System.out.println("CLIENTE: conexión cerrada.");

		} catch (IOException e) {
			// "Connection refused" = el servidor no está arrancado
			System.out.println("CLIENTE: error: " + e);
		}

		sc.close();
	}
}
