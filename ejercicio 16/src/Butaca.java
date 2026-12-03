public class Butaca {
    private String fila;
    private int numero;
    private boolean ocupada;

    public Butaca(String fila, int numero, boolean ocupada) {
        this.fila = (fila == null || fila.isBlank()) ? "A" : fila.trim().toUpperCase();
        this.numero = Math.max(1, numero);
        this.ocupada = ocupada;
    }

    public String getFila() {
        return fila;
    }

    public int getNumero() {
        return numero;
    }

    public String getCodigo() {
        return fila + numero;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void ocupar() {
        this.ocupada = true;
    }
}