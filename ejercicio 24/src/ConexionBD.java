public interface ConexionBD {
    String getNombreMotor();
    boolean isConectada();
    void conectar();
    void ejecutarConsulta(String consulta);
    void desconectar();
}