public class Propiedad {
    private String direccion;
    private double tasacion;
    private String estadoLegal; // Ej: "Libre de gravámenes", "Embargada"
    private boolean embargada;
    private Propietario titularActual;

    public Propiedad(String direccion, double tasacion, boolean embargada, Propietario titularActual) {
        this.direccion = (direccion == null || direccion.isBlank()) ? "Sin dirección" : direccion.trim();
        this.tasacion = Math.max(0.0, tasacion);
        this.embargada = embargada;
        this.estadoLegal = embargada ? "Embargada" : "Libre de gravámenes";
        this.titularActual = titularActual;
    }

    public String getDireccion() {
        return direccion;
    }

    public double getTasacion() {
        return tasacion;
    }

    public String getEstadoLegal() {
        return estadoLegal;
    }

    public boolean isEmbargada() {
        return embargada;
    }

    public Propietario getTitularActual() {
        return titularActual;
    }

    public void setTitularActual(Propietario nuevoTitular) {
        this.titularActual = nuevoTitular;
    }
}