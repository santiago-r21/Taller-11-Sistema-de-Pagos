public class Main {
    public static void main(String[] args) {
        MetodoPago tarjeta = new TarjetaCredito(1250500);
        MetodoPago paypal = new PayPal(500000);
        MetodoPago transferencia = new TransferenciaBancaria(125670);
        System.out.println("\n=== PRUEBAS DE PAGO ===");
        // TARJETA
        tarjeta.realizarPago(200000);
        System.out.println("Saldo Tarjeta: " + tarjeta.getSaldoDisponible());
        tarjeta.reembolsarPago(60000);
        System.out.println("Saldo Tarjeta: " + tarjeta.getSaldoDisponible());
        System.out.println("--------------------------");
        // PAYPAL
        paypal.realizarPago(100000);
        System.out.println("Saldo PayPal: " + paypal.getSaldoDisponible());
        paypal.reembolsarPago(25000);
        System.out.println("Saldo PayPal: " + paypal.getSaldoDisponible());
        System.out.println("--------------------------");
        // TRANSFERENCIA
        transferencia.realizarPago(300000);
        System.out.println("Saldo Transferencia: " + transferencia.getSaldoDisponible());
        transferencia.reembolsarPago(100500);
        System.out.println("Saldo Transferencia: " + transferencia.getSaldoDisponible());
    }
}
