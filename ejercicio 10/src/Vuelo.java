import java.util.ArrayList;
import java.util.List;

public class Vuelo {
    private String codigo;
    private List<Asiento> asientos;
    private int contadorReservas;

    public Vuelo(String codigo) {
        this.codigo = (codigo == null || codigo.isBlank()) ? "VUELO-000" : codigo.trim().toUpperCase();
        this.asientos = new ArrayList<>();
        this.contadorReservas = 0;
    }

    public String getCodigo() {
        return codigo;
    }

    public void agregarAsiento(Asiento asiento) {
        if (asiento != null) {
            this.asientos.add(asiento);
        }
    }

    private Asiento buscarAsiento(String numeroAsiento) {
        if (numeroAsiento == null) {
            return null;
        }
        String buscado = numeroAsiento.trim().toUpperCase();
        for (Asiento a : this.asientos) {
            if (a.getNumero().equalsIgnoreCase(buscado)) {
                return a;
            }
        }
        return null;
    }

    public boolean reservarAsiento(String numeroAsiento) {
        Asiento asiento = buscarAsiento(numeroAsiento);
        if (asiento == null) {
            System.out.println("[Vuelo " + this.codigo + "] Reserva rechazada: el asiento \""
                    + numeroAsiento + "\" no existe.");
            return false;
        }
        if (asiento.isOcupado()) {
            System.out.println("[Vuelo " + this.codigo + "] Reserva rechazada: el asiento "
                    + asiento.getNumero() + " ya está ocupado.");
            return false;
        }
        asiento.ocupar();
        System.out.println("[Vuelo " + this.codigo + "] Asiento " + asiento.getNumero()
                + " (" + asiento.getClase() + ") reservado con éxito.");
        return true;
    }

    public ReservaVuelo procesarReserva(Pasajero pasajero, String numeroAsiento) {
        if (pasajero == null) {
            System.out.println("[Vuelo " + this.codigo + "] Reserva rechazada: pasajero inválido.");
            return null;
        }
        if (!reservarAsiento(numeroAsiento)) {
            return null;
        }
        Asiento asientoConfirmado = buscarAsiento(numeroAsiento);
        this.contadorReservas++;
        String codigoReserva = "RES-" + this.codigo + "-" + this.contadorReservas;
        return new ReservaVuelo(codigoReserva, this.codigo, pasajero, asientoConfirmado);
    }
}