public class Main {
    public static void main(String[] args) {
        System.out.println("--- BANCO EL AHORRADOR ---");

        // 1. Creamos una cuenta con $1000 pesos iniciales
        Cuenta miCuenta = new Cuenta(1000);
        System.out.println("Saldo inicial: $" + miCuenta.getSaldo());

        System.out.println("\n--- OPERACIONES ---");

        // 2. Depositamos 500
        miCuenta.depositar(500);
        System.out.println("Saldo actual: $" + miCuenta.getSaldo());

        // 3. Retiramos 200
        miCuenta.retirar(200);
        System.out.println("Saldo actual: $" + miCuenta.getSaldo());

        // 4. Intentamos retirar más de lo que tenemos (Error provocado)
        System.out.println("\n--- PRUEBA DE ERROR ---");
        miCuenta.retirar(5000);

        System.out.println("\nSaldo Final en cuenta: $" + miCuenta.getSaldo());
    }
}
