package EjercicioAdivinarNumero;
import java.util.Random;
import java.util.Scanner;

public class AdivinarNumero {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
        Random rndm = new Random();
        
        int numeroSecreto = rndm.nextInt(100) + 1;
        int intentos = 0;
        int suNumero;
        boolean adivinado = false;

        System.out.println("Bienvenido al juego de Adivina el Número!");
        System.out.println("He generado un número entre 1 y 100. Intenta adivinarlo");

        // Bucle principal del juego
        while (!adivinado) {
            System.out.print("\nIntroduce tu intento: ");
            suNumero = entrada.nextInt();
            intentos++; // Incrementar el contador de intentos

            if (suNumero > numeroSecreto) {
                System.out.println("Demasiado alto. Intenta de nuevo.");
            } else if (suNumero < numeroSecreto) {
                System.out.println("Demasiado bajo. Intenta de nuevo.");
            } else {
                adivinado = true;
                System.out.println("Felicidades! Lo lograste en " + intentos + " intento(s).");
            }
        }

	}

}
