public class ImpresoraFiscal {
    private String modelo;
    private boolean online;

    public ImpresoraFiscal(String modelo, boolean online) {
        this.modelo = (modelo == null || modelo.isBlank()) ? "Impresora Fiscal Genérica" : modelo.trim();
        this.online = online;
    }

    public void imprimirDocumento(Factura factura) {
        if (!this.online) {
            System.out.println("[" + this.modelo + "] Error: impresora fuera de línea.");
            return;
        }
        if (factura == null) {
            System.out.println("[" + this.modelo + "] Error: no se recibió una factura válida.");
            return;
        }

        System.out.println("============================================================");
        System.out.println("                 TICKET FISCAL - " + this.modelo);
        System.out.println("Factura N°: " + factura.getNumero());
        System.out.println("Cliente:    " + factura.getCliente());
        System.out.println("------------------------------------------------------------");

        if (factura.getItems().isEmpty()) {
            System.out.println("(Sin ítems cargados)");
        } else {
            for (ItemFactura item : factura.getItems()) {
                System.out.println("  " + item);
            }
        }

        System.out.println("------------------------------------------------------------");
        System.out.printf("TOTAL A PAGAR: $%.2f%n", factura.calcularTotal());
        System.out.println("============================================================");
    }
}