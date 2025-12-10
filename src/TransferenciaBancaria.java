public class TransferenciaBancaria extends MetodoPago {

    public TransferenciaBancaria(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {

        double comision = 5.0;
        double totalPagar = monto + comision;

        if (saldoDisponible >= totalPagar) {
            saldoDisponible -= totalPagar;

            System.out.println("Pago hecho por Transferencia Bancaria.");
            System.out.println("Monto: " + monto);
            System.out.println("Comisión: $" + comision);
            System.out.println("Total descontado: $" + totalPagar);
            System.out.println("Saldo restante: " + saldoDisponible);

        } else {
            System.out.println("Saldo insuficiente para realizar la transferencia.");
        }
    }
}
