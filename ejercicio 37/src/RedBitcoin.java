public class RedBitcoin implements RedBlockchain {
    private double feeSatoshisEquivalente;
    private int confirmacionesRequeridas;

    public RedBitcoin(double feeSatoshisEquivalente, int confirmacionesRequeridas) {
        this.feeSatoshisEquivalente = Math.max(0.0, feeSatoshisEquivalente);
        this.confirmacionesRequeridas = Math.max(1, confirmacionesRequeridas);
    }

    @Override
    public String getNombreRed() {
        return "Bitcoin (BTC)";
    }

    @Override
    public boolean esDireccionValida(String direccionWallet) {
        if (direccionWallet == null) {
            return false;
        }
        String dir = direccionWallet.trim();
        boolean legacyOrSegwit = (dir.startsWith("1") || dir.startsWith("3")) && dir.length() >= 25 && dir.length() <= 34;
        boolean bech32 = dir.toLowerCase().startsWith("bc1") && dir.length() >= 26 && dir.length() <= 62;
        return legacyOrSegwit || bech32;
    }

    @Override
    public double verificarSaldo(String direccionWallet) {
        if (!esDireccionValida(direccionWallet)) {
            System.out.printf("  [Bitcoin] Dirección inválida para consulta de saldo: \"%s\".%n", direccionWallet);
            return -1.0;
        }
        double saldoSimulado = direccionWallet.trim().startsWith("bc1") ? 1.4500 : 0.6250;
        System.out.printf("  [Bitcoin] Saldo verificado en %s: %.4f BTC.%n", direccionWallet.trim(), saldoSimulado);
        return saldoSimulado;
    }

    @Override
    public boolean ejecutarTransaccion(String origen, String destino, double monto) {
        if (!esDireccionValida(origen) || !esDireccionValida(destino)) {
            System.out.printf("  [Bitcoin] Transacción rechazada: dirección de origen (\"%s\") o destino (\"%s\") inválida.%n",
                    origen, destino);
            return false;
        }
        if (origen.trim().equalsIgnoreCase(destino.trim())) {
            System.out.println("  [Bitcoin] Transacción rechazada: la wallet de origen y destino no pueden ser iguales.");
            return false;
        }
        if (monto <= 0.0) {
            System.out.printf("  [Bitcoin] Transacción rechazada: monto inválido (%.4f BTC).%n", monto);
            return false;
        }
        double saldoDisponible = verificarSaldo(origen);
        double costoTotal = monto + this.feeSatoshisEquivalente;
        if (saldoDisponible < costoTotal) {
            System.out.printf("  [Bitcoin] Fondos insuficientes: se requieren %.4f BTC (incluye fee %.4f BTC).%n",
                    costoTotal, this.feeSatoshisEquivalente);
            return false;
        }
        System.out.printf("  [Bitcoin] Firmando UTXO y difundiendo tx de %.4f BTC (fee: %.4f BTC, %d confirmaciones)...%n",
                monto, this.feeSatoshisEquivalente, this.confirmacionesRequeridas);
        System.out.printf("  [Bitcoin] Confirmada en bloque: %s -> %s (%.4f BTC).%n",
                origen.trim(), destino.trim(), monto);
        return true;
    }
}