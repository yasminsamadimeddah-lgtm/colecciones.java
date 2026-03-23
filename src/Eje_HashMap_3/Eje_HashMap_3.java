package Eje_HashMap_3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Random;

public class Eje_HashMap_3 {
	   public static void main ( String argv[]){
		   var diccionario= new HashMap <String,String>();
		   Scanner sc = new Scanner (System.in);
		   //10 palabras
		   diccionario.put("hola","hello");
		   diccionario.put("adios","bye");
		   diccionario.put("coche","car");
		   diccionario.put("casa","house");
		   diccionario.put("flor","flower");
		   diccionario.put("nube","cloud");
		   diccionario.put("sol","sun");
		   diccionario.put("luna","moon");
		   diccionario.put("estrella","star");
		   diccionario.put("planeta","planet");
		   
//		   var palabras = new ArrayList<String>();
//		   for (String r : argv) {
//			palabras = r.
//		}
//		   
		   System.out.println("Seleccionando palabras...");
		   ArrayList <String> seleccionadas=obtenerPalabras(diccionario,5);
		   
		   int puntos=0;
		   for(String palabra:seleccionadas) {
			   System.out.println("Palabra en español : "+palabra);
			   System.out.println("Palabra en ingles : ");
			   String palabraUsuario =sc.nextLine(); //puedo poner .toLowerCase() y quitar lo otro
			   if(diccionario.get(palabra).equalsIgnoreCase(palabraUsuario)) { //
				   System.out.println("--Respuesta Correcta!");
				   puntos++;
			   }else {
				   System.out.println("--Respuesta Incorrecta");
			   }
			   
		   }
		   System.out.println("Total de puntos : "+puntos);
		   
	   }

	   private static ArrayList<String> obtenerPalabras(HashMap<String, String> diccionario, int numPalabras) {
		   var listaEspañol=new ArrayList <String>(diccionario.keySet());
		   var listaSeleccionada = new ArrayList <String>();
		   var rd = new Random();
		   for(int i=1; i<=numPalabras;i++) {
			   boolean nueva=false;
			   do {
			   int posicion = rd.nextInt(listaEspañol.size());
			   String palabra = listaEspañol.get(posicion);
			   if( !listaSeleccionada.contains(palabra)) {
				   listaSeleccionada.add(palabra);
				   nueva=true;
			   }
			   }while(!nueva);
		   }
		   return listaSeleccionada;
	   }
	   
	   
	   private static ArrayList<String> obtenerPalabras2(HashMap<String, String> diccionario, int numPalabras) {
		   List<String>resu =new ArrayList <String>(diccionario.keySet());
		  Collections.shuffle(resu);
		  resu=resu.subList(0, numPalabras);
		   
		   return new ArrayList<String>(resu);
	   }

	   
	   
	   
	   
	   
//System.out.println("Palabara en castellano : ");
//String palbraCas=sc.nextLine();
//		   System.out.println("Palabara en Ingles: ");
//		   String palabraIng=sc.nextLine();
//		   if(diccionario.get("").equals(palabraIng)) {
//			   System.out.println("Acieto!!!");
//		   }else {
//			   System.out.println("Fallo");
//		   }
			}