public class DescuentoVolumen implements PoliticaDescuento {
    private double montoMinimo;
    private double porcentajeRebaja;
    private double topeRebaja;

    public DescuentoVolumen(double montoMinimo, double porcentajeRebaja, double topeRebaja) {
        this.montoMinimo = Math.max(0.0, montoMinimo);
        this.porcentajeRebaja = Math.max(0.0, Math.min(0.60, porcentajeRebaja));
        this.topeRebaja = Math.max(0.0, topeRebaja);
    }

    @Override
    public String getNombrePolitica() {
        return String.format("Descuento por Volumen (mín. $%.2f)", this.montoMinimo);
    }

    @Override
    public double calcularDescuento(double montoOriginal) {
        if (montoOriginal <= 0.0 || montoOriginal < this.montoMinimo) {
            return 0.0;
        }
        double descuento = montoOriginal * this.porcentajeRebaja;
        if (this.topeRebaja > 0.0) {
            descuento = Math.min(descuento, this.topeRebaja);
        }
        return Math.min(descuento, montoOriginal);
    }
}