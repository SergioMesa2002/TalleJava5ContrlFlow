import java.util.Scanner;

public class veterinaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar el tipo de animal y su edad
        System.out.print("Ingrese el tipo de animal (perro, gato, ave, otro): ");
        String tipoAnimal = scanner.next().toLowerCase();

        System.out.print("Ingrese la edad de la mascota: ");
        int edad = scanner.nextInt();

        // Variables para determinar el veterinario
        String veterinario = "";
        boolean necesitaVacunacionAdicional = false;

        // Determinar el veterinario según el tipo de animal
        switch (tipoAnimal) {
            case "perro":
                veterinario = "Veterinario especializado en perros";
                if (edad > 5) {
                    necesitaVacunacionAdicional = true;
                }
                break;
            case "gato":
                veterinario = "Veterinario especializado en gatos";
                if (edad > 5) {
                    necesitaVacunacionAdicional = true;
                }
                break;
            case "ave":
                veterinario = "Veterinario especializado en aves";
                break;
            case "otro":
                veterinario = "Veterinario especializado en animales no comunes";
                break;
            default:
                System.out.println("Tipo de animal no válido.");
                return;
        }

        // Mostrar los resultados
        System.out.println("Veterinario asignado: " + veterinario);

        if (tipoAnimal.equals("perro") || tipoAnimal.equals("gato")) {
            if (necesitaVacunacionAdicional) {
                System.out.println("Se recomienda una vacunación adicional.");
            } else {
                System.out.println("No se recomienda vacunación adicional.");
            }
        }

        scanner.close();
    }
}
