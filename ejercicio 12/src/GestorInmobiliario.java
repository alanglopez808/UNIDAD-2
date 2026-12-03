public class GestorInmobiliario {
    private String nombreGestor;

    public GestorInmobiliario(String nombreGestor) {
        this.nombreGestor = (nombreGestor == null || nombreGestor.isBlank())
                ? "Gestor Inmobiliario"
                : nombreGestor.trim();
    }

    public boolean solicitarTransferencia(RegistroPropiedad registro, Propiedad p, Propietario nuevoTitular) {
        if (registro == null) {
            System.out.println("[Gestor " + this.nombreGestor + "] Error: no hay un registro de propiedades asignado.");
            return false;
        }
        System.out.println("[Gestor " + this.nombreGestor + "] Presentando solicitud de traspaso para \""
                + (p != null ? p.getDireccion() : "N/A") + "\" hacia "
                + (nuevoTitular != null ? nuevoTitular.getNombreCompleto() : "N/A") + "...");
        return registro.transferirInmueble(p, nuevoTitular);
    }
}