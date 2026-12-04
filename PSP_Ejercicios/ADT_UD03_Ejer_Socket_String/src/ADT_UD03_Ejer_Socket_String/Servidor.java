package ADT_UD03_Ejer_Socket_String;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) {
		
		final int  PUERTO = 5000;
		final int MAX_CLIENTES = 3 ;
				
		
		try {
			ServerSocket serverSocket = new ServerSocket(PUERTO); // la puerta del servidor ni enviar ni recibir datos
			System.out.println("Servidor a la espera de clientes en el puerto " + PUERTO);
				
			for(int i = 1 ; i <= MAX_CLIENTES ; i++) {
				
				//Socket: la conexion con un cliente concreto, Se crea uno por cada cliente
				Socket miCliente = serverSocket.accept(); // espera a que cliente se conecta
				System.out.println("Cliente nº " + i + " conectado");
				   
				DataInputStream entrada = new DataInputStream(miCliente.getInputStream());
				DataOutputStream salida = new  DataOutputStream(miCliente.getOutputStream());
				
			   //Leer el mensaje del cliente
				String msjCliente = entrada.readUTF();
				System.out.println("Mensaje recibido del Cliente : "+ msjCliente);
					
				//Responder al cliente
				salida.writeUTF("saludos desde el servidor al cliente No: " + i);
					
				miCliente.close();
			}
			
			// Al superar el max: el cliente nº 4 recibe el aviso y se le cierra
			Socket clienteExtra = serverSocket.accept();
			DataInputStream entradaEx = new DataInputStream(clienteExtra.getInputStream());
			
			entradaEx.readUTF(); // leemos su mensaje para cerrar la conexion limpiamente
			
			DataOutputStream salidaExtra = new DataOutputStream(clienteExtra.getOutputStream());	
            salidaExtra.writeUTF("Demasiados clientes por hoy");
            
            clienteExtra.close();   
		
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
/*
 * Analogía: un restaurante
	ServerSocket es la puerta del local: está ahí, abierta en una dirección fija,
	 y su única función es recibir a quien llega.
	accept() es el recepcionista que atiende al siguiente cliente que entra.
	Socket miCliente es la mesa asignada a ese cliente, donde se habla con él (pedido y comida).

	La puerta es siempre la misma, pero cada cliente tiene su propia mesa.
 */
	
}
