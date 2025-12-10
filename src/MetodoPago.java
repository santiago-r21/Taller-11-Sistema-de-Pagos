 public abstract class MetodoPago implements Pago {

        protected double saldoDisponible;

        public MetodoPago(double saldoDisponible) {
            this.saldoDisponible = saldoDisponible;
        }

        @Override
        public void reembolsarPago(double monto) {
            saldoDisponible += monto;
            System.out.println("Reembolso realizado. Nuevo saldo: " + saldoDisponible);
        }

        @Override
        public abstract void realizarPago(double monto);

        public double getSaldoDisponible() {
            return saldoDisponible;
        }
    }

