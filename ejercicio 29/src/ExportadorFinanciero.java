import java.util.List;

public abstract class ExportadorFinanciero {
    private String nombreDestino;
    private String moneda;

    public ExportadorFinanciero(String nombreDestino, String moneda) {
        this.nombreDestino = (nombreDestino == null || nombreDestino.isBlank())
                ? "Destino Financiero"
                : nombreDestino.trim();
        this.moneda = (moneda == null || moneda.isBlank()) ? "ARS" : moneda.trim().toUpperCase();
    }

    public String getNombreDestino() {
        return nombreDestino;
    }

    public String getMoneda() {
        return moneda;
    }

    protected boolean validarRegistros(List<String> registros) {
        if (registros == null || registros.isEmpty()) {
            System.out.printf("  [%s] Transferencia cancelada: la lista de registros financieros está vacía.%n",
                    this.nombreDestino);
            return false;
        }
        long validos = registros.stream().filter(r -> r != null && !r.isBlank()).count();
        if (validos == 0) {
            System.out.printf("  [%s] Transferencia cancelada: no hay registros válidos para exportar.%n",
                    this.nombreDestino);
            return false;
        }
        System.out.printf("  [%s] Validación OK: %d registro(s) listos en %s.%n",
                this.nombreDestino, validos, this.moneda);
        return true;
    }

    public abstract void exportarDatos(List<String> registros);
}