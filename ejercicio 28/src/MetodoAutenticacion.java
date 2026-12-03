public interface MetodoAutenticacion {
    String getNombreMetodo();
    boolean autenticar(String credencialPrincipal, String credencialSecundaria);
}