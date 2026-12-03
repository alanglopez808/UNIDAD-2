import java.util.ArrayList;
import java.util.List;

public class GestorAuditoria {
    private String nombreServicio;
    private List<DestinoLog> destinos;

    public GestorAuditoria(String nombreServicio) {
        this.nombreServicio = (nombreServicio == null || nombreServicio.isBlank())
                ? "Auditoría Central"
                : nombreServicio.trim();
        this.destinos = new ArrayList<>();
    }

    public void agregarDestino(DestinoLog destino) {
        if (destino == null) {
            System.out.println("[" + this.nombreServicio + "] Aviso: destino de log nulo ignorado.");
            return;
        }
        this.destinos.add(destino);
        System.out.println("[" + this.nombreServicio + "] Destino registrado -> " + destino.getNombreDestino());
    }

    public void registrarEvento(String nivel, String mensaje) {
        String nivelLimpio = (nivel == null || nivel.isBlank()) ? "INFO" : nivel.trim().toUpperCase();
        System.out.printf("[%s] Difundiendo evento [%s]: \"%s\"%n",
                this.nombreServicio, nivelLimpio, mensaje);

        if (this.destinos.isEmpty()) {
            System.out.println("  No hay destinos de log configurados.");
            return;
        }

        int exitosos = 0;
        for (DestinoLog destino : this.destinos) {
            boolean ok = destino.guardarRegistro(nivelLimpio, mensaje);
            if (ok) {
                exitosos++;
            }
        }
        System.out.printf("  Reporte de auditoría [%s]: %d/%d destino(s) persistieron el registro.%n",
                nivelLimpio, exitosos, this.destinos.size());
    }
}