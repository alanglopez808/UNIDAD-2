public interface LectorOptico {
    String getNombreDispositivo();
    boolean isListo();
    String escanearCodigo();
}