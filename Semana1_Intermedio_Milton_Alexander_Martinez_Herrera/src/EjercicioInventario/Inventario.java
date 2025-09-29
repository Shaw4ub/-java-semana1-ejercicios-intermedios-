package EjercicioInventario;
import java.util.ArrayList;
import java.util.Scanner;

public class Inventario {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
        // Usamos ArrayList para almacenar los productos de forma dinámica
        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        ArrayList<Integer> cantidades = new ArrayList<>();
        
        int opcion;

        do {
            System.out.println("============================");
            System.out.println("  SISTEMA BÁSICO INVENTARIO");
            System.out.println("============================");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos registrados");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            
            // Consumir el salto de línea pendiente
            entrada.nextLine(); 
            
            switch (opcion) {
                case 1:
                    registrarProducto(entrada, nombres, precios, cantidades);
                    break;
                case 2:
                    mostrarProductos(nombres, precios, cantidades);
                    break;
                case 3:
                    calcularValorTotal(precios, cantidades);
                    break;
                case 4:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, intente de nuevo.");
            }
        } while (opcion != 4);

        entrada.close();
    }
    
    // Método para registrar un producto
    public static void registrarProducto(Scanner entrada, ArrayList<String> nombres, ArrayList<Double> precios, ArrayList<Integer> cantidades) {
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = entrada.nextLine();
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = entrada.nextDouble();
        
        System.out.print("Ingrese la cantidad en stock: ");
        int cantidad = entrada.nextInt();
        
        // Agregar los datos a los ArrayList
        nombres.add(nombre);
        precios.add(precio);
        cantidades.add(cantidad);
        
        System.out.println("Producto registrado exitosamente.");
    }
    
    // Método para mostrar todos los productos
    public static void mostrarProductos(ArrayList<String> nombres, ArrayList<Double> precios, ArrayList<Integer> cantidades) {
        if (nombres.isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
            return;
        }
        
        System.out.println("\n--- Productos en Inventario ---");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println("---------------------------------");
            System.out.println("Producto: " + nombres.get(i));
            System.out.println("Precio: $" + precios.get(i));
            System.out.println("Cantidad: " + cantidades.get(i));
        }
        System.out.println("---------------------------------");
    }
    
    // Método para calcular el valor total del inventario
    public static void calcularValorTotal(ArrayList<Double> precios, ArrayList<Integer> cantidades) {
        if (precios.isEmpty()) {
            System.out.println("No hay productos para calcular el valor.");
            return;
        }
        
        double valorTotal = 0;
        for (int i = 0; i < precios.size(); i++) {
            valorTotal += precios.get(i) * cantidades.get(i);
        }
        
        System.out.println("\n--- Valor Total del Inventario ---");
        System.out.printf("El valor total de todos los productos es: $%.2f%n", valorTotal);

	}

}
