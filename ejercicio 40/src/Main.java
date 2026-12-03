public class Main {
    public static void main(String[] args) {
        ProveedorTasaCambio bancoCentral = new TasaBancoCentral("AR");
        ProveedorTasaCambio mercadoDigital = new TasaMercadoLibre(0.015);

        ConversorMoneda conversor = new ConversorMoneda(bancoCentral, 250.0);

        System.out.println("=== Sistema de Conversión de Divisas ===");

        System.out.println("--------------------------------------------------");
        conversor.convertir("USD", "ARS");

        System.out.println("--------------------------------------------------");
        conversor.setProveedor(mercadoDigital);
        conversor.convertir("USD", "ARS");

        System.out.println("--------------------------------------------------");
        conversor.setMonto(150000.0);
        conversor.setProveedor(bancoCentral);
        conversor.convertir("ARS", "USD");

        System.out.println("--------------------------------------------------");
        conversor.setMonto(500.0);
        conversor.setProveedor(mercadoDigital);
        conversor.convertir("EUR", "USD");

        System.out.println("--------------------------------------------------");
        conversor.setMonto(100.0);
        conversor.setProveedor(bancoCentral);
        conversor.convertir("JPY", "ARS");
    }
}