import java.util.Map;

public class AuthBiometrica implements MetodoAutenticacion {
    private Map<String, String> huellasRegistradas;
    private boolean lectorActivo;

    public AuthBiometrica(Map<String, String> huellasRegistradas, boolean lectorActivo) {
        this.huellasRegistradas = huellasRegistradas;
        this.lectorActivo = lectorActivo;
    }

    @Override
    public String getNombreMetodo() {
        return "Biometría (Huella)";
    }

    @Override
    public boolean autenticar(String credencialPrincipal, String credencialSecundaria) {
        if (!this.lectorActivo) {
            System.out.println("  [Biometría] Sensor biométrico inactivo o desconectado.");
            return false;
        }
        if (credencialPrincipal == null || credencialPrincipal.isBlank()
                || credencialSecundaria == null || credencialSecundaria.isBlank()) {
            System.out.println("  [Biometría] Usuario o muestra de huella no detectada.");
            return false;
        }
        String huellaEsperada = (this.huellasRegistradas != null)
                ? this.huellasRegistradas.get(credencialPrincipal.trim())
                : null;
        if (huellaEsperada != null && huellaEsperada.equalsIgnoreCase(credencialSecundaria.trim())) {
            System.out.println("  [Biometría] Huella verificada para \"" + credencialPrincipal.trim() + "\".");
            return true;
        }
        System.out.println("  [Biometría] Huella no coincide con el registro de \"" + credencialPrincipal.trim() + "\".");
        return false;
    }
}
