import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombreUsuario;
    private List<Usuario> listaAmigos;
    private List<String> bandejaNotificaciones;

    public Usuario(String nombreUsuario) {
        this.nombreUsuario = (nombreUsuario == null || nombreUsuario.isBlank()) ? "UsuarioAnonimo" : nombreUsuario.trim();
        this.listaAmigos = new ArrayList<>();
        this.bandejaNotificaciones = new ArrayList<>();
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public List<Usuario> getListaAmigos() {
        return listaAmigos;
    }

    public List<String> getBandejaNotificaciones() {
        return bandejaNotificaciones;
    }

    public void recibirNotificacion(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            return;
        }
        this.bandejaNotificaciones.add(mensaje);
        System.out.println("[" + this.nombreUsuario + "] Nueva notificación: " + mensaje);
    }

    public void mostrarBandeja() {
        System.out.println("=== Bandeja de notificaciones de @" + this.nombreUsuario + " ===");
        if (this.bandejaNotificaciones.isEmpty()) {
            System.out.println("(Sin notificaciones pendientes)");
            return;
        }
        for (int i = 0; i < this.bandejaNotificaciones.size(); i++) {
            System.out.println((i + 1) + ". " + this.bandejaNotificaciones.get(i));
        }
    }
}