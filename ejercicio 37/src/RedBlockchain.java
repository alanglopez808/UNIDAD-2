public interface RedBlockchain {
    String getNombreRed();
    boolean esDireccionValida(String direccionWallet);
    double verificarSaldo(String direccionWallet);
    boolean ejecutarTransaccion(String origen, String destino, double monto);
}