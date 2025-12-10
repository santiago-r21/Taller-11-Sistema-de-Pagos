public class PayPal extends MetodoPago {

    public PayPal(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {

        double comision = monto * 0.02;
        double totalPagar = monto + comision;

        if (saldoDisponible >= totalPagar) {
            saldoDisponible -= totalPagar;
            System.out.println("Pago realizado con PayPal.");
            System.out.println("Monto: " + monto);
            System.out.println("Comisión (2%): " + comision);
            System.out.println("Total descontado: " + totalPagar);
            System.out.println("Saldo restante: " + saldoDisponible);
        } else {
            System.out.println("Saldo insuficiente para realizar el pago con PayPal.");
        }
    }
}

