public class ConexionMySQL implements ConexionBD {
    private String host;
    private String baseDatos;
    private boolean conectada;

    public ConexionMySQL(String host, String baseDatos) {
        this.host = (host == null || host.isBlank()) ? "localhost:3306" : host.trim();
        this.baseDatos = (baseDatos == null || baseDatos.isBlank()) ? "app_db" : baseDatos.trim();
        this.conectada = false;
    }

    @Override
    public String getNombreMotor() {
        return "MySQL";
    }

    @Override
    public boolean isConectada() {
        return this.conectada;
    }

    @Override
    public void conectar() {
        if (this.conectada) {
            System.out.println("  [MySQL] Ya existe una conexión activa a " + this.host + "/" + this.baseDatos + ".");
            return;
        }
        this.conectada = true;
        System.out.println("  [MySQL] Conexión relacional establecida en " + this.host + "/" + this.baseDatos + ".");
    }

    @Override
    public void ejecutarConsulta(String consulta) {
        if (!this.conectada) {
            System.out.println("  [MySQL] Error: no se puede ejecutar la consulta porque la conexión está cerrada.");
            return;
        }
        if (consulta == null || consulta.isBlank()) {
            System.out.println("  [MySQL] Consulta SQL vacía.");
            return;
        }
        System.out.println("  [MySQL] Ejecutando SQL -> " + consulta.trim());
    }

    @Override
    public void desconectar() {
        if (!this.conectada) {
            System.out.println("  [MySQL] La conexión ya estaba cerrada.");
            return;
        }
        this.conectada = false;
        System.out.println("  [MySQL] Sesión cerrada limpiamente.");
    }
}