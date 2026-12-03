public interface ProcesadorPago {
    String getNombreProveedor();
    boolean procesarPago(double monto);
}