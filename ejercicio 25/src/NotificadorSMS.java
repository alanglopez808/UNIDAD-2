public class NotificadorSMS implements CanalNotificacion {
    private String proveedorGateway;
    private int limiteCaracteres;

    public NotificadorSMS(String proveedorGateway, int limiteCaracteres) {
        this.proveedorGateway = (proveedorGateway == null || proveedorGateway.isBlank())
                ? "SMS-Gateway"
                : proveedorGateway.trim();
        this.limiteCaracteres = Math.max(20, limiteCaracteres);
    }

    @Override
    public String getTipoCanal() {
        return "SMS";
    }

    @Override
    public boolean enviar(String destinatario, String mensaje) {
        if (destinatario == null || destinatario.isBlank()) {
            System.out.println("  [SMS] Error: número de teléfono vacío.");
            return false;
        }
        if (mensaje == null || mensaje.isBlank()) {
            System.out.println("  [SMS] Error: mensaje vacío.");
            return false;
        }
        String texto = mensaje.trim();
        if (texto.length() > this.limiteCaracteres) {
            System.out.printf("  [SMS | %s] Rechazado para %s: supera el límite de %d caracteres (%d).%n",
                    this.proveedorGateway, destinatario.trim(), this.limiteCaracteres, texto.length());
            return false;
        }
        System.out.printf("  [SMS | %s] Para: %s (%d/%d chars) -> \"%s\"%n",
                this.proveedorGateway, destinatario.trim(), texto.length(), this.limiteCaracteres, texto);
        return true;
    }
}