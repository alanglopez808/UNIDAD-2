public class DiscoDuro extends DispositivoAlmacenamiento {
    private int rpm;

    public DiscoDuro(String nombre, double capacidadMaximaGb, int rpm) {
        super(nombre, capacidadMaximaGb);
        this.rpm = Math.max(5400, rpm);
    }

    @Override
    public boolean escribirDatos(String datos, double tamanoGb) {
        System.out.printf("[HDD %s | %d RPM] Posicionando cabezal magnético para escribir %.2f GB...%n",
                getNombre(), this.rpm, tamanoGb);
        if (!registrarEscritura(datos, tamanoGb)) {
            return false;
        }
        System.out.printf("  [HDD %s] Escritura completada. Uso: %.2f / %.2f GB.%n",
                getNombre(), getEspacioUsadoGb(), getCapacidadMaximaGb());
        return true;
    }

    @Override
    public String leerDatos() {
        System.out.printf("[HDD %s | %d RPM] Leyendo sectores magnéticos...%n", getNombre(), this.rpm);
        return obtenerContenido();
    }
}