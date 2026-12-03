public class PagoBilleteraVirtual implements ProcesadorPago {
    private String proveedor;
    private double saldoDisponible;
    private boolean cuentaVerificada;

    public PagoBilleteraVirtual(String proveedor, double saldoDisponible, boolean cuentaVerificada) {
        this.proveedor = (proveedor == null || proveedor.isBlank()) ? "Billetera Virtual" : proveedor.trim();
        this.saldoDisponible = Math.max(0.0, saldoDisponible);
        this.cuentaVerificada = cuentaVerificada;
    }

    @Override
    public String getNombreProveedor() {
        return "Billetera Virtual (" + this.proveedor + ")";
    }

    @Override
    public boolean procesarPago(double monto) {
        if (!this.cuentaVerificada) {
            System.out.println("  [" + this.proveedor + "] Rechazado: la cuenta no está verificada.");
            return false;
        }
        if (monto <= 0) {
            System.out.println("  [" + this.proveedor + "] Monto inválido.");
            return false;
        }
        if (monto > this.saldoDisponible) {
            System.out.printf("  [%s] Rechazado: saldo insuficiente ($%.2f disponibles para $%.2f).%n",
                    this.proveedor, this.saldoDisponible, monto);
            return false;
        }
        this.saldoDisponible -= monto;
        System.out.printf("  [%s] Pago instantáneo aprobado | Saldo restante: $%.2f%n",
                this.proveedor, this.saldoDisponible);
        return true;
    }
}