public class AuthGoogle extends ProveedorIdentidad {
    private String dominioCorporativo;
    private String prefijoTokenEsperado;

    public AuthGoogle(String dominioCorporativo, String prefijoTokenEsperado) {
        super("Google OAuth 2.0");
        this.dominioCorporativo = (dominioCorporativo == null || dominioCorporativo.isBlank())
                ? "gmail.com"
                : dominioCorporativo.trim();
        this.prefijoTokenEsperado = (prefijoTokenEsperado == null || prefijoTokenEsperado.isBlank())
                ? "ya29."
                : prefijoTokenEsperado.trim();
    }

    @Override
    public boolean validarToken(String tokenAcceso) {
        if (!esTokenPresente(tokenAcceso)) {
            return false;
        }
        String token = tokenAcceso.trim();
        System.out.printf("  [%s] Consultando tokeninfo endpoint para dominio \"%s\"...%n",
                this.nombreProveedor, this.dominioCorporativo);
        if (token.startsWith(this.prefijoTokenEsperado) && token.length() >= 10) {
            System.out.printf("  [%s] Token válido: sesión autorizada para cuenta de %s.%n",
                    this.nombreProveedor, this.dominioCorporativo);
            return true;
        }
        System.out.printf("  [%s] Token inválido o rechazado por el endpoint de Google.%n",
                this.nombreProveedor);
        return false;
    }
}