public interface CanalNotificacion {
    String getTipoCanal();
    boolean enviar(String destinatario, String mensaje);
}