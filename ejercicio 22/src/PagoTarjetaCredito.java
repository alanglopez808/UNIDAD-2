public class PagoTarjetaCredito implements ProcesadorPago {
    private String ultimosDigitos;
    private double limiteDisponible;
    private int cuotas;

    public PagoTarjetaCredito(String ultimosDigitos, double limiteDisponible, int cuotas) {
        this.ultimosDigitos = (ultimosDigitos == null || ultimosDigitos.isBlank()) ? "0000" : ultimosDigitos.trim();
        this.limiteDisponible = Math.max(0.0, limiteDisponible);
        this.cuotas = Math.max(1, cuotas);
    }

    @Override
    public String getNombreProveedor() {
        return "Tarjeta de Crédito (**** " + this.ultimosDigitos + ")";
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("  [Tarjeta] Monto inválido ($" + monto + ").");
            return false;
        }
        if (monto > this.limiteDisponible) {
            System.out.printf("  [Tarjeta **** %s] Rechazado: monto $%.2f supera el límite disponible ($%.2f).%n",
                    this.ultimosDigitos, monto, this.limiteDisponible);
            return false;
        }
        this.limiteDisponible -= monto;
        double valorCuota = monto / this.cuotas;
        System.out.printf("  [Tarjeta **** %s] Aprobado en %d cuota(s) de $%.2f | Límite restante: $%.2f%n",
                this.ultimosDigitos, this.cuotas, valorCuota, this.limiteDisponible);
        return true;
    }
}