import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica {
    private String nombreEstacion;
    private List<Sensor> sensores;

    public EstacionMeteorologica(String nombreEstacion) {
        this.nombreEstacion = (nombreEstacion == null || nombreEstacion.isBlank())
                ? "Estación Central"
                : nombreEstacion.trim();
        this.sensores = new ArrayList<>();
    }

    public void agregarSensor(Sensor sensor) {
        if (sensor != null) {
            this.sensores.add(sensor);
        }
    }

    public void generarReporteClimatico() {
        System.out.println("=== Reporte Climático - " + this.nombreEstacion + " ===");
        if (this.sensores.isEmpty()) {
            System.out.println("No hay sensores registrados en la estación.");
            return;
        }

        for (Sensor s : this.sensores) {
            double lectura = s.obtenerLectura();
            System.out.println("[" + s.getId() + "] Tipo: " + s.getTipo()
                    + " -> Lectura: " + lectura + (s.getUnidad().isEmpty() ? "" : " " + s.getUnidad()));
        }

        System.out.println("=== Fin del reporte (" + this.sensores.size() + " sensores consultados) ===");
    }
}