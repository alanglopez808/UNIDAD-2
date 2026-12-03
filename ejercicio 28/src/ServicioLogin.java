public class ServicioLogin {
    private String sistema;
    private MetodoAutenticacion metodoActual;

    public ServicioLogin(String sistema, MetodoAutenticacion metodoActual) {
        this.sistema = (sistema == null || sistema.isBlank()) ? "Portal" : sistema.trim();
        this.metodoActual = metodoActual;
    }

    public void setMetodoAutenticacion(MetodoAutenticacion nuevoMetodo) {
        this.metodoActual = nuevoMetodo;
        String nombre = (nuevoMetodo != null) ? nuevoMetodo.getNombreMetodo() : "Ninguno";
        System.out.println("[" + this.sistema + "] Método de login cambiado a -> " + nombre);
    }

    public boolean iniciarSesion(String usuario, String credencialSecundaria) {
        System.out.printf("[%s] Intento de acceso para \"%s\" vía %s...%n",
                this.sistema, usuario, (this.metodoActual != null ? this.metodoActual.getNombreMetodo() : "Sin método"));
        if (this.metodoActual == null) {
            System.out.println("  [ACCESO DENEGADO] No hay un método de autenticación configurado.");
            return false;
        }
        boolean ok = this.metodoActual.autenticar(usuario, credencialSecundaria);
        if (ok) {
            System.out.println("  [ACCESO CONCEDIDO] Sesión iniciada correctamente.");
        } else {
            System.out.println("  [ACCESO DENEGADO] No se pudo verificar la identidad.");
        }
        return ok;
    }
}