public class PasarelaDePagos {
    private double limiteMaximo;

    public PasarelaDePagos(double limiteMaximo) {
        this.limiteMaximo = Math.max(0.0, limiteMaximo);
    }

    public boolean procesarPago(double monto, Tarjeta tarjeta) {
        if (tarjeta == null || monto <= 0) {
            return false;
        }
        return monto <= this.limiteMaximo;
    }
}