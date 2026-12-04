package UD03_Ejer_Socket_Objeto;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;


public class Servidor {

	public static void main(String[] args) throws Exception {
		
		final int PUERTO = 5001 ;

        // 1. Abrimos el puerto y esperamos a un cliente
        ServerSocket servidor = new ServerSocket(PUERTO);
        System.out.println("Servidor esperando en el puerto " + PUERTO + "...");
        
        Socket cliente = servidor.accept();
        System.out.println("Cliente conectado");

        // 2. Canales de objetos: primero el Output, despues el Input
        ObjectOutputStream salida = new ObjectOutputStream(cliente.getOutputStream());
        ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream());

        // 3. Creamos la persona 
        Persona p = new Persona();
        p.setNif("16078123X");
        p.setNombre("Pepito");
        p.setApellido("Grillo");
        p.setFechaNacimiento(1990, 12, 12);
        p.setGenero('M');

        // 4. La enviamos al cliente
        salida.writeObject(p);
        System.out.println("Enviado al cliente:   " + p);

        // 5. Esperamos a que el cliente la devuelva modificada
        Persona pModificado = (Persona) entrada.readObject();

        // 6. Imprimimos la persona con los nuevos datos
        System.out.println("Recibido del cliente: " + pModificado);

        // 7. Cerramos: primero los streams, despues los sockets
        salida.close();
        entrada.close();
        cliente.close();
        servidor.close();

	}

}
