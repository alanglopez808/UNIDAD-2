import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> balanceMensual = List.of(
                "ACTIVO_CORRIENTE: 1850000.00",
                "PASIVO_CORRIENTE: 620000.00",
                "UTILIDAD_NETA: 430000.00"
        );
        List<String> balanceVacio = List.of();

        List<ExportadorFinanciero> exportadores = List.of(
                new ExportadorBancoCentral("BCRA-MZA", "ARS", "ISO-20022"),
                new ExportadorAgenciaTributaria("20-41234567-8", "ARS", "2026-12")
        );

        for (ExportadorFinanciero exp : exportadores) {
            System.out.println("==================================================");
            exp.exportarDatos(balanceMensual);
        }

        System.out.println("==================================================");
        System.out.println("[Prueba con lista vacía]");
        exportadores.get(0).exportarDatos(balanceVacio);
    }
}