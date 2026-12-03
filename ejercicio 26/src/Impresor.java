public abstract class Impresor {
    private String modelo;
    private int resolucionDpi;

    public Impresor(String modelo, int resolucionDpi) {
        this.modelo = (modelo == null || modelo.isBlank()) ? "Impresora Genérica" : modelo.trim();
        this.resolucionDpi = Math.max(150, resolucionDpi);
    }

    public String getModelo() {
        return modelo;
    }

    public int getResolucionDpi() {
        return resolucionDpi;
    }

    public abstract boolean imprimirDocumento(String documento);

    public abstract void mostrarEstado();
}