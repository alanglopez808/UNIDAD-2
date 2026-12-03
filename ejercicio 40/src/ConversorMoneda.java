public class ConversorMoneda {
    private ProveedorTasaCambio proveedor;
    private double monto;

    public ConversorMoneda(ProveedorTasaCambio proveedor, double monto) {
        this.proveedor = proveedor;
        this.monto = monto;
    }

    public void setProveedor(ProveedorTasaCambio proveedor) {
        this.proveedor = proveedor;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public double convertir(String monedaOrigen, String monedaDestino) {
        if (this.proveedor == null) {
            System.out.println("  [ConversorMoneda] Error: no hay un ProveedorTasaCambio configurado.");
            return -1.0;
        }
        if (this.monto < 0.0) {
            System.out.printf("  [ConversorMoneda] Error: el monto (%.2f) no puede ser negativo.%n", this.monto);
            return -1.0;
        }

        double tasa = this.proveedor.obtenerTasa(monedaOrigen, monedaDestino);
        if (tasa < 0.0) {
            return -1.0;
        }

        double resultado = this.monto * tasa;
        String origenLimpio = (monedaOrigen == null) ? "" : monedaOrigen.trim().toUpperCase();
        String destinoLimpio = (monedaDestino == null) ? "" : monedaDestino.trim().toUpperCase();
        System.out.printf("  [Conversión] %.2f %s => %.2f %s (Fuente: %s)%n",
                this.monto, origenLimpio, resultado, destinoLimpio, this.proveedor.getNombreFuente());
        return resultado;
    }
}