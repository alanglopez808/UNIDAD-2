import java.util.List;

public class Main {
    public static void main(String[] args) {
        Impresor laser = new ImpresoraLaser("HP LaserJet Pro M404", 1200, 20);
        Impresor tinta = new ImpresoraTinta("Epson EcoTank L3250", 5760, 40, 0);

        List<Impresor> impresoras = List.of(laser, tinta);

        System.out.println("=== Estado inicial ===");
        for (Impresor imp : impresoras) {
            imp.mostrarEstado();
        }

        System.out.println("\n=== Pruebas de impresión ===");
        laser.imprimirDocumento("Presupuesto_Anual.pdf");
        laser.imprimirDocumento("Contrato_Proveedor.pdf"); // Falla por tóner insuficiente (5% < 15%)

        tinta.imprimirDocumento("Folleto_Promo.png"); // Falla por cartucho de color agotado (0%)

        System.out.println("\n=== Estado final ===");
        for (Impresor imp : impresoras) {
            imp.mostrarEstado();
        }
    }
}