import java.util.List;

public class Main {
    public static void main(String[] args) {
        String datosVentas = "Ventas Mensuales | Sucursal Centro: 142000 | Sucursal Este: 98500";

        GeneradorReporte pdf = new ReportePDF("Balance Operativo", 2);
        GeneradorReporte excel = new ReporteExcel("Ventas_Q4", true);
        GeneradorReporte html = new ReporteHTML("oscuro");

        SistemaGestion sistema = new SistemaGestion("ERP Central", pdf);
        sistema.procesarYExportar(datosVentas);
        System.out.println("--------------------------------------------------");

        sistema.setGeneradorReporte(excel);
        sistema.procesarYExportar(datosVentas);
        System.out.println("--------------------------------------------------");

        sistema.setGeneradorReporte(html);
        sistema.procesarYExportar(datosVentas);
        System.out.println("--------------------------------------------------");

        // Exportación directa desde una colección polimórfica
        List<GeneradorReporte> exportadores = List.of(pdf, excel, html);
        System.out.println("[Batch] Exportación rápida de resumen:");
        for (GeneradorReporte gen : exportadores) {
            gen.exportar("Resumen Diario | Estado: OK");
        }
    }
}