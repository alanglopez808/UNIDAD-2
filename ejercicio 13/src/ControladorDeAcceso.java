import java.util.HashMap;
import java.util.Map;

public class ControladorDeAcceso {
    private String nombreControlador;
    private Map<String, Integer> permisosPorZona;

    public ControladorDeAcceso(String nombreControlador) {
        this.nombreControlador = (nombreControlador == null || nombreControlador.isBlank())
                ? "Controlador Principal"
                : nombreControlador.trim();
        this.permisosPorZona = new HashMap<>();
    }

    public void registrarZona(String zona, int nivelRequerido) {
        if (zona != null && !zona.isBlank()) {
            this.permisosPorZona.put(zona.trim().toUpperCase(), Math.max(1, nivelRequerido));
        }
    }

    public boolean verificarAcceso(TarjetaRFID tarjeta, String zona) {
        if (tarjeta == null || zona == null || zona.isBlank()) {
            System.out.println("[" + this.nombreControlador + "] Acceso denegado: datos de tarjeta o zona inválidos.");
            return false;
        }

        String zonaNormalizada = zona.trim().toUpperCase();

        if (!tarjeta.isActiva()) {
            System.out.println("[" + this.nombreControlador + "] Acceso denegado a " + zonaNormalizada
                    + ": la tarjeta " + tarjeta.getCodigoUnico() + " está inactiva.");
            return false;
        }

        if (!this.permisosPorZona.containsKey(zonaNormalizada)) {
            System.out.println("[" + this.nombreControlador + "] Acceso denegado: la zona \""
                    + zonaNormalizada + "\" no está registrada.");
            return false;
        }

        int nivelRequerido = this.permisosPorZona.get(zonaNormalizada);
        boolean autorizado = tarjeta.getNivelAcceso() >= nivelRequerido;

        if (autorizado) {
            System.out.println("[" + this.nombreControlador + "] Acceso autorizado a " + zonaNormalizada
                    + " para tarjeta " + tarjeta.getCodigoUnico()
                    + " (Nivel " + tarjeta.getNivelAcceso() + " >= Req. " + nivelRequerido + ").");
        } else {
            System.out.println("[" + this.nombreControlador + "] Acceso denegado a " + zonaNormalizada
                    + " para tarjeta " + tarjeta.getCodigoUnico()
                    + " (Nivel " + tarjeta.getNivelAcceso() + " < Req. " + nivelRequerido + ").");
        }

        return autorizado;
    }
}