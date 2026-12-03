public class NotificadorEmail implements CanalNotificacion {
    private String servidorSmtp;
    private String remitente;

    public NotificadorEmail(String servidorSmtp, String remitente) {
        this.servidorSmtp = (servidorSmtp == null || servidorSmtp.isBlank()) ? "smtp.empresa.local" : servidorSmtp.trim();
        this.remitente = (remitente == null || remitente.isBlank()) ? "alertas@empresa.com" : remitente.trim();
    }

    @Override
    public String getTipoCanal() {
        return "EMAIL";
    }

    @Override
    public boolean enviar(String destinatario, String mensaje) {
        if (destinatario == null || !destinatario.contains("@")) {
            System.out.println("  [EMAIL] Error: correo destinatario inválido (\"" + destinatario + "\").");
            return false;
        }
        if (mensaje == null || mensaje.isBlank()) {
            System.out.println("  [EMAIL] Error: el cuerpo del correo está vacío.");
            return false;
        }
        System.out.printf("  [EMAIL | %s] De: %s -> Para: %s | Mensaje: \"%s\"%n",
                this.servidorSmtp, this.remitente, destinatario.trim(), mensaje.trim());
        return true;
    }
}