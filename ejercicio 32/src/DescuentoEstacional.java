public class DescuentoEstacional implements PoliticaDescuento {
    private String campania;
    private double porcentajeDescuento;
    private double topeDescuento;

    public DescuentoEstacional(String campania, double porcentajeDescuento, double topeDescuento) {
        this.campania = (campania == null || campania.isBlank()) ? "Temporada" : campania.trim();
        this.porcentajeDescuento = Math.max(0.0, Math.min(0.80, porcentajeDescuento));
        this.topeDescuento = Math.max(0.0, topeDescuento);
    }

    @Override
    public String getNombrePolitica() {
        return "Descuento Estacional (" + this.campania + ")";
    }

    @Override
    public double calcularDescuento(double montoOriginal) {
        if (montoOriginal <= 0.0) {
            return 0.0;
        }
        double descuento = montoOriginal * this.porcentajeDescuento;
        if (this.topeDescuento > 0.0) {
            descuento = Math.min(descuento, this.topeDescuento);
        }
        return Math.min(descuento, montoOriginal);
    }
}