public class Main {
    public static void main(String[] args) {
        GestorAuditoria auditoria = new GestorAuditoria("CoreServer-01");

        auditoria.agregarDestino(new LogArchivoLocal("var/log/app-core.log", true));
        auditoria.agregarDestino(new LogBaseDatos("jdbc:mysql://db-prod:3306/auditoria", "logs_criticos", true));
        auditoria.agregarDestino(new LogServicioNube("prod-security-bucket", "sa-east-1", "TOKEN-LOG-99"));

        System.out.println("==================================================");
        auditoria.registrarEvento("INFO", "Servicio de autenticación iniciado sin novedades.");

        System.out.println("==================================================");
        auditoria.registrarEvento("CRITICO", "Fallo en réplica de disco secundario en nodo 02; se activó respaldo.");

        System.out.println("==================================================");
        // Prueba con un destino de base de datos sin conexión activa
        GestorAuditoria auditoriaDegradada = new GestorAuditoria("Worker-Backup");
        auditoriaDegradada.agregarDestino(new LogArchivoLocal("var/log/worker.log", true));
        auditoriaDegradada.agregarDestino(new LogBaseDatos("jdbc:postgresql://db-replica:5432/logs", "eventos", false));
        auditoriaDegradada.registrarEvento("ERROR", "Timeout al intentar sincronizar cola de tareas.");
    }
}