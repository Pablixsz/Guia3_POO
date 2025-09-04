package pagos.cuentas;

public class CuentaAhorros extends Cuenta {
    private double tasaInteres;

    public CuentaAhorros(String titular, double saldo, double tasaInteres) {
        super(titular, saldo);
        this.tasaInteres = tasaInteres;
    }

    @Override
    public void pagar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println(titular + " pagó $" + monto + " desde Cuenta de Ahorros. Saldo: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente en Cuenta de Ahorros de " + titular);
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cuenta de Ahorros | Titular: " + titular + " | Saldo: $" + saldo + " | Interés: " + tasaInteres + "%");
    }
}
