public class AuthApple extends ProveedorIdentidad {
    private String bundleId;
    private String prefijoTokenEsperado;

    public AuthApple(String bundleId, String prefijoTokenEsperado) {
        super("Sign in with Apple");
        this.bundleId = (bundleId == null || bundleId.isBlank())
                ? "com.app.cliente"
                : bundleId.trim();
        this.prefijoTokenEsperado = (prefijoTokenEsperado == null || prefijoTokenEsperado.isBlank())
                ? "apple_id_"
                : prefijoTokenEsperado.trim();
    }

    @Override
    public boolean validarToken(String tokenAcceso) {
        if (!esTokenPresente(tokenAcceso)) {
            return false;
        }
        String token = tokenAcceso.trim();
        System.out.printf("  [%s] Validando JWT identity token para app \"%s\"...%n",
                this.nombreProveedor, this.bundleId);
        if (token.startsWith(this.prefijoTokenEsperado) && token.length() >= 12) {
            System.out.printf("  [%s] Token válido: identidad confirmada por Apple.%n",
                    this.nombreProveedor);
            return true;
        }
        System.out.printf("  [%s] Token inválido o firma no reconocida por Apple.%n",
                this.nombreProveedor);
        return false;
    }
}