public interface LectorDocumento {
    String getFormatosSoportados();
    boolean abrirArchivo(String ruta);
    String extraerTexto();
}