public abstract class ContenidoDigital {
    private String titulo;
    private int duracionMinutos;

    public ContenidoDigital(String titulo, int duracionMinutos) {
        this.titulo = (titulo == null || titulo.isBlank()) ? "Contenido sin título" : titulo.trim();
        this.duracionMinutos = Math.max(0, duracionMinutos);
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public abstract boolean reproducir();
}