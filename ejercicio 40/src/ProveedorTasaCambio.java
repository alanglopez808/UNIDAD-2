public abstract class ProveedorTasaCambio {
    private String nombreFuente;

    public ProveedorTasaCambio(String nombreFuente) {
        this.nombreFuente = (nombreFuente == null || nombreFuente.isBlank())
                ? "Proveedor de Divisas"
                : nombreFuente.trim();
    }

    public String getNombreFuente() {
        return nombreFuente;
    }

    protected String normalizarMoneda(String moneda) {
        if (moneda == null || moneda.isBlank()) {
            return "";
        }
        return moneda.trim().toUpperCase();
    }

    protected boolean sonMonedasValidas(String origen, String destino) {
        if (origen.isEmpty() || destino.isEmpty()) {
            System.out.printf("  [%s] Cotización rechazada: código de moneda origen o destino vacío.%n",
                    this.nombreFuente);
            return false;
        }
        return true;
    }

    public abstract double obtenerTasa(String monedaOrigen, String monedaDestino);
}