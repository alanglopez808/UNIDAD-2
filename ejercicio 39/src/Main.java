import java.util.List;

public class Main {
    public static void main(String[] args) {
        EscanerLaser escaner = new EscanerLaser(
                "Datalogic QuickScan QD2590",
                true,
                List.of("7790001001014", "ABC-NO-BARRA", "7790002002028")
        );

        CamaraQR camaraQr = new CamaraQR(
                "2D Omni Imager",
                true,
                List.of("QR-COMBO-01", "   ", "QR-ENVIO-99")
        );

        PuntoVenta caja = new PuntoVenta("CAJA-MOSTRADOR-1", escaner);

        System.out.println("=== Simulación de Punto de Venta con Lectores Ópticos ===");
        System.out.println("--------------------------------------------------");
        caja.procesarSiguienteArticulo();

        System.out.println("--------------------------------------------------");
        caja.procesarSiguienteArticulo();

        System.out.println("--------------------------------------------------");
        caja.procesarSiguienteArticulo();

        System.out.println("--------------------------------------------------");
        caja.cambiarLector(camaraQr);
        caja.procesarSiguienteArticulo();

        System.out.println("--------------------------------------------------");
        caja.procesarSiguienteArticulo();

        System.out.println("--------------------------------------------------");
        caja.procesarSiguienteArticulo();
    }
}