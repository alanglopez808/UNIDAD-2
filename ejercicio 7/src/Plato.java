public class Plato {
    private String nombre;
    private double precio;
    private int tiempoPreparacionMin;

    public Plato(String nombre, double precio, int tiempoPreparacionMin) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Plato sin nombre" : nombre.trim();
        this.precio = Math.max(0.0, precio);
        this.tiempoPreparacionMin = Math.max(1, tiempoPreparacionMin);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getTiempoPreparacionMin() {
        return tiempoPreparacionMin;
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ", ~" + tiempoPreparacionMin + " min)";
    }
}