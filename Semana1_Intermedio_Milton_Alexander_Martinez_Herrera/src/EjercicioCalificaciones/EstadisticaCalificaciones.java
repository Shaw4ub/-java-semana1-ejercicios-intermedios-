package EjercicioCalificaciones;
import java.util.Scanner;

public class EstadisticaCalificaciones {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Ingrese la cantidad de estudiantes (N): ");
        int n = entrada.nextInt();
        
        if (n <= 0) {
            System.out.println("La cantidad de estudiantes debe ser un número positivo.");
            return;
        }
        
        double sumaNotas = 0;
        double notaMasAlta = -1;
        double notaMasBaja = 11;
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese la nota del estudiante " + i + " (entre 0 y 10): ");
            double nota = entrada.nextDouble();

            // Validar que la nota esté en el rango correcto
            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida. La nota debe estar entre 0 y 10. Por favor, ingrese de nuevo.");
                i--; // Retroceder el contador para repetir el mismo estudiante
                continue;
            }
            
            sumaNotas += nota;

            // Actualizar la nota más alta
            if (nota > notaMasAlta) {
                notaMasAlta = nota;
            }

            // Actualizar la nota más baja
            if (nota < notaMasBaja) {
                notaMasBaja = nota;
            }
        }
        
        double promedio = sumaNotas / n;

        System.out.println("\n--- Resumen de Notas ---");
        System.out.println("Promedio general: " + String.format("%.2f", promedio));
        System.out.println("Nota más alta: " + notaMasAlta);
        System.out.println("Nota más baja: " + notaMasBaja);

        entrada.close();

	}

}
