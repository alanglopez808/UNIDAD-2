import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        MetodoAutenticacion authPass = new AuthPassword(
                Map.of("alan.lopez", "ClaveSegura123"),
                3
        );
        MetodoAutenticacion authBio = new AuthBiometrica(
                Map.of("alan.lopez", "HUELLA_PULGAR_DER_99"),
                true
        );
        MetodoAutenticacion authOAuth = new AuthTokenOAuth(
                "GitHub",
                Set.of("gho_token_valido_2026")
        );

        ServicioLogin login = new ServicioLogin("CampusApp", authPass);

        // 1. Password válido y luego incorrecto
        login.iniciarSesion("alan.lopez", "ClaveSegura123");
        login.iniciarSesion("alan.lopez", "clave_mala");
        System.out.println("--------------------------------------------------");

        // 2. Cambio a biometría (huella válida)
        login.setMetodoAutenticacion(authBio);
        login.iniciarSesion("alan.lopez", "HUELLA_PULGAR_DER_99");
        System.out.println("--------------------------------------------------");

        // 3. Cambio a OAuth (token inválido)
        login.setMetodoAutenticacion(authOAuth);
        login.iniciarSesion("alan.lopez", "gho_token_vencido");
    }
}