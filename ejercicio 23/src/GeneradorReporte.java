public interface GeneradorReporte {
    String getNombreFormato();
    void exportar(String contenido);
}