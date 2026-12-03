import java.util.ArrayList;
import java.util.List;

public class CentroLogistico {
    private String nombreCentro;
    private List<CamionDeReparto> camiones;

    public CentroLogistico(String nombreCentro) {
        this.nombreCentro = (nombreCentro == null || nombreCentro.isBlank())
                ? "Centro Logístico"
                : nombreCentro.trim();
        this.camiones = new ArrayList<>();
    }

    public void registrarCamion(CamionDeReparto camion) {
        if (camion != null) {
            this.camiones.add(camion);
        }
    }

    public void difundirOrdenRuta(String nuevoEstado) {
        System.out.println("[" + this.nombreCentro + "] Difundiendo orden masiva -> Estado: \""
                + nuevoEstado + "\" a camiones en circulación...");
        int camionesNotificados = 0;
        int paquetesActualizados = 0;

        for (CamionDeReparto camion : this.camiones) {
            if (!camion.isEnCirculacion()) {
                System.out.println("[Centro] Camión " + camion.getPatente()
                        + " fuera de circulación: orden omitida.");
                continue;
            }
            camionesNotificados++;
            System.out.println("[Centro] Orden recibida por camión " + camion.getPatente()
                    + " (" + camion.getZonaRuta() + "):");
            paquetesActualizados += camion.actualizarTodosLosPaquetes(nuevoEstado);
        }

        System.out.println("[" + this.nombreCentro + "] Difusión finalizada: "
                + camionesNotificados + " camiones en ruta, "
                + paquetesActualizados + " paquetes actualizados.");
    }

    public void mostrarEstadoGeneral() {
        System.out.println("=== Estado General - " + this.nombreCentro + " ===");
        for (CamionDeReparto camion : this.camiones) {
            camion.mostrarCarga();
        }
    }
}