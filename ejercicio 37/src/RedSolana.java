public class RedSolana implements RedBlockchain {
    private double priorityFeeSol;
    private String cluster;

    public RedSolana(double priorityFeeSol, String cluster) {
        this.priorityFeeSol = Math.max(0.0, priorityFeeSol);
        this.cluster = (cluster == null || cluster.isBlank()) ? "mainnet-beta" : cluster.trim();
    }

    @Override
    public String getNombreRed() {
        return "Solana (" + this.cluster + ")";
    }

    @Override
    public boolean esDireccionValida(String direccionWallet) {
        if (direccionWallet == null) {
            return false;
        }
        String dir = direccionWallet.trim();
        return dir.matches("^[1-9A-HJ-NP-Za-km-z]{32,44}$");
    }

    @Override
    public double verificarSaldo(String direccionWallet) {
        if (!esDireccionValida(direccionWallet)) {
            System.out.printf("  [Solana] Public key Base58 inválida: \"%s\".%n", direccionWallet);
            return -1.0;
        }
        double saldoSol = 48.2500;
        System.out.printf("  [Solana | %s] Balance en cuenta %s: %.4f SOL.%n",
                this.cluster, direccionWallet.trim(), saldoSol);
        return saldoSol;
    }

    @Override
    public boolean ejecutarTransaccion(String origen, String destino, double monto) {
        if (!esDireccionValida(origen) || !esDireccionValida(destino)) {
            System.out.printf("  [Solana] Operación cancelada: clave pública inválida (origen=\"%s\", destino=\"%s\").%n",
                    origen, destino);
            return false;
        }
        if (origen.trim().equalsIgnoreCase(destino.trim())) {
            System.out.println("  [Solana] Operación cancelada: la cuenta origen y destino son iguales.");
            return false;
        }
        if (monto <= 0.0) {
            System.out.printf("  [Solana] Operación cancelada: monto inválido (%.4f SOL).%n", monto);
            return false;
        }
        double balance = verificarSaldo(origen);
        if (balance < monto + this.priorityFeeSol) {
            System.out.printf("  [Solana] Balance insuficiente para transferir %.4f SOL.%n", monto);
            return false;
        }
        System.out.printf("  [Solana | %s] Enviando instrucción transfer a Sealevel (priority fee: %.4f SOL)...%n",
                this.cluster, this.priorityFeeSol);
        System.out.printf("  [Solana] Slot finalizado en ~400ms: %s -> %s (%.4f SOL).%n",
                origen.trim(), destino.trim(), monto);
        return true;
    }
}