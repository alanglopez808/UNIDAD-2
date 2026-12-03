import java.util.ArrayList;
import java.util.List;

public class CentralMonitoreo {
    private String nombreCentral;
    private List<Alerta> incidentesActivos;

    public CentralMonitoreo(String nombreCentral) {
        this.nombreCentral = (nombreCentral == null || nombreCentral.isBlank())
                ? "Central de Monitoreo"
                : nombreCentral.trim();
        this.incidentesActivos = new ArrayList<>();
    }

    public void procesarAlerta(Alerta alerta) {
        if (alerta == null) {
            System.out.println("[" + this.nombreCentral + "] Alerta nula ignorada.");
            return;
        }
        this.incidentesActivos.add(alerta);
        System.out.println("[" + this.nombreCentral + "] Incidente registrado -> " + alerta);
        System.out.println("[" + this.nombreCentral + "] Protocolo activado para " + alerta.getIdZona() + ".");
    }

    public void mostrarReporteAlertas() {
        System.out.println("=== Reporte de Incidentes Activos - " + this.nombreCentral + " ===");
        if (this.incidentesActivos.isEmpty()) {
            System.out.println("(No hay incidentes activos registrados)");
            return;
        }
        for (int i = 0; i < this.incidentesActivos.size(); i++) {
            System.out.println((i + 1) + ". " + this.incidentesActivos.get(i));
        }
        System.out.println("=== Total de alertas activas: " + this.incidentesActivos.size() + " ===");
    }
}