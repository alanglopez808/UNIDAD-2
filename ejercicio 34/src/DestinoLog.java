public interface DestinoLog {
    String getNombreDestino();
    boolean guardarRegistro(String nivel, String mensaje);
}