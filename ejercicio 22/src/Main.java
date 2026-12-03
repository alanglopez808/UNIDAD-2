 public class Main {
    public static void main(String[] args) {
        ProcesadorPago tarjeta = new PagoTarjetaCredito("4821", 85000.0, 3);
        ProcesadorPago cripto = new PagoCriptomoneda("Arbitrum", "0x9A4F...71C2", 30000.0);
        ProcesadorPago billetera = new PagoBilleteraVirtual("Billetera Digital", 45000.0, true);

        ModuloCompras tienda = new ModuloCompras("GlobalStore", tarjeta);
        tienda.realizarCompra("Teclado Mecánico", 62000.0);
        System.out.println("---");

        // Cambio dinámico a criptomonedas (monto supera saldo + fee)
        tienda.setProcesadorPago(cripto);
        tienda.realizarCompra("Monitor 27\"", 35000.0);
        System.out.println("---");

        // Cambio dinámico a billetera virtual (aprobado)
        tienda.setProcesadorPago(billetera);
        tienda.realizarCompra("Auriculares Inalámbricos", 28000.0);
    }
}