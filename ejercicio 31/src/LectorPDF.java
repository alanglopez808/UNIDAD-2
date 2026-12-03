public class LectorPDF implements LectorDocumento {
    private String rutaActual;
    private boolean archivoAbierto;
    private int paginasDetectadas;

    public LectorPDF() {
        this.rutaActual = null;
        this.archivoAbierto = false;
        this.paginasDetectadas = 0;
    }

    @Override
    public String getFormatosSoportados() {
        return ".pdf";
    }

    @Override
    public boolean abrirArchivo(String ruta) {
        this.archivoAbierto = false;
        this.rutaActual = null;
        this.paginasDetectadas = 0;

        if (ruta == null || ruta.isBlank()) {
            System.out.println("  [LectorPDF] Rechazado: la ruta del archivo está vacía.");
            return false;
        }
        String limpia = ruta.trim();
        if (!limpia.toLowerCase().endsWith(".pdf")) {
            System.out.printf("  [LectorPDF] Extensión no compatible para \"%s\" (se esperaba .pdf).%n", limpia);
            return false;
        }

        this.rutaActual = limpia;
        this.archivoAbierto = true;
        this.paginasDetectadas = 4;
        System.out.printf("  [LectorPDF] Archivo abierto correctamente: %s (%d páginas indexadas).%n",
                this.rutaActual, this.paginasDetectadas);
        return true;
    }

    @Override
    public String extraerTexto() {
        if (!this.archivoAbierto || this.rutaActual == null) {
            return "[LectorPDF] No hay ningún archivo PDF válido abierto para extraer texto.";
        }
        return "[Contenido PDF de \"" + this.rutaActual + "\" | " + this.paginasDetectadas
                + " pág.] Resumen ejecutivo y tablas contables extraídas.";
    }
}