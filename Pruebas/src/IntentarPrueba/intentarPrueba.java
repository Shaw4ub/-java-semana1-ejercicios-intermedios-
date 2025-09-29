package IntentarPrueba;

import java.util.Scanner;

public class intentarPrueba {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String nombre;
		
		System.out.print("Ingrese su nombre: ");
		nombre = scanner.nextLine();
		
		double suma = 0;
		int contador = 0;
		
		for (int i=1; i<=3; i++) {
			System.out.print("Ingrese la nota " + i + ": ");
			double nota = scanner.nextDouble();
			suma += nota;
			
			contador++;
		}
		
		double promedio = suma / contador;
		
		System.out.printf("Promedio de %.2f%n", promedio);
		
		if (promedio >=7) {
			System.out.println("\n Felicidades " + nombre + ", has aprobado");
		} else {
			System.out.println("\n Lo siento " + nombre + ", has reprobado.");
		}
	}
}
