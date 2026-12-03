import java.util.List;

public class Main {
    private record SolicitudAuth(ProveedorIdentidad proveedor, String token) {}

    public static void main(String[] args) {
        List<SolicitudAuth> solicitudes = List.of(
                new SolicitudAuth(new AuthGoogle("campus.edu", "ya29."), "ya29.a0AfH6SMBx9012"),
                new SolicitudAuth(new AuthGitHub("equipo-java", "gho_"), "gho_99887766"),
                new SolicitudAuth(new AuthApple("ar.com.portal", "apple_id_"), "apple_id_token_seguro_2026"),
                new SolicitudAuth(new AuthGoogle("campus.edu", "ya29."), "   "),
                new SolicitudAuth(new AuthGitHub("equipo-java", "gho_"), null),
                new SolicitudAuth(new AuthApple("ar.com.portal", "apple_id_"), "token_trucho")
        );

        System.out.println("=== Gateway de Autenticación Externa (OAuth) ===");
        for (SolicitudAuth sol : solicitudes) {
            System.out.println("--------------------------------------------------");
            System.out.printf("Proveedor: %s%n", sol.proveedor().getNombreProveedor());
            boolean autorizado = sol.proveedor().validarToken(sol.token());
            System.out.printf("  Estado final: %s%n", autorizado ? "AUTORIZADO" : "DENEGADO");
        }
    }
}