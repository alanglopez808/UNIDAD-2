import java.util.List;

public class GraficoLineal extends GeneradorGrafico {
    private String ejeXEtiqueta;

    public GraficoLineal(String titulo, List<Double> datos, String ejeXEtiqueta) {
        super(titulo, datos);
        this.ejeXEtiqueta = (ejeXEtiqueta == null || ejeXEtiqueta.isBlank()) ? "Período" : ejeXEtiqueta.trim();
    }

    @Override
    public void renderizarGrafico() {
        if (!tieneDatosValidos()) {
            return;
        }
        System.out.printf("  [Gráfico de Líneas] \"%s\" (Eje X: %s)%n", getTitulo(), this.ejeXEtiqueta);
        StringBuilder serie = new StringBuilder("    ");
        for (int i = 0; i < this.datos.size(); i++) {
            double actual = this.datos.get(i);
            String tendencia = "";
            if (i > 0) {
                double anterior = this.datos.get(i - 1);
                if (actual > anterior) {
                    tendencia = " ↗";
                } else if (actual < anterior) {
                    tendencia = " ↘";
                } else {
                    tendencia = " →";
                }
            }
            serie.append(String.format("(%s %d: %.1f)%s", this.ejeXEtiqueta, i + 1, actual, tendencia));
            if (i < this.datos.size() - 1) {
                serie.append(" ── ");
            }
        }
        System.out.println(serie);
    }
}