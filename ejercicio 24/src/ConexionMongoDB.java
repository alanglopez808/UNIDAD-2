public class ConexionMongoDB implements ConexionBD {
    private String clusterUri;
    private String coleccion;
    private boolean conectada;

    public ConexionMongoDB(String clusterUri, String coleccion) {
        this.clusterUri = (clusterUri == null || clusterUri.isBlank()) ? "mongodb://localhost:27017" : clusterUri.trim();
        this.coleccion = (coleccion == null || coleccion.isBlank()) ? "documentos" : coleccion.trim();
        this.conectada = false;
    }

    @Override
    public String getNombreMotor() {
        return "MongoDB";
    }

    @Override
    public boolean isConectada() {
        return this.conectada;
    }

    @Override
    public void conectar() {
        if (this.conectada) {
            System.out.println("  [MongoDB] Sesión ya abierta en " + this.clusterUri + " (" + this.coleccion + ").");
            return;
        }
        this.conectada = true;
        System.out.println("  [MongoDB] Cliente NoSQL conectado a " + this.clusterUri + " | Colección: " + this.coleccion + ".");
    }

    @Override
    public void ejecutarConsulta(String consulta) {
        if (!this.conectada) {
            System.out.println("  [MongoDB] Error: sin conexión activa al clúster para consultar \"" + this.coleccion + "\".");
            return;
        }
        if (consulta == null || consulta.isBlank()) {
            System.out.println("  [MongoDB] Filtro/consulta vacío.");
            return;
        }
        System.out.println("  [MongoDB] Ejecutando query en \"" + this.coleccion + "\" -> " + consulta.trim());
    }

    @Override
    public void desconectar() {
        if (!this.conectada) {
            System.out.println("  [MongoDB] El cliente ya se encontraba desconectado.");
            return;
        }
        this.conectada = false;
        System.out.println("  [MongoDB] Cliente desconectado.");
    }
}