package pagos.cuentas;

import pagos.interfaces.Pagable;

public abstract class Cuenta implements Pagable {
    protected String titular;
    protected double saldo;

    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println(titular + " depositó $" + monto + " | Saldo actual: $" + saldo);
    }

    public abstract void mostrarInfo();
}

