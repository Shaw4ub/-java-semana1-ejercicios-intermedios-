package EjercicioCalculadora;

import java.util.Scanner;

public class CalculadoraAvanzada {
	public static void main (String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int a, b;
		float c, d;
		int opcion;
		do {
			
			System.out.println("========================");
			System.out.println("--Calculadora avanzada--");
			System.out.println("========================");
			System.out.println("1. Suma");
			System.out.println("2. Resta");
			System.out.println("3. Multiplicacion");
			System.out.println("4. Division");
			System.out.println("5. Potencia");
			System.out.println("6. Raiz");
			System.out.println("7. Salir");
			System.out.println("=====================");
			System.out.println("Selecciona una opcion: ");
			opcion = entrada.nextInt();
			switch(opcion) {
			case 1:
				System.out.println("Digite el primer numero a sumar: ");
				a = entrada.nextInt();
				System.out.println("Digite el segundo numero a sumar: ");
				b = entrada.nextInt();
				int suma = a + b;
				System.out.println("La suma de los numeros es: " + suma);
				break;
			case 2:
				System.out.println("Digite el primer numero a restar: ");
				a = entrada.nextInt();
				System.out.println("Digite el segundo numero a restar: ");
				b = entrada.nextInt();
				int resta = a - b;
				System.out.println("La suma de los numeros es: " + resta);
				break;
			case 3:
				System.out.println("Digite el primer numero a multiplicar: ");
				a = entrada.nextInt();
				System.out.println("Digite el segundo numero a multiplicar: ");
				b = entrada.nextInt();
				int multi = a * b;
				System.out.println("La suma de los numeros es: " + multi);
				break;
			case 4:
				System.out.println("Digite el primer numero a dividir: ");
				c = entrada.nextInt();
				System.out.println("Digite el segundo numero a dividir: ");
				d = entrada.nextInt();
				float division;
				if (d != 0) {
					division = c / d;
					System.out.println("El resultado de la division es: " + division);
				}else {
					System.out.println("Operacion invalida, el divisor no puede ser 0");
				}
				break;
			case 5:
				System.out.println("Digite un numero: ");
				a = entrada.nextInt();
				System.out.println("Digite la potencia: ");
				b = entrada.nextInt();
				double potencia = Math.pow(a, b);
				System.out.println("El resultado de la potencia de " + a + " es: " + potencia);
				break;
				
			case 6:
				System.out.println("Digite un numero: ");
				a = entrada.nextInt();
				double raiz = Math.sqrt(a);
				System.out.println("El resultado de la raiz de " + a + " es: " + raiz);
				break;
				
			case 7:
				System.out.println("Gracias por usar la calculadora");
				break;
			default:
				System.out.println("Opcion invalida. Intenta de nuevo");
			}
			System.out.println("");
		} while (opcion != 7);
	}
}
