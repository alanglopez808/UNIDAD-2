public class TarjetaRFID {
    private String codigoUnico;
    private int nivelAcceso;
    private boolean activa;

    public TarjetaRFID(String codigoUnico, int nivelAcceso, boolean activa) {
        this.codigoUnico = (codigoUnico == null || codigoUnico.isBlank()) ? "RFID-000" : codigoUnico.trim().toUpperCase();
        this.nivelAcceso = Math.max(0, nivelAcceso);
        this.activa = activa;
    }

    public String getCodigoUnico() {
        return codigoUnico;
    }

    public int getNivelAcceso() {
        return nivelAcceso;
    }

    public boolean isActiva() {
        return activa;
    }
}