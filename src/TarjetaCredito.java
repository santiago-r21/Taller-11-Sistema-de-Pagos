public class TarjetaCredito extends MetodoPago {

    public TarjetaCredito(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {
        if (saldoDisponible >= monto) {
            saldoDisponible -= monto;
            System.out.println("Pago con Tarjeta de Crédito por $" + monto + " realizado.");
        } else {
            System.out.println("ERROR: El saldo es  insuficiente para pagar $" + monto);
        }
    }
}
