package UD03_ChatSimple;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) throws IOException {

		final int PUERTO = 5003;

		// 1. Esperamos al cliente
		ServerSocket server = new ServerSocket(PUERTO);
		System.out.println("Servidor esperando en el puerto " + PUERTO + "...");
		Socket cliente = server.accept();
		System.out.println("Cliente conectado. Escribe \"salir\" para terminar");

		// 2. Creamos y arrancamos los dos hilos
		EnviarThread enviar = new EnviarThread(cliente);
		RecibirThread recibir = new RecibirThread(cliente);
		enviar.start();
		recibir.start();
	}
}