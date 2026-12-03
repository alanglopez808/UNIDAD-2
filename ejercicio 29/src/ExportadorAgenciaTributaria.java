import java.util.List;

public class ExportadorAgenciaTributaria extends ExportadorFinanciero {
    private String cuitDeclarante;
    private String periodoFiscal;

    public ExportadorAgenciaTributaria(String cuitDeclarante, String moneda, String periodoFiscal) {
        super("Agencia Tributaria", moneda);
        this.cuitDeclarante = (cuitDeclarante == null || cuitDeclarante.isBlank())
                ? "20-00000000-0"
                : cuitDeclarante.trim();
        this.periodoFiscal = (periodoFiscal == null || periodoFiscal.isBlank()) ? "2026-12" : periodoFiscal.trim();
    }

    @Override
    public void exportarDatos(List<String> registros) {
        System.out.printf("[%s | CUIT: %s | Período: %s] Preparando declaración...%n",
                getNombreDestino(), this.cuitDeclarante, this.periodoFiscal);
        if (!validarRegistros(registros)) {
            return;
        }

        int procesados = 0;
        for (String registro : registros) {
            if (registro == null || registro.isBlank()) {
                continue;
            }
            procesados++;
            System.out.printf("  [%s] Declarando ítem %d (%s): %s%n",
                    getNombreDestino(), procesados, getMoneda(), registro.trim());
        }
        System.out.printf("  [%s] Transferencia finalizada: %d registro(s) declarados.%n",
                getNombreDestino(), procesados);
    }
}