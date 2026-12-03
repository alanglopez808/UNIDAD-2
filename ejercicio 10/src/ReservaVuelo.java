public class ReservaVuelo {
    private String codigoReserva;
    private String codigoVuelo;
    private Pasajero pasajero;
    private Asiento asiento;

    public ReservaVuelo(String codigoReserva, String codigoVuelo, Pasajero pasajero, Asiento asiento) {
        this.codigoReserva = codigoReserva;
        this.codigoVuelo = codigoVuelo;
        this.pasajero = pasajero;
        this.asiento = asiento;
    }

    public void mostrarComprobante() {
        System.out.println("[Comprobante " + codigoReserva + "] Vuelo: " + codigoVuelo
                + " | Pasajero: " + pasajero.getNombre() + " (DNI " + pasajero.getDni() + ")"
                + " | Asiento: " + asiento.getNumero() + " (" + asiento.getClase() + ")");
    }
}