public class CentroMensajeria {
    private int mensajesProcesados;

    public CentroMensajeria() {
        this.mensajesProcesados = 0;
    }

    public void recibirMensaje(Mensaje m) {
        if (m == null) {
            System.out.println("[CentroMensajeria] Aviso: se intentó enviar un mensaje nulo.");
            return;
        }
        this.mensajesProcesados++;
        System.out.println("[CentroMensajeria] Mensaje #" + this.mensajesProcesados
                + " | Prioridad: " + m.getPrioridad()
                + " | De: " + m.getRemitente()
                + " -> \"" + m.getTexto() + "\"");
    }

    public int getMensajesProcesados() {
        return mensajesProcesados;
    }
}