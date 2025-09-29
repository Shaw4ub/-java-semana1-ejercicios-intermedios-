package ejercicioPrimos;

import java.util.Scanner;

public class NumerosPrimos {
	public static void main (String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Ingresa un numero para ver si es primo: ");
		int numero = entrada.nextInt();
		
		if(numero <= 1 ) {
			System.out.println(numero + "no es un numero primo");
			return;
		}
		
		boolean esPrimo = true;
		
		for(int i=2; i <= numero / 2; i++) {
			if (numero % i == 0) {
				esPrimo = false;
				break;
			}
			
		}
		
		if (esPrimo) {
			System.out.println(numero + " es un numero primo");
		}else {
			System.out.println(numero + " no es un numero primo");
		}
	}
}
