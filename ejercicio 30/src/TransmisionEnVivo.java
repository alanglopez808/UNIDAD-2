public class TransmisionEnVivo extends ContenidoDigital {
    private String canal;
    private boolean enCurso;
    private int espectadoresActuales;

    public TransmisionEnVivo(String titulo, int duracionEstimadaMinutos, String canal,
                             boolean enCurso, int espectadoresActuales) {
        super(titulo, duracionEstimadaMinutos);
        this.canal = (canal == null || canal.isBlank()) ? "Canal Live" : canal.trim();
        this.enCurso = enCurso;
        this.espectadoresActuales = Math.max(0, espectadoresActuales);
    }

    @Override
    public boolean reproducir() {
        if (!this.enCurso) {
            System.out.printf("  [EN VIVO - %s] \"%s\" no está en curso actualmente (emisión finalizada o pendiente).%n",
                    this.canal, getTitulo());
            return false;
        }
        System.out.printf("  [EN VIVO - %s] Conectando al stream en tiempo real: \"%s\" (%d espectadores | ~%d min)...%n",
                this.canal, getTitulo(), this.espectadoresActuales, getDuracionMinutos());
        return true;
    }
}