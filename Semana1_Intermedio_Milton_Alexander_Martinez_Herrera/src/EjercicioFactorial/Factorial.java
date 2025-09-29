package EjercicioFactorial;
import java.util.Scanner;


public class Factorial {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingresa un numero para calcular su factorial: ");
        int numero = entrada.nextInt();
        
        if (numero == 0) {
            System.out.println("El factorial de 0 es 1.");
        } else if (numero < 0) {
            System.out.println("No se puede calcular el factorial de un numero negativo.");
        } else {
            long factorial = 1;
            for (int i = 1; i <= numero; i++) {
                factorial *= i;
            }
            System.out.println("El factorial de " + numero + " es: " + factorial);
        }
	}

}
