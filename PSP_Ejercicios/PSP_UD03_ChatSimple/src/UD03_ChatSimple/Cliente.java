package UD03_ChatSimple;

import java.io.IOException;
import java.net.Socket;

public class Cliente {

	public static void main(String[] args) throws IOException {

		final int PUERTO = 5003;
		final String IP = "localhost";

		// 1. Nos conectamos al servidor
		Socket socket = new Socket(IP, PUERTO);
		System.out.println("Conectado al servidor. Escribe \"salir\" para terminar");

		// 2. Creamos y arrancamos los dos hilos
		EnviarThread enviar = new EnviarThread(socket);
		RecibirThread recibir = new RecibirThread(socket);
		enviar.start();
		recibir.start();
	}
}