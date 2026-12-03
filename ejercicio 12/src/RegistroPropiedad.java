public class RegistroPropiedad {
    private String nombreRegistro;

    public RegistroPropiedad(String nombreRegistro) {
        this.nombreRegistro = (nombreRegistro == null || nombreRegistro.isBlank())
                ? "Registro de la Propiedad Inmueble"
                : nombreRegistro.trim();
    }

    public boolean transferirInmueble(Propiedad p, Propietario nuevoTitular) {
        if (p == null || nuevoTitular == null) {
            System.out.println("[" + this.nombreRegistro + "] Operación rechazada: faltan datos de la propiedad o del nuevo titular.");
            return false;
        }

        if (p.isEmbargada() || "embargada".equalsIgnoreCase(p.getEstadoLegal())) {
            System.out.println("[" + this.nombreRegistro + "] Transferencia bloqueada para \"" + p.getDireccion()
                    + "\": el inmueble registra embargo (" + p.getEstadoLegal() + ").");
            return false;
        }

        if (p.getTitularActual() != null
                && p.getTitularActual().getDni().equalsIgnoreCase(nuevoTitular.getDni())) {
            System.out.println("[" + this.nombreRegistro + "] Aviso: " + nuevoTitular.getNombreCompleto()
                    + " ya figura como titular actual de \"" + p.getDireccion() + "\".");
            return false;
        }

        p.setTitularActual(nuevoTitular);
        System.out.println("[" + this.nombreRegistro + "] Transferencia formalizada en \"" + p.getDireccion()
                + "\" (Tasación: USD " + p.getTasacion() + ") -> Nuevo titular: " + nuevoTitular + ".");
        return true;
    }
}