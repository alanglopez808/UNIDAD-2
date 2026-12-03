import java.util.ArrayList;
import java.util.List;

public class RedSocial {
    private String nombrePlataforma;
    private List<String> solicitudesPendientes;

    public RedSocial(String nombrePlataforma) {
        this.nombrePlataforma = (nombrePlataforma == null || nombrePlataforma.isBlank()) ? "RedSocial" : nombrePlataforma;
        this.solicitudesPendientes = new ArrayList<>();
    }

    public boolean enviarSolicitud(Usuario remitente, Usuario receptor) {
        if (remitente == null || receptor == null) {
            System.out.println("[" + this.nombrePlataforma + "] Error: remitente o receptor inválido.");
            return false;
        }

        if (remitente == receptor || remitente.getNombreUsuario().equalsIgnoreCase(receptor.getNombreUsuario())) {
            System.out.println("[" + this.nombrePlataforma + "] Aviso: @" + remitente.getNombreUsuario()
                    + " no puede enviarse una solicitud a sí mismo.");
            return false;
        }

        String claveSolicitud = remitente.getNombreUsuario() + "->" + receptor.getNombreUsuario();
        if (this.solicitudesPendientes.contains(claveSolicitud)) {
            System.out.println("[" + this.nombrePlataforma + "] Aviso: ya existe una solicitud pendiente de @"
                    + remitente.getNombreUsuario() + " hacia @" + receptor.getNombreUsuario() + ".");
            return false;
        }

        this.solicitudesPendientes.add(claveSolicitud);
        System.out.println("[" + this.nombrePlataforma + "] Solicitud registrada: @"
                + remitente.getNombreUsuario() + " -> @" + receptor.getNombreUsuario() + ".");

        receptor.recibirNotificacion("Solicitud de amistad enviada por @" + remitente.getNombreUsuario() + ".");
        return true;
    }
}