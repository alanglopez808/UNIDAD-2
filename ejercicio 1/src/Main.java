public class Main {
    public static void main(String[] args) {
        CentroMensajeria centro = new CentroMensajeria();
        SistemaSeguridad seguridad = new SistemaSeguridad(centro);

        seguridad.dispararAlerta("Intento de acceso no autorizado desde IP externa", "ALTA");
        seguridad.dispararAlerta("Respaldo de registros de seguridad completado", "BAJA");

        System.out.println("Estado final -> Total de mensajes procesados por el centro: " + centro.getMensajesProcesados());
    }
}