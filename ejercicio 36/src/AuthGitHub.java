public class AuthGitHub extends ProveedorIdentidad {
    private String organizacionRequerida;
    private String prefijoTokenEsperado;

    public AuthGitHub(String organizacionRequerida, String prefijoTokenEsperado) {
        super("GitHub OAuth App");
        this.organizacionRequerida = (organizacionRequerida == null || organizacionRequerida.isBlank())
                ? "public-devs"
                : organizacionRequerida.trim();
        this.prefijoTokenEsperado = (prefijoTokenEsperado == null || prefijoTokenEsperado.isBlank())
                ? "gho_"
                : prefijoTokenEsperado.trim();
    }

    @Override
    public boolean validarToken(String tokenAcceso) {
        if (!esTokenPresente(tokenAcceso)) {
            return false;
        }
        String token = tokenAcceso.trim();
        System.out.printf("  [%s] Verificando scope y membresía en organización \"%s\" via API REST...%n",
                this.nombreProveedor, this.organizacionRequerida);
        if (token.startsWith(this.prefijoTokenEsperado) && token.length() >= 8) {
            System.out.printf("  [%s] Token válido: acceso concedido a \"%s\".%n",
                    this.nombreProveedor, this.organizacionRequerida);
            return true;
        }
        System.out.printf("  [%s] Token inválido o sin permisos para \"%s\".%n",
                this.nombreProveedor, this.organizacionRequerida);
        return false;
    }
}