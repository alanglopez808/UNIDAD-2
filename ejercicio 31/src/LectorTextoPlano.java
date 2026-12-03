public class LectorTextoPlano implements LectorDocumento {
    private String rutaActual;
    private boolean archivoAbierto;
    private String codificacion;

    public LectorTextoPlano(String codificacion) {
        this.codificacion = (codificacion == null || codificacion.isBlank()) ? "UTF-8" : codificacion.trim().toUpperCase();
        this.rutaActual = null;
        this.archivoAbierto = false;
    }

    @Override
    public String getFormatosSoportados() {
        return ".txt, .log, .csv";
    }

    @Override
    public boolean abrirArchivo(String ruta) {
        this.archivoAbierto = false;
        this.rutaActual = null;

        if (ruta == null || ruta.isBlank()) {
            System.out.println("  [LectorTextoPlano] Rechazado: la ruta está vacía.");
            return false;
        }
        String limpia = ruta.trim();
        String minuscula = limpia.toLowerCase();
        if (!minuscula.endsWith(".txt") && !minuscula.endsWith(".log") && !minuscula.endsWith(".csv")) {
            System.out.printf("  [LectorTextoPlano] Extensión no compatible para \"%s\" (se esperaba .txt, .log o .csv).%n", limpia);
            return false;
        }

        this.rutaActual = limpia;
        this.archivoAbierto = true;
        System.out.printf("  [LectorTextoPlano] Archivo abierto en %s: %s%n", this.codificacion, this.rutaActual);
        return true;
    }

    @Override
    public String extraerTexto() {
        if (!this.archivoAbierto || this.rutaActual == null) {
            return "[LectorTextoPlano] No hay ningún archivo de texto abierto para extraer contenido.";
        }
        return "[Texto plano (" + this.codificacion + ") de \"" + this.rutaActual
                + "\"] Línea 1: Registro inicial; Línea 2: Proceso completado.";
    }
}