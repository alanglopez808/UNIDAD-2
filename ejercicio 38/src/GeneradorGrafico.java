import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class GeneradorGrafico {
    private String titulo;
    protected final List<Double> datos;

    public GeneradorGrafico(String titulo, List<Double> datos) {
        this.titulo = (titulo == null || titulo.isBlank()) ? "Gráfico Estadístico" : titulo.trim();
        this.datos = new ArrayList<>();
        if (datos != null) {
            for (Double valor : datos) {
                if (valor != null && !Double.isNaN(valor) && !Double.isInfinite(valor)) {
                    this.datos.add(valor);
                }
            }
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public List<Double> getDatos() {
        return Collections.unmodifiableList(datos);
    }

    protected boolean tieneDatosValidos() {
        if (this.datos == null || this.datos.isEmpty()) {
            System.out.printf("  [%s] Renderizado cancelado: la lista de datos está vacía.%n", this.titulo);
            return false;
        }
        return true;
    }

    public abstract void renderizarGrafico();
}