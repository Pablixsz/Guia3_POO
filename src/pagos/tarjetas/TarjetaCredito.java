package pagos.tarjetas;

import pagos.interfaces.Pagable;

public class TarjetaCredito implements Pagable {
    private String numero;
    private double limite;
    private double deuda;

    public TarjetaCredito(String numero, double limite) {
        this.numero = numero;
        this.limite = limite;
        this.deuda = 0;
    }

    @Override
    public void pagar(double monto) {
        if (deuda + monto <= limite) {
            deuda += monto;
            System.out.println("Pago con Tarjeta " + numero + " por $" + monto + ". Deuda actual: $" + deuda);
        } else {
            System.out.println("Límite de crédito excedido en la Tarjeta " + numero);
        }
    }

    public void mostrarInfo() {
        System.out.println("Tarjeta de Crédito | Número: " + numero + " | Límite: $" + limite + " | Deuda: $" + deuda);
    }
}
