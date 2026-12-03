public class EpisodioSerie extends ContenidoDigital {
    private String nombreSerie;
    private int temporada;
    private int numeroEpisodio;
    private boolean saltarIntro;

    public EpisodioSerie(String nombreSerie, int temporada, int numeroEpisodio, String tituloEpisodio,
                         int duracionMinutos, boolean saltarIntro) {
        super(tituloEpisodio, duracionMinutos);
        this.nombreSerie = (nombreSerie == null || nombreSerie.isBlank()) ? "Serie" : nombreSerie.trim();
        this.temporada = Math.max(1, temporada);
        this.numeroEpisodio = Math.max(1, numeroEpisodio);
        this.saltarIntro = saltarIntro;
    }

    @Override
    public boolean reproducir() {
        if (getDuracionMinutos() <= 0) {
            System.out.printf("  [Serie %s T%02dE%02d] Error: duración no disponible.%n",
                    this.nombreSerie, this.temporada, this.numeroEpisodio);
            return false;
        }
        String estadoIntro = this.saltarIntro ? "Auto-skip intro activado" : "Intro completa";
        System.out.printf("  [%s - T%02dE%02d: \"%s\" | %d min] Iniciando episodio (%s)...%n",
                this.nombreSerie, this.temporada, this.numeroEpisodio, getTitulo(), getDuracionMinutos(), estadoIntro);
        return true;
    }
}