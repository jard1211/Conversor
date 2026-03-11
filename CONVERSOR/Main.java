import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Conversor conversor = new Conversor();
        int opcion;

        do {

            System.out.println("\n=== CONVERSOR DE MONEDAS ===");
            System.out.println("1. Convertir moneda");
            System.out.println("2. Mostrar tasa de cambio");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {

                System.out.print("Moneda origen (USD, EUR, PEN): ");
                String origen = scanner.nextLine().toUpperCase();

                System.out.print("Moneda destino: ");
                String destino = scanner.nextLine().toUpperCase();

                System.out.print("Cantidad: ");
                double cantidad = scanner.nextDouble();

                double resultado = conversor.convertir(origen, destino, cantidad);

                System.out.println("\nResultado:");
                System.out.println(cantidad + " " + origen + " = " + resultado + " " + destino);

            }

            if (opcion == 2) {

                System.out.print("Moneda origen: ");
                String origen = scanner.nextLine().toUpperCase();

                System.out.print("Moneda destino: ");
                String destino = scanner.nextLine().toUpperCase();

                double tasa = conversor.obtenerTasa(origen, destino);

                System.out.println("\nTasa de cambio:");
                System.out.println("1 " + origen + " = " + tasa + " " + destino);

            }

        } while (opcion != 3);

        System.out.println("Programa finalizado.");

        scanner.close();
    }
}