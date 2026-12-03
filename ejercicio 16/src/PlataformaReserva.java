import java.util.List;

public class PlataformaReserva {
    private String nombreApp;
    private double precioEntrada;

    public PlataformaReserva(String nombreApp, double precioEntrada) {
        this.nombreApp = (nombreApp == null || nombreApp.isBlank()) ? "CineApp" : nombreApp.trim();
        this.precioEntrada = Math.max(0.0, precioEntrada);
    }

    public boolean reservarEntradas(String usuario, SalaCine sala, List<String> codigosButacas) {
        String cliente = (usuario == null || usuario.isBlank()) ? "Invitado" : usuario.trim();
        System.out.println("[" + this.nombreApp + "] Usuario \"" + cliente
                + "\" solicita butacas " + codigosButacas
                + " para \"" + (sala != null ? sala.getPeliculaActual() : "N/A") + "\"...");

        if (sala == null) {
            System.out.println("[" + this.nombreApp + "] Error: no hay una sala seleccionada.");
            return false;
        }

        boolean confirmada = sala.bloquearButacas(codigosButacas);
        if (confirmada) {
            double total = codigosButacas.size() * this.precioEntrada;
            System.out.println("[" + this.nombreApp + "] Tickets emitidos para " + cliente
                    + " | Butacas: " + String.join(", ", codigosButacas)
                    + " | Total: $" + total);
        } else {
            System.out.println("[" + this.nombreApp + "] No se pudieron emitir los tickets para " + cliente + ".");
        }
        return confirmada;
    }
}