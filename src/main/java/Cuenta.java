public class Cuenta {
    // 1. ATRIBUTO (Encapsulamiento: private para proteger el dinero)
    private double saldo;

    // 2. CONSTRUCTORES
    // Opción A: Abrir cuenta en ceros
    public Cuenta() {
        this.saldo = 0;
    }

    // Opción B: Abrir cuenta con dinero inicial
    public Cuenta(double saldoInicial) {
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            System.out.println("Error: No se puede iniciar con saldo negativo.");
            this.saldo = 0;
        }
    }

    // 3. MÉTODOS (Las acciones del banco)

    // Depositar dinero
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo = this.saldo + monto;
            System.out.println("Depositaste: $" + monto);
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    // Retirar dinero
    public void retirar(double monto) {
        // Validamos que el monto sea positivo Y que tenga saldo suficiente
        if (monto > 0 && this.saldo >= monto) {
            this.saldo = this.saldo - monto;
            System.out.println("Retiraste: $" + monto);
        } else {
            System.out.println("Error: Fondos insuficientes o monto inválido.");
        }
    }

    // Consultar saldo (Get)
    public double getSaldo() {
        return this.saldo;
    }
}