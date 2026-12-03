public class Main {
    public static void main(String[] args) {
        RedBlockchain redActiva;

        System.out.println("=== Pasarela DeFi Multi-Red ===");

        // 1. Operación en Bitcoin (Bech32 válida)
        redActiva = new RedBitcoin(0.0002, 3);
        System.out.println("--------------------------------------------------");
        System.out.println("Red seleccionada: " + redActiva.getNombreRed());
        boolean okBtc = redActiva.ejecutarTransaccion(
                "bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh",
                "bc1qar0srrr7xfkvy5l643lydnw9re59gtzzwf5mdq",
                0.2500
        );
        System.out.println("  Resultado: " + (okBtc ? "COMPLETADA" : "FALLIDA"));

        // 2. Cambio dinámico a Ethereum (dirección destino inválida)
        redActiva = new RedEthereum(18.5, "Mainnet");
        System.out.println("--------------------------------------------------");
        System.out.println("Red seleccionada: " + redActiva.getNombreRed());
        boolean okEthError = redActiva.ejecutarTransaccion(
                "0x71C7656EC7ab88b098defB751B7401B5f6d8976F",
                "0xINVALIDA_123",
                0.5000
        );
        System.out.println("  Resultado: " + (okEthError ? "COMPLETADA" : "FALLIDA"));

        // 3. Operación válida en Ethereum
        System.out.println("--------------------------------------------------");
        System.out.println("Red seleccionada: " + redActiva.getNombreRed());
        boolean okEthOk = redActiva.ejecutarTransaccion(
                "0x71C7656EC7ab88b098defB751B7401B5f6d8976F",
                "0xAb5801a7D398351b8bE11C439e05C5B3259aec9B",
                0.7500
        );
        System.out.println("  Resultado: " + (okEthOk ? "COMPLETADA" : "FALLIDA"));

        // 4. Cambio dinámico a Solana
        redActiva = new RedSolana(0.0005, "mainnet-beta");
        System.out.println("--------------------------------------------------");
        System.out.println("Red seleccionada: " + redActiva.getNombreRed());
        boolean okSol = redActiva.ejecutarTransaccion(
                "9WzDXwBbmkg8ZTbNMqUxvQRAyrZzDsGYdLVL9zYtAWWM",
                "7nYB6p8V1q4K9m2R5t8W3x6Z1c4V7b9N2m5K8j3H6g4F",
                5.5000
        );
        System.out.println("  Resultado: " + (okSol ? "COMPLETADA" : "FALLIDA"));
    }
}