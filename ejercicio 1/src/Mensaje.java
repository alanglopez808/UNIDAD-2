public class Mensaje {
    private String remitente;
    private String texto;
    private String prioridad;

    public Mensaje(String remitente, String texto, String prioridad) {
        this.remitente = (remitente == null || remitente.isBlank()) ? "Sistema" : remitente;
        this.texto = (texto == null || texto.isBlank()) ? "Sin contenido" : texto;
        this.prioridad = (prioridad == null || prioridad.isBlank()) ? "MEDIA" : prioridad.toUpperCase();
    }

    public String getRemitente() {
        return remitente;
    }

    public String getTexto() {
        return texto;
    }

    public String getPrioridad() {
        return prioridad;
    }
}