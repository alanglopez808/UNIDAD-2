public class TasaBancoCentral extends ProveedorTasaCambio {
    private String paisEmisor;

    public TasaBancoCentral(String paisEmisor) {
        super("Banco Central (" + ((paisEmisor == null || paisEmisor.isBlank()) ? "Oficial" : paisEmisor.trim()) + ")");
        this.paisEmisor = (paisEmisor == null || paisEmisor.isBlank()) ? "Oficial" : paisEmisor.trim();
    }

    @Override
    public double obtenerTasa(String monedaOrigen, String monedaDestino) {
        String origen = normalizarMoneda(monedaOrigen);
        String destino = normalizarMoneda(monedaDestino);
        if (!sonMonedasValidas(origen, destino)) {
            return -1.0;
        }
        if (origen.equals(destino)) {
            return 1.0;
        }

        // Cotizaciones oficiales simuladas (base ARS y USD/EUR/BRL)
        double tasa;
        if (origen.equals("USD") && destino.equals("ARS")) {
            tasa = 1015.50;
        } else if (origen.equals("ARS") && destino.equals("USD")) {
            tasa = 1.0 / 1015.50;
        } else if (origen.equals("EUR") && destino.equals("ARS")) {
            tasa = 1102.00;
        } else if (origen.equals("ARS") && destino.equals("EUR")) {
            tasa = 1.0 / 1102.00;
        } else if (origen.equals("BRL") && destino.equals("ARS")) {
            tasa = 174.25;
        } else if (origen.equals("EUR") && destino.equals("USD")) {
            tasa = 1.085;
        } else {
            System.out.printf("  [%s] Par no cotizado oficialmente: %s -> %s.%n",
                    getNombreFuente(), origen, destino);
            return -1.0;
        }

        System.out.printf("  [%s | %s] Tasa %s -> %s: %.6f%n",
                getNombreFuente(), this.paisEmisor, origen, destino, tasa);
        return tasa;
    }
}