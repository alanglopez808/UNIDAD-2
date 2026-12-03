import java.util.List;

public class GraficoCircular extends GeneradorGrafico {
    public GraficoCircular(String titulo, List<Double> datos) {
        super(titulo, datos);
    }

    @Override
    public void renderizarGrafico() {
        if (!tieneDatosValidos()) {
            return;
        }
        double totalPositivo = 0.0;
        for (double v : this.datos) {
            if (v > 0.0) {
                totalPositivo += v;
            }
        }
        if (totalPositivo <= 0.0) {
            System.out.printf("  [%s] No se puede calcular proporción circular con valores <= 0.%n", getTitulo());
            return;
        }

        System.out.printf("  [Gráfico Circular / Pie] \"%s\" (Total base: %.2f)%n", getTitulo(), totalPositivo);
        for (int i = 0; i < this.datos.size(); i++) {
            double valor = Math.max(0.0, this.datos.get(i));
            double porcentaje = (valor / totalPositivo) * 100.0;
            double grados = (valor / totalPositivo) * 360.0;
            System.out.printf("    Sector %02d: %6.2f%% (%6.1f°) -> valor %.2f%n", i + 1, porcentaje, grados, valor);
        }
    }
}