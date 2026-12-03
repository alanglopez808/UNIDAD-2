public class Main {
    public static void main(String[] args) {
        ConexionBD bd;

        // 1. Motor relacional MySQL
        bd = new ConexionMySQL("127.0.0.1:3306", "gestion_ventas");
        System.out.println("=== Motor: " + bd.getNombreMotor() + " ===");
        // Intento de consulta sin conexión previa
        bd.ejecutarConsulta("SELECT * FROM usuarios;");
        bd.conectar();
        bd.ejecutarConsulta("SELECT id, total FROM pedidos WHERE estado = 'PAGADO';");
        bd.desconectar();

        System.out.println();

        // 2. Motor relacional PostgreSQL
        bd = new ConexionPostgreSQL("127.0.0.1:5432", "analitica_erp");
        System.out.println("=== Motor: " + bd.getNombreMotor() + " ===");
        bd.conectar();
        bd.ejecutarConsulta("SELECT categoria, SUM(monto) FROM movimientos GROUP BY categoria;");
        bd.desconectar();

        System.out.println();

        // 3. Motor NoSQL MongoDB
        bd = new ConexionMongoDB("mongodb://localhost:27017", "logs_eventos");
        System.out.println("=== Motor: " + bd.getNombreMotor() + " ===");
        bd.conectar();
        bd.ejecutarConsulta("db.logs_eventos.find({ nivel: \"ERROR\" })");
        bd.desconectar();
        bd.desconectar(); // Verificación de desconexión redundante
    }
}