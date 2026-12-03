public class Main {
    public static void main(String[] args) {
        Vuelo vuelo = new Vuelo("AR1420");
        vuelo.agregarAsiento(new Asiento("12A", "Económica", false));
        vuelo.agregarAsiento(new Asiento("12B", "Económica", true));
        vuelo.agregarAsiento(new Asiento("03C", "Ejecutiva", false));

        AgenciaViajes agencia = new AgenciaViajes("Andes Travel");
        Pasajero pasajero1 = new Pasajero("Alan López", "45123890");
        Pasajero pasajero2 = new Pasajero("Sofía Pereyra", "44987123");

        // Caso 1: asiento disponible
        ReservaVuelo reserva1 = pasajero1.solicitarReserva(agencia, vuelo, "12A");
        if (reserva1 != null) {
            reserva1.mostrarComprobante();
        }

        System.out.println("---");

        // Caso 2: asiento ya ocupado
        ReservaVuelo reserva2 = pasajero2.solicitarReserva(agencia, vuelo, "12B");
        if (reserva2 == null) {
            System.out.println("[Main] No se emitió comprobante para la segunda solicitud.");
        }
    }
}