public abstract class DispositivoAlmacenamiento {
    private String nombre;
    private double capacidadMaximaGb;
    private double espacioUsadoGb;
    protected String contenidoAlmacenado;

    public DispositivoAlmacenamiento(String nombre, double capacidadMaximaGb) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Dispositivo" : nombre.trim();
        this.capacidadMaximaGb = Math.max(0.5, capacidadMaximaGb);
        this.espacioUsadoGb = 0.0;
        this.contenidoAlmacenado = "";
    }

    public String getNombre() {
        return nombre;
    }

    public double getCapacidadMaximaGb() {
        return capacidadMaximaGb;
    }

    public double getEspacioUsadoGb() {
        return espacioUsadoGb;
    }

    public double getEspacioDisponibleGb() {
        return this.capacidadMaximaGb - this.espacioUsadoGb;
    }

    protected boolean registrarEscritura(String datos, double tamanoGb) {
        if (datos == null || datos.isBlank()) {
            System.out.println("  [" + this.nombre + "] Error: no hay datos válidos para escribir.");
            return false;
        }
        if (tamanoGb <= 0) {
            System.out.println("  [" + this.nombre + "] Error: tamaño de datos inválido.");
            return false;
        }
        if (tamanoGb > getEspacioDisponibleGb() + 0.0001) {
            System.out.printf("  [%s] Desbordamiento evitado: se requieren %.2f GB y solo hay %.2f GB libres.%n",
                    this.nombre, tamanoGb, getEspacioDisponibleGb());
            return false;
        }

        this.espacioUsadoGb += tamanoGb;
        this.contenidoAlmacenado = this.contenidoAlmacenado.isEmpty()
                ? datos.trim()
                : this.contenidoAlmacenado + " | " + datos.trim();
        return true;
    }

    protected String obtenerContenido() {
        return this.contenidoAlmacenado.isEmpty() ? "(Vacío)" : this.contenidoAlmacenado;
    }

    public abstract boolean escribirDatos(String datos, double tamanoGb);

    public abstract String leerDatos();
}