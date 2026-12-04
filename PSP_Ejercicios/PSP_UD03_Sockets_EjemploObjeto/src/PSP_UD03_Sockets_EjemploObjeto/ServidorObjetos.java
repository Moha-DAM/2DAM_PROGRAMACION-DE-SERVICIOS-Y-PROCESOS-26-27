package PSP_UD03_Sockets_EjemploObjeto;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorObjetos {
	
    public static void main(String[] args) throws Exception {
    	
        ServerSocket servidor = new ServerSocket(5000);
        System.out.println("Servidor a la espera de clientes en el puerto 5000"); 
        
        Socket cliente = servidor.accept();
        System.out.println("Cliente conectado"); 
        
        // IMPORTANTE: primero el Output, después el Input
        ObjectOutputStream salida = new ObjectOutputStream(cliente.getOutputStream());
        ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream());

        // readObject() devuelve Object: hay que hacer casting
        Persona p = (Persona) entrada.readObject();
        System.out.println("Servidor ha Recibido: " + p);

        // Modificamos el objeto y lo devolvemos
        p.setEdad(p.getEdad() + 1);
        salida.writeObject(p);
        System.out.println("Servidor Envia  : " + p);
        
        entrada.close();
        salida.close();
        cliente.close();
        servidor.close();
    }
}
