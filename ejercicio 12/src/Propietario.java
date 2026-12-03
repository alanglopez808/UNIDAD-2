public class Propietario {
    private String dni;
    private String nombreCompleto;

    public Propietario(String dni, String nombreCompleto) {
        this.dni = (dni == null || dni.isBlank()) ? "00000000" : dni.trim();
        this.nombreCompleto = (nombreCompleto == null || nombreCompleto.isBlank())
                ? "Titular sin nombre"
                : nombreCompleto.trim();
    }

    public String getDni() {
        return dni;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (DNI " + dni + ")";
    }
}