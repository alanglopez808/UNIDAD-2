public class UnidadSSD extends DispositivoAlmacenamiento {
    private int velocidadLecturaMBs;

    public UnidadSSD(String nombre, double capacidadMaximaGb, int velocidadLecturaMBs) {
        super(nombre, capacidadMaximaGb);
        this.velocidadLecturaMBs = Math.max(100, velocidadLecturaMBs);
    }

    @Override
    public boolean escribirDatos(String datos, double tamanoGb) {
        System.out.printf("[SSD %s | %d MB/s] Programando celdas NAND flash para %.2f GB...%n",
                getNombre(), this.velocidadLecturaMBs, tamanoGb);
        if (!registrarEscritura(datos, tamanoGb)) {
            return false;
        }
        System.out.printf("  [SSD %s] Escritura completada. Uso: %.2f / %.2f GB.%n",
                getNombre(), getEspacioUsadoGb(), getCapacidadMaximaGb());
        return true;
    }

    @Override
    public String leerDatos() {
        System.out.printf("[SSD %s | %d MB/s] Acceso inmediato a celdas NAND...%n",
                getNombre(), this.velocidadLecturaMBs);
        return obtenerContenido();
    }
}