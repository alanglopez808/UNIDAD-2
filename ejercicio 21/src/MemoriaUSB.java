public class MemoriaUSB extends DispositivoAlmacenamiento {
    private String versionUsb;

    public MemoriaUSB(String nombre, double capacidadMaximaGb, String versionUsb) {
        super(nombre, capacidadMaximaGb);
        this.versionUsb = (versionUsb == null || versionUsb.isBlank()) ? "USB 3.0" : versionUsb.trim().toUpperCase();
    }

    @Override
    public boolean escribirDatos(String datos, double tamanoGb) {
        System.out.printf("[USB %s | %s] Transfiriendo %.2f GB por puerto externo...%n",
                getNombre(), this.versionUsb, tamanoGb);
        if (!registrarEscritura(datos, tamanoGb)) {
            return false;
        }
        System.out.printf("  [USB %s] Escritura completada. Uso: %.2f / %.2f GB.%n",
                getNombre(), getEspacioUsadoGb(), getCapacidadMaximaGb());
        return true;
    }

    @Override
    public String leerDatos() {
        System.out.printf("[USB %s | %s] Leyendo memoria flash portátil...%n",
                getNombre(), this.versionUsb);
        return obtenerContenido();
    }
}