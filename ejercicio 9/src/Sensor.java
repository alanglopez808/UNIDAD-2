import java.util.Random;

public class Sensor {
    private String id;
    private String tipo; // "temperatura", "humedad", "presion"
    private String unidad;
    private double minimo;
    private double maximo;
    private Random random;

    public Sensor(String id, String tipo, String unidad, double minimo, double maximo) {
        this.id = (id == null || id.isBlank()) ? "SEN-00" : id.trim();
        this.tipo = (tipo == null || tipo.isBlank()) ? "general" : tipo.trim();
        this.unidad = (unidad == null || unidad.isBlank()) ? "" : unidad.trim();
        this.minimo = minimo;
        this.maximo = Math.max(minimo, maximo);
        this.random = new Random();
    }

    public String getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public String getUnidad() {
        return unidad;
    }

    public double obtenerLectura() {
        double valor = this.minimo + (this.maximo - this.minimo) * this.random.nextDouble();
        return Math.round(valor * 10.0) / 10.0;
    }
}