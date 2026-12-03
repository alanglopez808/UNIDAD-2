public class RedEthereum implements RedBlockchain {
    private double gasGwei;
    private String nombreRedEvm;

    public RedEthereum(double gasGwei, String nombreRedEvm) {
        this.gasGwei = Math.max(0.1, gasGwei);
        this.nombreRedEvm = (nombreRedEvm == null || nombreRedEvm.isBlank()) ? "Ethereum Mainnet" : nombreRedEvm.trim();
    }

    @Override
    public String getNombreRed() {
        return "Ethereum (" + this.nombreRedEvm + ")";
    }

    @Override
    public boolean esDireccionValida(String direccionWallet) {
        if (direccionWallet == null) {
            return false;
        }
        String dir = direccionWallet.trim();
        return dir.matches("^0x[0-9a-fA-F]{40}$");
    }

    @Override
    public double verificarSaldo(String direccionWallet) {
        if (!esDireccionValida(direccionWallet)) {
            System.out.printf("  [Ethereum] Dirección EVM inválida (debe ser 0x + 40 hex): \"%s\".%n", direccionWallet);
            return -1.0;
        }
        double saldoEth = 3.8500;
        System.out.printf("  [Ethereum | %s] Saldo en %s: %.4f ETH.%n",
                this.nombreRedEvm, direccionWallet.trim(), saldoEth);
        return saldoEth;
    }

    @Override
    public boolean ejecutarTransaccion(String origen, String destino, double monto) {
        if (!esDireccionValida(origen) || !esDireccionValida(destino)) {
            System.out.printf("  [Ethereum] Transferencia abortada: formato de dirección inválido (origen=\"%s\", destino=\"%s\").%n",
                    origen, destino);
            return false;
        }
        if (origen.trim().equalsIgnoreCase(destino.trim())) {
            System.out.println("  [Ethereum] Transferencia abortada: origen y destino coinciden.");
            return false;
        }
        if (monto <= 0.0) {
            System.out.printf("  [Ethereum] Transferencia abortada: monto inválido (%.4f ETH).%n", monto);
            return false;
        }
        double saldoActual = verificarSaldo(origen);
        double feeEstimadoEth = (this.gasGwei * 21000) / 1_000_000_000.0;
        if (saldoActual < monto + feeEstimadoEth) {
            System.out.printf("  [Ethereum] Saldo insuficiente para cubrir %.4f ETH + gas (%.1f Gwei).%n",
                    monto, this.gasGwei);
            return false;
        }
        System.out.printf("  [Ethereum | %s] Enviando %.4f ETH a %.1f Gwei (nonce asignado, propagando al mempool)...%n",
                this.nombreRedEvm, monto, this.gasGwei);
        System.out.printf("  [Ethereum] Tx minada con éxito: %s -> %s.%n", origen.trim(), destino.trim());
        return true;
    }
}