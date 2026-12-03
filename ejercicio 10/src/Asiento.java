public class Asiento {
    private String numero;
    private String clase; // "Económica", "Ejecutiva", etc.
    private boolean ocupado;

    public Asiento(String numero, String clase, boolean ocupado) {
        this.numero = (numero == null || numero.isBlank()) ? "00A" : numero.trim().toUpperCase();
        this.clase = (clase == null || clase.isBlank()) ? "Económica" : clase.trim();
        this.ocupado = ocupado;
    }

    public String getNumero() {
        return numero;
    }

    public String getClase() {
        return clase;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void ocupar() {
        this.ocupado = true;
    }
}