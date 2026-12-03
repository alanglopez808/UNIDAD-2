public abstract class ProveedorIdentidad {
    protected String nombreProveedor;

    public ProveedorIdentidad(String nombreProveedor) {
        this.nombreProveedor = (nombreProveedor == null || nombreProveedor.isBlank())
                ? "Proveedor OAuth"
                : nombreProveedor.trim();
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    protected boolean esTokenPresente(String tokenAcceso) {
        if (tokenAcceso == null || tokenAcceso.isBlank()) {
            System.out.printf("  [%s] Acceso rechazado: el token de acceso es nulo o está vacío.%n",
                    this.nombreProveedor);
            return false;
        }
        return true;
    }

    public abstract boolean validarToken(String tokenAcceso);
}