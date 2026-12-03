import java.util.List;

public class Main {
    private record Despacho(String codigo, EstrategiaEnvio estrategia, double pesoKg, double distanciaKm) {}

    public static void main(String[] args) {
        List<Despacho> despachos = List.of(
                new Despacho("ENV-101", new EnvioEstandar(1500.0, 250.0, 12.0), 4.5, 180.0),
                new Despacho("ENV-102", new EnvioExpresoAereo(4500.0, 950.0, 28.0, 0.15), 3.0, 1200.0),
                new Despacho("ENV-103", new EnvioMaritimo(8000.0, 180.0, 6.5, 3500.0), 120.0, 2500.0),
                new Despacho("ENV-104", new EnvioEstandar(1500.0, 250.0, 12.0), -2.0, 100.0),
                new Despacho("ENV-105", new EnvioExpresoAereo(4500.0, 950.0, 28.0, 0.15), 2.0, -50.0)
        );

        System.out.println("=== Sistema de Cálculo de Costos de Envíos ===");
        for (Despacho d : despachos) {
            System.out.println("--------------------------------------------------");
            System.out.printf("Despacho %s | %.2f kg | %.2f km | %s%n",
                    d.codigo(), d.pesoKg(), d.distanciaKm(), d.estrategia().getNombreModalidad());
            double costo = d.estrategia().calcularCosto(d.pesoKg(), d.distanciaKm());
            if (costo >= 0.0) {
                System.out.printf("  Costo total calculado: $%.2f%n", costo);
            } else {
                System.out.println("  Estado: envío no cotizado por datos inválidos.");
            }
        }
    }
}