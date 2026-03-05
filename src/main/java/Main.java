import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.println("--- BANCO EL AHORRADOR ---");
        System.out.print("¿Con cuánto dinero desea abrir su cuenta?: $");
        double inicial = lector.nextDouble();

        // Creamos la cuenta con el valor ingresado
        Cuenta miCuenta = new Cuenta(inicial);
        System.out.println("La cuenta fue creada con el monto $" + miCuenta.getSaldo());

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = lector.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el monto a depositar: $");
                    double deposito = lector.nextDouble();
                    miCuenta.depositar(deposito);
                    break;
                case 2:
                    System.out.print("Ingrese el monto a retirar: $");
                    double retiro = lector.nextDouble();
                    miCuenta.retirar(retiro);
                    break;
                case 3:
                    System.out.println("Su saldo actual es: $" + miCuenta.getSaldo());
                    break;
                case 4:
                    System.out.println("Gracias por usar Banco El Ahorrador. ¡Adiós!");
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        } while (opcion != 4);

        lector.close();
    }
}
