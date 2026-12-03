import java.util.ArrayList;
import java.util.List;

public class GestorAlertas {
    private String nombreCentro;
    private List<CanalNotificacion> canales;

    public GestorAlertas(String nombreCentro) {
        this.nombreCentro = (nombreCentro == null || nombreCentro.isBlank())
                ? "Centro de Alertas"
                : nombreCentro.trim();
        this.canales = new ArrayList<>();
    }

    public void agregarCanal(CanalNotificacion canal) {
        if (canal == null) {
            System.out.println("[" + this.nombreCentro + "] Aviso: se intentó agregar un canal nulo.");
            return;
        }
        this.canales.add(canal);
        System.out.println("[" + this.nombreCentro + "] Canal registrado -> " + canal.getTipoCanal());
    }

    public void difundirMasiva(String destinatario, String mensaje) {
        System.out.printf("[%s] Difusión MASIVA para \"%s\"...%n", this.nombreCentro, destinatario);
        if (this.canales.isEmpty()) {
            System.out.println("  No hay canales registrados.");
            return;
        }
        int exitosos = 0;
        for (CanalNotificacion canal : this.canales) {
            if (canal.enviar(destinatario, mensaje)) {
                exitosos++;
            }
        }
        System.out.printf("  Reporte masivo: %d/%d envíos exitosos.%n", exitosos, this.canales.size());
    }

    public void difundirSelectiva(String tipoCanalObjetivo, String destinatario, String mensaje) {
        System.out.printf("[%s] Difusión SELECTIVA [%s] para \"%s\"...%n",
                this.nombreCentro, tipoCanalObjetivo, destinatario);
        int coincidencias = 0;
        int exitosos = 0;
        for (CanalNotificacion canal : this.canales) {
            if (canal.getTipoCanal().equalsIgnoreCase(tipoCanalObjetivo)) {
                coincidencias++;
                if (canal.enviar(destinatario, mensaje)) {
                    exitosos++;
                }
            }
        }
        if (coincidencias == 0) {
            System.out.println("  No se encontraron canales del tipo \"" + tipoCanalObjetivo + "\".");
            return;
        }
        System.out.printf("  Reporte selectivo (%s): %d/%d envíos exitosos.%n",
                tipoCanalObjetivo.toUpperCase(), exitosos, coincidencias);
    }
}