import java.util.Set;

public class AuthTokenOAuth implements MetodoAutenticacion {
    private String proveedor;
    private Set<String> tokensValidos;

    public AuthTokenOAuth(String proveedor, Set<String> tokensValidos) {
        this.proveedor = (proveedor == null || proveedor.isBlank()) ? "OAuth2" : proveedor.trim();
        this.tokensValidos = tokensValidos;
    }

    @Override
    public String getNombreMetodo() {
        return "OAuth (" + this.proveedor + ")";
    }

    @Override
    public boolean autenticar(String credencialPrincipal, String credencialSecundaria) {
        if (credencialPrincipal == null || credencialPrincipal.isBlank()
                || credencialSecundaria == null || credencialSecundaria.isBlank()) {
            System.out.println("  [OAuth " + this.proveedor + "] Identificador o token faltante.");
            return false;
        }
        String token = credencialSecundaria.trim();
        boolean valido = this.tokensValidos != null && this.tokensValidos.contains(token);
        if (valido) {
            System.out.printf("  [OAuth %s] Token verificado para \"%s\".%n",
                    this.proveedor, credencialPrincipal.trim());
            return true;
        }
        System.out.printf("  [OAuth %s] Token inválido o expirado para \"%s\".%n",
                this.proveedor, credencialPrincipal.trim());
        return false;
    }
}