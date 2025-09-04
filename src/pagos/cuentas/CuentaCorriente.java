package pagos.cuentas;

public class CuentaCorriente extends Cuenta {
    private double sobregiro;

    public CuentaCorriente(String titular, double saldo, double sobregiro) {
        super(titular, saldo);
        this.sobregiro = sobregiro;
    }

    @Override
    public void pagar(double monto) {
        if (saldo + sobregiro >= monto) {
            saldo -= monto;
            System.out.println(titular + " pagó $" + monto + " desde Cuenta Corriente. Saldo: $" + saldo);
        } else {
            System.out.println("Límite de sobregiro excedido en la Cuenta Corriente de " + titular);
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cuenta Corriente | Titular: " + titular + " | Saldo: $" + saldo + " | Sobregiro: $" + sobregiro);
    }
}
