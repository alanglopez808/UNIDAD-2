public class LogServicioNube implements DestinoLog {
    private String bucketOrStream;
    private String region;
    private String apiKeyAlias;

    public LogServicioNube(String bucketOrStream, String region, String apiKeyAlias) {
        this.bucketOrStream = (bucketOrStream == null || bucketOrStream.isBlank())
                ? "corp-audit-logs"
                : bucketOrStream.trim();
        this.region = (region == null || region.isBlank()) ? "sa-east-1" : region.trim();
        this.apiKeyAlias = (apiKeyAlias == null || apiKeyAlias.isBlank()) ? "KEY-AUDIT-01" : apiKeyAlias.trim();
    }

    @Override
    public String getNombreDestino() {
        return "Nube (" + this.bucketOrStream + " | " + this.region + ")";
    }

    @Override
    public boolean guardarRegistro(String nivel, String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            System.out.printf("  [Servicio Nube] Error: payload vacío para stream %s.%n", this.bucketOrStream);
            return false;
        }
        String nivelLimpio = (nivel == null || nivel.isBlank()) ? "INFO" : nivel.trim().toUpperCase();
        System.out.printf("  [Servicio Nube | %s | %s] POST /v1/logs [%s] -> \"%s\"%n",
                this.region, this.apiKeyAlias, nivelLimpio, mensaje.trim());
        return true;
    }
}