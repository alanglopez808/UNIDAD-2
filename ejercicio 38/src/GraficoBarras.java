import java.util.List;

public class GraficoBarras extends GeneradorGrafico {
    private String unidad;

    public GraficoBarras(String titulo, List<Double> datos, String unidad) {
        super(titulo, datos);
        this.unidad = (unidad == null || unidad.isBlank()) ? "u" : unidad.trim();
    }

    @Override
    public void renderizarGrafico() {
        if (!tieneDatosValidos()) {
            return;
        }
        double max = Double.NEGATIVE_INFINITY;
        for (double v : this.datos) {
            if (v > max) {
                max = v;
            }
        }
        double escalaMax = (max <= 0.0) ? 1.0 : max;

        System.out.printf("  [Gráfico de Barras] \"%s\"%n", getTitulo());
        for (int i = 0; i < this.datos.size(); i++) {
            double valor = this.datos.get(i);
            int largoBarra = (valor <= 0.0) ? 0 : (int) Math.max(1, Math.round((valor / escalaMax) * 20));
            String barra = "█".repeat(largoBarra);
            System.out.printf("    Item %02d | %-20s | %.2f %s%n", i + 1, barra, valor, this.unidad);
        }
    }
}