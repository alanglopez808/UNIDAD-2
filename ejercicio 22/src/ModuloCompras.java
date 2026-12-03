public class ModuloCompras {
    private String nombreTienda;
    private ProcesadorPago procesadorPago;

    public ModuloCompras(String nombreTienda, ProcesadorPago procesadorPago) {
        this.nombreTienda = (nombreTienda == null || nombreTienda.isBlank()) ? "Tienda Online" : nombreTienda.trim();
        this.procesadorPago = procesadorPago;
    }

    public void setProcesadorPago(ProcesadorPago nuevoProcesador) {
        this.procesadorPago = nuevoProcesador;
        String nombre = (nuevoProcesador != null) ? nuevoProcesador.getNombreProveedor() : "Ninguno";
        System.out.println("[" + this.nombreTienda + "] Pasarela activa cambiada a -> " + nombre);
    }

    public void realizarCompra(String producto, double monto) {
        System.out.printf("[%s] Compra: \"%s\" por $%.2f%n", this.nombreTienda, producto, monto);
        if (this.procesadorPago == null) {
            System.out.println("  [COMPROBANTE RECHAZADO] No hay un procesador de pago configurado.");
            return;
        }

        boolean aprobado = this.procesadorPago.procesarPago(monto);
        if (aprobado) {
            System.out.printf("  [COMPROBANTE APROBADO] %s pagado vía %s.%n",
                    producto, this.procesadorPago.getNombreProveedor());
        } else {
            System.out.printf("  [COMPROBANTE RECHAZADO] No se pudo completar \"%s\" vía %s.%n",
                    producto, this.procesadorPago.getNombreProveedor());
        }
    }
}