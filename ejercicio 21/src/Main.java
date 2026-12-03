import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<DispositivoAlmacenamiento> dispositivos = List.of(
                new DiscoDuro("WD Blue 1TB", 20.0, 7200),
                new UnidadSSD("Kingston NVMe", 10.0, 3500),
                new MemoriaUSB("Kingston DataTraveler", 4.0, "USB 3.2")
        );

        for (DispositivoAlmacenamiento disp : dispositivos) {
            System.out.println("==========================================");
            disp.escribirDatos("Backup_POO_Java.zip", 3.0);
            // Prueba de desbordamiento en la memoria USB de 4 GB
            disp.escribirDatos("ISO_Sistema_Pesado.iso", 2.5);
            System.out.println("  Lectura -> " + disp.leerDatos());
        }
    }
}