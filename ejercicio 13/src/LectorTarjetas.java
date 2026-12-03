public class LectorTarjetas {
    private String idLector;
    private String zonaAsignada;
    private ControladorDeAcceso controlador;

    public LectorTarjetas(String idLector, String zonaAsignada, ControladorDeAcceso controlador) {
        this.idLector = (idLector == null || idLector.isBlank()) ? "LEC-01" : idLector.trim().toUpperCase();
        this.zonaAsignada = (zonaAsignada == null || zonaAsignada.isBlank()) ? "GENERAL" : zonaAsignada.trim().toUpperCase();
        this.controlador = controlador;
    }

    public boolean leerTarjeta(TarjetaRFID tarjeta) {
        System.out.println("[Lector " + this.idLector + " | Zona: " + this.zonaAsignada
                + "] Leyendo tarjeta " + (tarjeta != null ? tarjeta.getCodigoUnico() : "NULA") + "...");
        if (this.controlador == null) {
            System.out.println("[Lector " + this.idLector + "] Sin conexión con el controlador de acceso.");
            return false;
        }
        boolean permitido = this.controlador.verificarAcceso(tarjeta, this.zonaAsignada);
        System.out.println("[Lector " + this.idLector + "] Puerta " + (permitido ? "DESBLOQUEADA." : "BLOQUEADA."));
        return permitido;
    }
}