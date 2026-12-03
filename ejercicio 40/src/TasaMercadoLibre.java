public class TasaMercadoLibre extends ProveedorTasaCambio {
    private double spreadPorcentual;

    public TasaMercadoLibre(double spreadPorcentual) {
        super("Mercado / Referencia Digital");
        this.spreadPorcentual = Math.max(0.0, spreadPorcentual);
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

        double tasaBase;
        if (origen.equals("USD") && destino.equals("ARS")) {
            tasaBase = 1185.00;
        } else if (origen.equals("ARS") && destino.equals("USD")) {
            tasaBase = 1.0 / 1185.00;
        } else if (origen.equals("EUR") && destino.equals("ARS")) {
            tasaBase = 1280.00;
        } else if (origen.equals("ARS") && destino.equals("EUR")) {
            tasaBase = 1.0 / 1280.00;
        } else if (origen.equals("BRL") && destino.equals("ARS")) {
            tasaBase = 202.00;
        } else if (origen.equals("EUR") && destino.equals("USD")) {
            tasaBase = 1.09;
        } else {
            System.out.printf("  [%s] Sin liquidez/cotización para el par %s -> %s.%n",
                    getNombreFuente(), origen, destino);
            return -1.0;
        }

        double tasaAjustada = tasaBase * (1.0 - this.spreadPorcentual);
        System.out.printf("  [%s] Tasa %s -> %s (spread %.2f%%): %.6f%n",
                getNombreFuente(), origen, destino, this.spreadPorcentual * 100.0, tasaAjustada);
        return tasaAjustada;
    }
}