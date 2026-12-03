import java.util.List;

public class ExportadorBancoCentral extends ExportadorFinanciero {
    private String codigoEntidad;
    private String formatoLote;

    public ExportadorBancoCentral(String codigoEntidad, String moneda, String formatoLote) {
        super("Banco Central", moneda);
        this.codigoEntidad = (codigoEntidad == null || codigoEntidad.isBlank()) ? "BC-001" : codigoEntidad.trim();
        this.formatoLote = (formatoLote == null || formatoLote.isBlank()) ? "ISO-20022" : formatoLote.trim();
    }

    @Override
    public void exportarDatos(List<String> registros) {
        System.out.printf("[%s | Entidad: %s | %s] Iniciando exportación de balance...%n",
                getNombreDestino(), this.codigoEntidad, this.formatoLote);
        if (!validarRegistros(registros)) {
            return;
        }

        int enviados = 0;
        for (String registro : registros) {
            if (registro == null || registro.isBlank()) {
                continue;
            }
            enviados++;
            System.out.printf("  [%s] Enviando lote #%d (%s): %s%n",
                    getNombreDestino(), enviados, getMoneda(), registro.trim());
        }
        System.out.printf("  [%s] Progreso completado: %d/%d registro(s) transmitidos.%n",
                getNombreDestino(), enviados, enviados);
    }
}