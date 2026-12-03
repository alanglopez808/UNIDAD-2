public class TorreControl {
    private String nombreTorre;
    private Avion avionEnPista;

    public TorreControl(String nombreTorre) {
        this.nombreTorre = (nombreTorre == null || nombreTorre.isBlank())
                ? "Torre de Control"
                : nombreTorre.trim();
        this.avionEnPista = null;
    }

    public boolean isPistaLibre() {
        return this.avionEnPista == null;
    }

    public boolean autorizarAterrizaje(Avion avion) {
        if (avion == null) {
            System.out.println("[" + this.nombreTorre + "] Solicitud inválida: avión nulo.");
            return false;
        }

        if (!isPistaLibre()) {
            System.out.println("[" + this.nombreTorre + "] Aterrizaje DENEGADO para " + avion.getCodigoVuelo()
                    + ": pista ocupada por " + this.avionEnPista.getCodigoVuelo() + ".");
            return false;
        }

        if ("En Tierra".equalsIgnoreCase(avion.getEstadoVuelo())) {
            System.out.println("[" + this.nombreTorre + "] Aviso: " + avion.getCodigoVuelo()
                    + " ya se encuentra En Tierra.");
            return false;
        }

        this.avionEnPista = avion;
        System.out.println("[" + this.nombreTorre + "] Aterrizaje AUTORIZADO para " + avion.getCodigoVuelo()
                + " (" + avion.getAerolinea() + "). Pista reservada.");
        avion.cambiarEstado("Aterrizando");
        return true;
    }

    public void liberarPista() {
        if (this.avionEnPista == null) {
            System.out.println("[" + this.nombreTorre + "] La pista ya está libre.");
            return;
        }
        Avion saliente = this.avionEnPista;
        System.out.println("[" + this.nombreTorre + "] Completando maniobra de " + saliente.getCodigoVuelo() + "...");
        saliente.cambiarEstado("En Tierra");
        this.avionEnPista = null;
        System.out.println("[" + this.nombreTorre + "] Pista LIBRE para próxima operación.");
    }
}