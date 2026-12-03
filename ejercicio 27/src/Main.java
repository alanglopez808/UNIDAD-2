import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ItemFacturable> items = List.of(
                new ProductoImportado("Placa de Video RTX", 500000.0, 0.21, 15000.0),
                new ServicioProfesional("Consultoría de Arquitectura", 180000.0, 0.12),
                new AlimentoBasico("Harina y Arroz x5kg", 24000.0, 0.05)
        );

        double totalBase = 0.0;
        double totalImpuestos = 0.0;
        double totalFinal = 0.0;

        System.out.println("=== Desglose de Facturación ===");
        for (ItemFacturable item : items) {
            item.mostrarDesglose();
            totalBase += item.getPrecioBase();
            totalImpuestos += item.calcularImpuesto();
            totalFinal += item.getPrecioFinal();
        }

        System.out.println("========================================");
        System.out.printf("Subtotal base: $%.2f | Total impuestos: $%.2f | Total a pagar: $%.2f%n",
                totalBase, totalImpuestos, totalFinal);
    }
}