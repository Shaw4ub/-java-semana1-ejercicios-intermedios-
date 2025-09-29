package EjercicioFibonacci;
import java.util.Scanner;

public class SerieFibonacci {
	public static void main (String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("Cuantos numeros de la serie fibonacci quieres ver?");
		int n = entrada.nextInt();
		
		if (n <= 0) {
            System.out.println("ingresa un numero positivo.");
            return;
        }

        long a = 0;
        long b = 1;
        
        System.out.println("Los primeros " + n + " terminos de la serie de Fibonacci son:");
        
        if (n >= 1) {
            System.out.print(a);
        }
        if (n >= 2) {
            System.out.print(", " + b);
        }
        
        for (int i = 2; i < n; i++) {
            long siguiente = a + b;
            System.out.print(", " + siguiente);
            a = b;
            b = siguiente;
        }
        System.out.println();
        
	}
}
