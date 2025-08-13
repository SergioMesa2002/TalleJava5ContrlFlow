import java.util.Scanner;

public class ControlParqueadero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar el tipo de vehículo
        System.out.print("Ingrese el tipo de vehículo (auto, moto, bicicleta): ");
        String tipoVehiculo = scanner.next().toLowerCase();

        System.out.print("Ingrese la hora de llegada (formato 24 horas): ");
        int horaLlegada = scanner.nextInt();

        double costoBase = 0;

        switch (tipoVehiculo) {
            case "auto":
                costoBase = 2000;  // Costo base para auto
                break;
            case "moto":
                costoBase = 1500;  // Costo base para moto
                break;
            case "bicicleta":
                costoBase = 500;   // Costo base para bicicleta
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                return;
        }

        double costoTotal = costoBase;
        if (horaLlegada >= 20) {  // Si llega después de las 8 pm
            costoTotal += costoBase * 0.20;  // Aplicar recargo del 20%
        }

        System.out.println("El costo total del parqueo es: $" + costoTotal);

        scanner.close();
    }
}
