public class CajeroAutomatico {
    private String idTerminal;
    private CuentaBancaria cuentaActiva;

    public CajeroAutomatico(String idTerminal, CuentaBancaria cuentaActiva) {
        this.idTerminal = (idTerminal == null || idTerminal.isBlank()) ? "ATM-01" : idTerminal.trim().toUpperCase();
        this.cuentaActiva = cuentaActiva;
    }

    public void iniciarSesion(CuentaBancaria cuenta) {
        this.cuentaActiva = cuenta;
        System.out.println("[ATM " + this.idTerminal + "] Sesión iniciada para CBU "
                + (cuenta != null ? cuenta.getCbu() : "N/A") + ".");
    }

    public boolean extraerDinero(double monto) {
        System.out.println("[ATM " + this.idTerminal + "] Solicitando extracción de $" + monto + "...");
        if (this.cuentaActiva == null) {
            System.out.println("[ATM " + this.idTerminal + "] Operación cancelada: no hay una cuenta activa en sesión.");
            return false;
        }
        return this.cuentaActiva.debitar(monto);
    }

    public boolean depositarDinero(double monto) {
        System.out.println("[ATM " + this.idTerminal + "] Solicitando depósito de $" + monto + "...");
        if (this.cuentaActiva == null) {
            System.out.println("[ATM " + this.idTerminal + "] Operación cancelada: no hay una cuenta activa en sesión.");
            return false;
        }
        return this.cuentaActiva.acreditar(monto);
    }
}