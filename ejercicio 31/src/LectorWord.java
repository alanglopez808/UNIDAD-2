public class LectorWord implements LectorDocumento {
    private String rutaActual;
    private boolean archivoAbierto;
    private boolean incluyeTablas;

    public LectorWord(boolean incluyeTablas) {
        this.incluyeTablas = incluyeTablas;
        this.rutaActual = null;
        this.archivoAbierto = false;
    }

    @Override
    public String getFormatosSoportados() {
        return ".doc, .docx";
    }

    @Override
    public boolean abrirArchivo(String ruta) {
        this.archivoAbierto = false;
        this.rutaActual = null;

        if (ruta == null || ruta.isBlank()) {
            System.out.println("  [LectorWord] Rechazado: la ruta del documento está vacía.");
            return false;
        }
        String limpia = ruta.trim();
        String minuscula = limpia.toLowerCase();
        if (!minuscula.endsWith(".docx") && !minuscula.endsWith(".doc")) {
            System.out.printf("  [LectorWord] Extensión no compatible para \"%s\" (se esperaba .doc o .docx).%n", limpia);
            return false;
        }

        this.rutaActual = limpia;
        this.archivoAbierto = true;
        System.out.printf("  [LectorWord] Documento abierto: %s (tablas: %s).%n",
                this.rutaActual, this.incluyeTablas ? "incluidas" : "omitidas");
        return true;
    }

    @Override
    public String extraerTexto() {
        if (!this.archivoAbierto || this.rutaActual == null) {
            return "[LectorWord] No hay ningún documento Word abierto para extraer texto.";
        }
        String extra = this.incluyeTablas ? " + datos de tablas" : "";
        return "[Contenido Word de \"" + this.rutaActual + "\"] Párrafos principales y títulos" + extra + ".";
    }
}