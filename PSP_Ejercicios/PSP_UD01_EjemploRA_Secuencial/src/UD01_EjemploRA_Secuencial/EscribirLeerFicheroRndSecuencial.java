package UD01_EjemploRA_Secuencial;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class EscribirLeerFicheroRndSecuencial {

	public static void main(String[] args) throws IOException {
		
		escriberFicheroRndSecuencial();
		leerFicheroRndSecuencial() ;
		

	}

	public static void escriberFicheroRndSecuencial(){
		 try {
	            File fichero = new File("Ficheros/AleatorioEmple.dat");
	          
	            if (fichero.exists()) fichero.delete(); 
	            
	            RandomAccessFile file = new RandomAccessFile(fichero, "rw");

	           
	            int[] ids = {1, 2, 3};
	            String[] apellidos = {"FERNANDEZ", "LOPEZ", "MARTIN"};
	            int[] deps = {10, 20, 10};
	            double[] salarios = {2500.50, 1800.00, 3200.75};

	            StringBuffer buffer = null;

	            for (int i = 0; i < ids.length; i++) {
	                file.writeInt(ids[i]); // 4 bytes

	               
	                buffer = new StringBuffer(apellidos[i]); // 20 bytes
	                buffer.setLength(10); //Fuerza a que tenga 10 caracteres (rellena con nulos)
	                file.writeChars(buffer.toString()); 

	                file.writeInt(deps[i]); // 4 bytes
	                file.writeDouble(salarios[i]); // 8 bytes
	            }
	            file.close();
	            
	            System.out.println("Fichero 'AleatorioEmple.dat' creado ");
	            
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	}
	
	public static void leerFicheroRndSecuencial() throws IOException {
		
		File fichero = new File("Ficheros/AleatorioEmple.dat"); //declara el fichero de acceso aleatorio
		RandomAccessFile file = new RandomAccessFile(fichero, "r");
		
		int id, dep, posicion;
		Double salario;
		char apellido[] = new char[10] ;
		char letra ;
		
		posicion = 0; //para situarnos al principio
		file.seek(posicion); //Mueve el puntero de lectura al byte 0, es decir, al principio absoluto del fichero. Esto es vital para empezar a leer desde el primer empleado.
		
		while(file.getFilePointer() < file.length()){//recorro el fichero
		    id = file.readInt(); 
		   
		    for (int i = 0; i < apellido.length; i++) {
		        letra = file.readChar();
		        apellido[i] = letra; //los voy guardando en el array
		    }
		    String apellidos = new String(apellido); //convierto a String el array char
		    
		    dep = file.readInt(); 
		    salario = file.readDouble(); 
		    
		    if(id>0) {
		        System.out.printf("ID: %s, Apellido: %s, Departamento: %d, Salario: %.2f %n", 
		        					id, apellidos.trim(), dep, salario);
		    }
		    
		    posicion = posicion + 36 ; //me posiciono para el sig empleado, cada empleado ocupa 36 bytes	
		    //Resumen de bytes leídos por empleado: 4 (ID) + 20 (Apellido) + 4 (Dep) + 8 (Salario) = 36 bytes.
		}
		
		file.close(); 
		
	}
}
