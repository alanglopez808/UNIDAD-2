import java.util.List;

public class Main {
    public static void main(String[] args) {
        double montoCompraBase = 150000.0;

        List<PoliticaDescuento> politicas = List.of(
                new DescuentoLealtad(4, 0.04, 30000.0),
                new DescuentoEstacional("Liquidación de Verano", 0.25, 25000.0),
                new DescuentoVolumen(100000.0, 0.15, 40000.0)
        );

        CalculadoraPrecios calculadora = new CalculadoraPrecios("Tienda Online", politicas.get(0));

        System.out.println("=== Simulación de Descuentos Comerciales ===");
        for (PoliticaDescuento politica : politicas) {
            System.out.println("--------------------------------------------------");
            calculadora.setPoliticaActiva(politica);
            calculadora.mostrarDesglose(montoCompraBase);
        }

        System.out.println("--------------------------------------------------");
        System.out.println("  [Prueba con monto por debajo del mínimo de volumen]");
        calculadora.setPoliticaActiva(politicas.get(2));
        calculadora.mostrarDesglose(60000.0);
    }
}