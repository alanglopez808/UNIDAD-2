public class Pasajero {
    private String nombre;
    private String dni;

    public Pasajero(String nombre, String dni) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Pasajero" : nombre.trim();
        this.dni = (dni == null || dni.isBlank()) ? "00000000" : dni.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public ReservaVuelo solicitarReserva(AgenciaViajes agencia, Vuelo vuelo, String numeroAsiento) {
        System.out.println("[Pasajero " + this.nombre + "] Solicita asiento " + numeroAsiento
                + " en vuelo " + (vuelo != null ? vuelo.getCodigo() : "N/A") + ".");
        if (agencia != null) {
            return agencia.gestionarReserva(this, vuelo, numeroAsiento);
        }
        return vuelo != null ? vuelo.procesarReserva(this, numeroAsiento) : null;
    }
}