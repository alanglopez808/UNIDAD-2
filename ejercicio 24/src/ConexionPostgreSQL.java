public class ConexionPostgreSQL implements ConexionBD {
    private String host;
    private String baseDatos;
    private boolean conectada;

    public ConexionPostgreSQL(String host, String baseDatos) {
        this.host = (host == null || host.isBlank()) ? "localhost:5432" : host.trim();
        this.baseDatos = (baseDatos == null || baseDatos.isBlank()) ? "postgres_db" : baseDatos.trim();
        this.conectada = false;
    }

    @Override
    public String getNombreMotor() {
        return "PostgreSQL";
    }

    @Override
    public boolean isConectada() {
        return this.conectada;
    }

    @Override
    public void conectar() {
        if (this.conectada) {
            System.out.println("  [PostgreSQL] Ya estás conectado a " + this.host + "/" + this.baseDatos + ".");
            return;
        }
        this.conectada = true;
        System.out.println("  [PostgreSQL] Pool de conexiones iniciado en " + this.host + "/" + this.baseDatos + ".");
    }

    @Override
    public void ejecutarConsulta(String consulta) {
        if (!this.conectada) {
            System.out.println("  [PostgreSQL] Error: debe conectarse antes de ejecutar una consulta.");
            return;
        }
        if (consulta == null || consulta.isBlank()) {
            System.out.println("  [PostgreSQL] Consulta SQL vacía.");
            return;
        }
        System.out.println("  [PostgreSQL] Planificando y ejecutando SQL -> " + consulta.trim());
    }

    @Override
    public void desconectar() {
        if (!this.conectada) {
            System.out.println("  [PostgreSQL] No hay conexión activa para cerrar.");
            return;
        }
        this.conectada = false;
        System.out.println("  [PostgreSQL] Conexión cerrada.");
    }
}