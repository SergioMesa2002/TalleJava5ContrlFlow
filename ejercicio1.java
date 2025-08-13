import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el total de la compra: ");
        double totalCompra = scanner.nextDouble();

        System.out.print("Ingrese la cantidad de productos comprados: ");
        int cantidadProductos = scanner.nextInt();

        System.out.print("¿El cliente tiene membresía? (sí/no): ");
        String tieneMembresia = scanner.next().toLowerCase();

        // Validar que los datos sean positivos
        if (totalCompra <= 0 || cantidadProductos <= 0) {
            System.out.println("Por favor ingrese valores válidos.");
        } else {
            double descuento = 0;

            if (tieneMembresia.equals("sí") || tieneMembresia.equals("si")) {
                descuento += 0.10;
            }

            if (cantidadProductos > 10) {
                descuento += 0.05;
            }

            double totalFinal = totalCompra - (totalCompra * descuento);

            // Mostrar el total final
            System.out.println("Total original: $" + String.format("%.2f", totalCompra));
            System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
            System.out.println("Total a pagar: $" + String.format("%.2f", totalFinal));
        }

        scanner.close();
    }
}
