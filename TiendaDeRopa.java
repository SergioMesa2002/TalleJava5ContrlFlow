import java.util.Scanner;

public class TiendaDeRopa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar el tipo de prenda
        System.out.print("Ingrese el tipo de prenda (camisa, pantalón, chaqueta): ");
        String tipoPrenda = scanner.next().toLowerCase();

        // Solicitar la cantidad de prendas
        System.out.print("Ingrese la cantidad de prendas: ");
        int cantidadPrendas = scanner.nextInt();

        // Variables para el precio de las prendas
        double precioUnitario = 0;

        // Determinar el precio según el tipo de prenda
        switch (tipoPrenda) {
            case "camisa":
                precioUnitario = 20000;  // Precio de una camisa
                break;
            case "pantalón":
                precioUnitario = 30000;  // Precio de un pantalón
                break;
            case "chaqueta":
                precioUnitario = 50000;  // Precio de una chaqueta
                break;
            default:
                System.out.println("Tipo de prenda no válido.");
                return;
        }

        // Calcular el total sin descuento
        double totalSinDescuento = precioUnitario * cantidadPrendas;

        // Aplicar descuento del 15% si se compran más de 5 prendas
        double totalPagar = totalSinDescuento;
        if (cantidadPrendas > 5) {
            totalPagar = totalSinDescuento - (totalSinDescuento * 0.15);  // Descuento del 15%
        }

        // Mostrar el total a pagar
        System.out.println("El total a pagar es: $" + String.format("%.2f", totalPagar));

        scanner.close();
    }
}
