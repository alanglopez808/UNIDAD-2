import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogArchivoLocal implements DestinoLog {
    private String rutaArchivo;
    private boolean appendHabilitado;

    public LogArchivoLocal(String rutaArchivo, boolean appendHabilitado) {
        this.rutaArchivo = (rutaArchivo == null || rutaArchivo.isBlank())
                ? "logs/sistema.log"
                : rutaArchivo.trim();
        this.appendHabilitado = appendHabilitado;
    }

    @Override
    public String getNombreDestino() {
        return "Archivo Local (" + this.rutaArchivo + ")";
    }

    @Override
    public boolean guardarRegistro(String nivel, String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            System.out.printf("  [Archivo Local] Error: no se puede escribir un log vacío en %s.%n", this.rutaArchivo);
            return false;
        }
        String nivelLimpio = (nivel == null || nivel.isBlank()) ? "INFO" : nivel.trim().toUpperCase();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String modo = this.appendHabilitado ? "APPEND" : "OVERWRITE";
        System.out.printf("  [Archivo Local | %s] [%s] [%s] %s -> %s%n",
                modo, timestamp, nivelLimpio, this.rutaArchivo, mensaje.trim());
        return true;
    }
}