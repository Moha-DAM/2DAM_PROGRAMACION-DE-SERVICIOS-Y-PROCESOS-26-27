package UD03_Sockets_EjemplosTem.ejemplo4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * EJEMPLO 4 - EL HILO QUE ATIENDE A UN CLIENTE
 *
 * Es un hilo normal de la UD2 (extends Thread). Recibe en el constructor
 * el Socket del cliente que tiene que atender, y en run() hace la conversación:
 *   1. Crea los streams del socket.
 *   2. Saluda al cliente.
 *   3. Bucle: lee un mensaje, lo muestra y contesta, hasta que el cliente escribe "fin".
 *   4. Se despide y cierra todo.
 *
 * Hay un ServidorHilo por cada cliente conectado, y todos funcionan a la vez.
 */
public class ServidorHilo extends Thread {

	private Socket cliente;    // el socket del cliente que atiende este hilo
	private int numCliente;    // número del cliente, para distinguirlos en la consola

	public ServidorHilo(Socket cliente, int numCliente) {
		this.cliente = cliente;
		this.numCliente = numCliente;
	}

	@Override
	public void run() {

		try {
			// 1. El hilo crea sus propios streams sobre el socket de SU cliente
			DataInputStream entrada = new DataInputStream(cliente.getInputStream());
			DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

			// 2. Saludamos al cliente
			salida.writeUTF("Bienvenido, eres el cliente " + numCliente + ". Escribe 'fin' para salir.");

			// 3. Conversación: leer -> mostrar -> contestar, hasta recibir "fin"
			String mensaje = entrada.readUTF();
			while (!mensaje.equalsIgnoreCase("fin")) {
				System.out.println("HILO " + numCliente + ": el cliente " + numCliente + " dice: " + mensaje);
				salida.writeUTF("Servidor (hilo " + numCliente + "): he recibido '" + mensaje + "'");
				mensaje = entrada.readUTF();
			}

			// 4. Nos despedimos y cerramos: primero streams y después el socket
			salida.writeUTF("Adiós, cliente " + numCliente);
			salida.close();
			entrada.close();
			cliente.close();
			System.out.println("HILO " + numCliente + ": el cliente " + numCliente + " se ha desconectado.");

		} catch (IOException e) {
			// Por ejemplo, si el cliente cierra la ventana sin escribir "fin"
			System.out.println("HILO " + numCliente + ": se ha perdido la conexión con el cliente (" + e + ")");
		}
	}
}
