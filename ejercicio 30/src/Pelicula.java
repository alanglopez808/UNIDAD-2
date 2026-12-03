public class Pelicula extends ContenidoDigital {
    private String resolucionMaxima;
    private boolean soportaDolby;

    public Pelicula(String titulo, int duracionMinutos, String resolucionMaxima, boolean soportaDolby) {
        super(titulo, duracionMinutos);
        this.resolucionMaxima = (resolucionMaxima == null || resolucionMaxima.isBlank())
                ? "1080p Full HD"
                : resolucionMaxima.trim();
        this.soportaDolby = soportaDolby;
    }

    @Override
    public boolean reproducir() {
        if (getDuracionMinutos() <= 0) {
            System.out.printf("  [Película \"%s\"] Error: duración inválida (%d min).%n",
                    getTitulo(), getDuracionMinutos());
            return false;
        }
        String audio = this.soportaDolby ? "Dolby Atmos" : "Estéreo";
        System.out.printf("  [Película \"%s\" | %d min | %s | Audio: %s] Reproduciendo largometraje en streaming adaptativo...%n",
                getTitulo(), getDuracionMinutos(), this.resolucionMaxima, audio);
        return true;
    }
}