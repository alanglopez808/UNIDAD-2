public class PagoCriptomoneda implements ProcesadorPago {
    private String red;
    private String wallet;
    private double saldoCriptoUsd;

    public PagoCriptomoneda(String red, String wallet, double saldoCriptoUsd) {
        this.red = (red == null || red.isBlank()) ? "Polygon" : red.trim();
        this.wallet = (wallet == null || wallet.isBlank()) ? "0x0000...0000" : wallet.trim();
        this.saldoCriptoUsd = Math.max(0.0, saldoCriptoUsd);
    }

    @Override
    public String getNombreProveedor() {
        return "Cripto (" + this.red + " | " + this.wallet + ")";
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0) {
            System.out.println("  [Cripto] Monto inválido.");
            return false;
        }
        double feeRed = monto * 0.015; // 1.5% comisión de red
        double totalRequerido = monto + feeRed;
        if (totalRequerido > this.saldoCriptoUsd) {
            System.out.printf("  [Cripto %s] Rechazado: se requieren $%.2f (incl. fee $%.2f) y hay $%.2f.%n",
                    this.red, totalRequerido, feeRed, this.saldoCriptoUsd);
            return false;
        }
        this.saldoCriptoUsd -= totalRequerido;
        System.out.printf("  [Cripto %s] Confirmado en cadena (fee $%.2f) | Saldo restante: $%.2f%n",
                this.red, feeRed, this.saldoCriptoUsd);
        return true;
    }
}