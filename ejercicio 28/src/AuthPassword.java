import java.util.Map;

public class AuthPassword implements MetodoAutenticacion {
    private Map<String, String> usuariosClaves;
    private int maxIntentos;
    private int intentosFallidos;

    public AuthPassword(Map<String, String> usuariosClaves, int maxIntentos) {
        this.usuariosClaves = usuariosClaves;
        this.maxIntentos = Math.max(1, maxIntentos);
        this.intentosFallidos = 0;
    }

    @Override
    public String getNombreMetodo() {
        return "Usuario y Contraseña";
    }

    @Override
    public boolean autenticar(String credencialPrincipal, String credencialSecundaria) {
        if (this.intentosFallidos >= this.maxIntentos) {
            System.out.printf("  [Password] Cuenta bloqueada tras %d intentos fallidos.%n", this.maxIntentos);
            return false;
        }
        if (credencialPrincipal == null || credencialPrincipal.isBlank()
                || credencialSecundaria == null || credencialSecundaria.isBlank()) {
            this.intentosFallidos++;
            System.out.println("  [Password] Credenciales incompletas.");
            return false;
        }
        String claveEsperada = (this.usuariosClaves != null) ? this.usuariosClaves.get(credencialPrincipal.trim()) : null;
        if (claveEsperada != null && claveEsperada.equals(credencialSecundaria)) {
            this.intentosFallidos = 0;
            System.out.println("  [Password] Validación exitosa para el usuario \"" + credencialPrincipal.trim() + "\".");
            return true;
        }
        this.intentosFallidos++;
        System.out.printf("  [Password] Contraseña incorrecta para \"%s\" (intento %d/%d).%n",
                credencialPrincipal.trim(), this.intentosFallidos, this.maxIntentos);
        return false;
    }
}