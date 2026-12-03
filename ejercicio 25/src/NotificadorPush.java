public class NotificadorPush implements CanalNotificacion {
    private String plataforma;
    private boolean prioridadAlta;

    public NotificadorPush(String plataforma, boolean prioridadAlta) {
        this.plataforma = (plataforma == null || plataforma.isBlank()) ? "PushService" : plataforma.trim();
        this.prioridadAlta = prioridadAlta;
    }

    @Override
    public String getTipoCanal() {
        return "PUSH";
    }

    @Override
    public boolean enviar(String destinatario, String mensaje) {
        if (destinatario == null || destinatario.isBlank()) {
            System.out.println("  [PUSH] Error: token o ID de dispositivo no válido.");
            return false;
        }
        if (mensaje == null || mensaje.isBlank()) {
            System.out.println("  [PUSH] Error: notificación sin texto.");
            return false;
        }
        String prioridad = this.prioridadAlta ? "ALTA" : "NORMAL";
        System.out.printf("  [PUSH | %s | Prioridad: %s] Dispositivo: %s -> \"%s\"%n",
                this.plataforma, prioridad, destinatario.trim(), mensaje.trim());
        return true;
    }
}