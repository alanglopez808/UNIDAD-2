public class Main {
    public static void main(String[] args) {
        ImpresoraFiscal impresora = new ImpresoraFiscal("Epson TM-T88VI Fiscal", true);
        CajaRegistradora caja = new CajaRegistradora("CAJA-REST-01", impresora);

        Factura factura = new Factura("B-0002-00000148", "Alan López");
        factura.agregarItem(new ItemFactura("Milanesa con papas", 2, 9500.0));
        factura.agregarItem(new ItemFactura("Gaseosa línea cola", 2, 2400.0));
        factura.agregarItem(new ItemFactura("Flan casero con dulce", 1, 3800.0));

        caja.cerrarVenta(factura);
    }
}