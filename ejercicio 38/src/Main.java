import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<GeneradorGrafico> tablero = List.of(
                new GraficoBarras("Ventas por Sucursal", List.of(42.0, 68.5, 31.0, 85.0), "k$"),
                new GraficoCircular("Distribución de Tráfico Web", List.of(540.0, 280.0, 180.0)),
                new GraficoLineal("Latencia Promedio del API", List.of(120.0, 105.0, 132.0, 94.0, 88.0), "Día"),
                new GraficoBarras("Incidentes Sin Datos", List.of(), "casos")
        );

        System.out.println("=== Dashboard Corporativo de Estadísticas ===");
        for (GeneradorGrafico grafico : tablero) {
            System.out.println("--------------------------------------------------");
            grafico.renderizarGrafico();
        }
    }
}