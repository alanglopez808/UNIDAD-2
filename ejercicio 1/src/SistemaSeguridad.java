public class SistemaSeguridad {
    private CentroMensajeria centro;

    public SistemaSeguridad(CentroMensajeria centro) {
        this.centro = centro;
    }

    public void dispararAlerta(String detalle, String prioridad) {
        if (this.centro == null) {
            System.out.println("[SistemaSeguridad] Error: no hay un CentroMensajeria asociado.");
            return;
        }
        Mensaje alerta = new Mensaje("SistemaSeguridad", detalle, prioridad);
        this.centro.recibirMensaje(alerta);
    }
}