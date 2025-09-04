import pagos.interfaces.Pagable;
import pagos.cuentas.*;
import pagos.tarjetas.*;
import java.util.*;

public class MainPagos {
    public static void main(String[] args) {
        List<Pagable> metodosPago = new ArrayList<>();

        CuentaAhorros ahorros = new CuentaAhorros("Ana", 1000, 1.5);
        CuentaCorriente corriente = new CuentaCorriente("Luis", 500, 300);
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678", 2000);

        metodosPago.add(ahorros);
        metodosPago.add(corriente);
        metodosPago.add(tarjeta);

        System.out.println("=== Procesando pagos ===");
        for (Pagable metodo : metodosPago) {
            metodo.pagar(400);
        }

        System.out.println("\n=== Información de métodos de pago ===");
        ahorros.mostrarInfo();
        corriente.mostrarInfo();
        tarjeta.mostrarInfo();
    }
}

