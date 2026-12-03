public class CajaRegistradora {
    private String idCaja;
    private ImpresoraFiscal impresora;

    public CajaRegistradora(String idCaja, ImpresoraFiscal impresora) {
        this.idCaja = (idCaja == null || idCaja.isBlank()) ? "CAJA-01" : idCaja.trim().toUpperCase();
        this.impresora = impresora;
    }

    public void cerrarVenta(Factura factura) {
        if (factura == null) {
            System.out.println("[Caja " + this.idCaja + "] No se puede cerrar la venta: factura nula.");
            return;
        }
        System.out.printf("[Caja %s] Cerrando venta de factura %s para %s (Total: $%.2f)...%n",
                this.idCaja, factura.getNumero(), factura.getCliente(), factura.calcularTotal());

        if (this.impresora == null) {
            System.out.println("[Caja " + this.idCaja + "] Advertencia: sin impresora fiscal asignada.");
            return;
        }

        this.impresora.imprimirDocumento(factura);
    }
}