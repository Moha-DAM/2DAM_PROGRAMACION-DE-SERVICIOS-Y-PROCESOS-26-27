package PSP_UD03_Sockets_EjemploObjeto;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClienteObjetos {
	
    public static void main(String[] args) throws Exception {
    	
        Socket socket = new Socket("localhost", 5000);

        ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());

        Persona p =  new Persona("Ana", 30);
        
        salida.writeObject(p);
        System.out.println("Cliente Envia  : " + p);

        Persona respuesta = (Persona) entrada.readObject();
        System.out.println("El servidor devuelve: " + respuesta);   // Ana (31 años)

        salida.close();
        entrada.close();
        socket.close();
    }
}