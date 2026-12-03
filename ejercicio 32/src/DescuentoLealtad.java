public class DescuentoLealtad implements PoliticaDescuento {
    private int aniosAntiguedad;
    private double porcentajePorAnio;
    private double topeMaximo;

    public DescuentoLealtad(int aniosAntiguedad, double porcentajePorAnio, double topeMaximo) {
        this.aniosAntiguedad = Math.max(0, aniosAntiguedad);
        this.porcentajePorAnio = Math.max(0.0, porcentajePorAnio);
        this.topeMaximo = Math.max(0.0, topeMaximo);
    }

    @Override
    public String getNombrePolitica() {
        return "Descuento por Lealtad (" + this.aniosAntiguedad + " años)";
    }

    @Override
    public double calcularDescuento(double montoOriginal) {
        if (montoOriginal <= 0.0) {
            return 0.0;
        }
        double porcentajeTotal = Math.min(0.35, this.aniosAntiguedad * this.porcentajePorAnio);
        double descuento = montoOriginal * porcentajeTotal;
        if (this.topeMaximo > 0.0) {
            descuento = Math.min(descuento, this.topeMaximo);
        }
        return Math.min(descuento, montoOriginal);
    }
}