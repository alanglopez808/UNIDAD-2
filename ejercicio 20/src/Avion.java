import java.util.List;

public class Avion {
    private static final List<String> ESTADOS_VALIDOS = List.of(
            "En Vuelo",
            "Aterrizando",
            "En Tierra"
    );

    private String codigoVuelo;
    private String aerolinea;
    private String estadoVuelo;

    public Avion(String codigoVuelo, String aerolinea, String estadoInicial) {
        this.codigoVuelo = (codigoVuelo == null || codigoVuelo.isBlank()) ? "V-000" : codigoVuelo.trim().toUpperCase();
        this.aerolinea = (aerolinea == null || aerolinea.isBlank()) ? "Aerolínea General" : aerolinea.trim();
        String normalizado = normalizarEstado(estadoInicial);
        this.estadoVuelo = (normalizado != null) ? normalizado : "En Vuelo";
    }

    private String normalizarEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            return null;
        }
        String limpio = estado.trim();
        for (String valido : ESTADOS_VALIDOS) {
            if (valido.equalsIgnoreCase(limpio)) {
                return valido;
            }
        }
        return null;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public String getAerolinea() {
        return aerolinea;
    }

    public String getEstadoVuelo() {
        return estadoVuelo;
    }

    public boolean cambiarEstado(String nuevoEstado) {
        String normalizado = normalizarEstado(nuevoEstado);
        if (normalizado == null) {
            System.out.println("  [" + this.codigoVuelo + "] Estado de vuelo inválido: \"" + nuevoEstado + "\".");
            return false;
        }
        this.estadoVuelo = normalizado;
        System.out.println("  [" + this.codigoVuelo + " | " + this.aerolinea + "] Estado actualizado a: " + this.estadoVuelo + ".");
        return true;
    }

    public boolean solicitarAterrizaje(TorreControl torre) {
        System.out.println("[" + this.codigoVuelo + " (" + this.aerolinea + ")] Solicitando aterrizaje...");
        if (torre == null) {
            System.out.println("[" + this.codigoVuelo + "] Sin torre de control asignada.");
            return false;
        }
        return torre.autorizarAterrizaje(this);
    }
}