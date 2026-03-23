package ejeHasMap;

import java.util.HashMap;
import java.util.Scanner;

public class Eje_02 {
	public static void  main ( String argv[]) {
		var datuser = new HashMap <String ,String>();
		
		//Clave login,valor password
		datuser.put("root","root");
		datuser.put("alumno","alumno1");
		datuser.put("admin","12345");
		datuser.put("master","master");
		
		String login;
		String passwd;
		String passwd_store;
		Scanner sc = new Scanner (System.in);
		System.out.println("Login:");
		login= sc.nextLine();
		System.out.println("Password:");
		passwd=sc.nextLine();
		
		//recupera la clave almacenada (del hashmap???)
		passwd_store= datuser.get(login);
		int contador=0;
		
		while(contador<2) {
		if(passwd_store != null && passwd_store.equals(passwd)) {
			System.out.println("---  Bienvenido!  ---");
			break;
		}else {
			contador+=1;
			System.out.println("--- Usuario y clave incorrectos, intetelo otra vez ---");
			System.out.println("Login:");
			login= sc.nextLine();
			System.out.println("Password:");
			passwd=sc.nextLine();
			passwd_store=datuser.get(login);
			if(passwd_store !=null && passwd) {
				
			}
			System.out.println(contador);
		}	
		if(contador>=2) {
			System.out.println("ha superado el numero de intentos...");

		}
		}
		
		
	}

}
