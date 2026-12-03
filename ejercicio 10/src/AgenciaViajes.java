public class AgenciaViajes {
    private String nombreAgencia;

    public AgenciaViajes(String nombreAgencia) {
        this.nombreAgencia = (nombreAgencia == null || nombreAgencia.isBlank())
                ? "Agencia de Viajes"
                : nombreAgencia.trim();
    }

    public ReservaVuelo gestionarReserva(Pasajero pasajero, Vuelo vuelo, String numeroAsiento) {
        if (vuelo == null) {
            System.out.println("[" + this.nombreAgencia + "] No se puede procesar: vuelo nulo.");
            return null;
        }
        System.out.println("[" + this.nombreAgencia + "] Gestionando asiento " + numeroAsiento
                + " para " + pasajero.getNombre() + " en vuelo " + vuelo.getCodigo() + "...");
        return vuelo.procesarReserva(pasajero, numeroAsiento);
    }
}