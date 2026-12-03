public class CalculadoraPrecios {
    private String canalFacturacion;
    private PoliticaDescuento politicaActiva;

    public CalculadoraPrecios(String canalFacturacion, PoliticaDescuento politicaActiva) {
        this.canalFacturacion = (canalFacturacion == null || canalFacturacion.isBlank())
                ? "Facturación Web"
                : canalFacturacion.trim();
        this.politicaActiva = politicaActiva;
    }

    public void setPoliticaActiva(PoliticaDescuento nuevaPolitica) {
        this.politicaActiva = nuevaPolitica;
    }

    public double calcularTotalFinal(double montoBase) {
        double baseLimpia = Math.max(0.0, montoBase);
        double ahorro = (this.politicaActiva != null) ? this.politicaActiva.calcularDescuento(baseLimpia) : 0.0;
        ahorro = Math.max(0.0, Math.min(ahorro, baseLimpia));
        return baseLimpia - ahorro;
    }

    public void mostrarDesglose(double montoBase) {
        double baseLimpia = Math.max(0.0, montoBase);
        String nombrePol = (this.politicaActiva != null) ? this.politicaActiva.getNombrePolitica() : "Sin política";
        double ahorro = (this.politicaActiva != null) ? this.politicaActiva.calcularDescuento(baseLimpia) : 0.0;
        ahorro = Math.max(0.0, Math.min(ahorro, baseLimpia));
        double finalAPagar = baseLimpia - ahorro;

        System.out.printf("  [%s] %s%n", this.canalFacturacion, nombrePol);
        System.out.printf("    Monto original: $%.2f | Ahorro: -$%.2f | Total a pagar: $%.2f%n",
                baseLimpia, ahorro, finalAPagar);
    }
}