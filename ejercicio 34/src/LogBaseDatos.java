public class LogBaseDatos implements DestinoLog {
    private String cadenaConexion;
    private String tablaLogs;
    private boolean conexionActiva;

    public LogBaseDatos(String cadenaConexion, String tablaLogs, boolean conexionActiva) {
        this.cadenaConexion = (cadenaConexion == null || cadenaConexion.isBlank())
                ? "jdbc:postgresql://localhost:5432/auditoria"
                : cadenaConexion.trim();
        this.tablaLogs = (tablaLogs == null || tablaLogs.isBlank()) ? "eventos_sistema" : tablaLogs.trim();
        this.conexionActiva = conexionActiva;
    }

    @Override
    public String getNombreDestino() {
        return "Base de Datos (" + this.tablaLogs + ")";
    }

    @Override
    public boolean guardarRegistro(String nivel, String mensaje) {
        if (!this.conexionActiva) {
            System.out.printf("  [Base de Datos] Error de conexión: no se pudo insertar en %s (%s).%n",
                    this.tablaLogs, this.cadenaConexion);
            return false;
        }
        if (mensaje == null || mensaje.isBlank()) {
            System.out.printf("  [Base de Datos] Error: mensaje de log vacío para tabla %s.%n", this.tablaLogs);
            return false;
        }
        String nivelLimpio = (nivel == null || nivel.isBlank()) ? "INFO" : nivel.trim().toUpperCase();
        System.out.printf("  [Base de Datos] INSERT INTO %s (nivel, detalle) VALUES ('%s', '%s') [%s].%n",
                this.tablaLogs, nivelLimpio, mensaje.trim(), this.cadenaConexion);
        return true;
    }
}