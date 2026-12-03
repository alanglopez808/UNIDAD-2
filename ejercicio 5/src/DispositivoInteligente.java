public class DispositivoInteligente {
    private String nombre;
    private boolean conectado;
    private boolean encendido;
    private String configuracionActual;

    public DispositivoInteligente(String nombre, boolean conectado) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Dispositivo" : nombre;
        this.conectado = conectado;
        this.encendido = false;
        this.configuracionActual = "Por defecto";
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isConectado() {
        return conectado;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public String getConfiguracionActual() {
        return configuracionActual;
    }

    public void setConectado(boolean conectado) {
        this.conectado = conectado;
    }

    protected void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    protected void setConfiguracionActual(String configuracionActual) {
        this.configuracionActual = configuracionActual;
    }

    public void encender() {
        if (!this.conectado) {
            System.out.println("[" + this.nombre + "] No se puede encender: está desconectado.");
            return;
        }
        this.encendido = true;
        System.out.println("[" + this.nombre + "] Encendido.");
    }

    public void apagar() {
        if (!this.conectado) {
            System.out.println("[" + this.nombre + "] No se puede apagar: está desconectado.");
            return;
        }
        this.encendido = false;
        System.out.println("[" + this.nombre + "] Apagado.");
    }

    public void configurar(String parametro) {
        if (!this.conectado) {
            System.out.println("[" + this.nombre + "] No se puede configurar: está desconectado.");
            return;
        }
        if (parametro != null && !parametro.isBlank()) {
            this.configuracionActual = parametro;
            System.out.println("[" + this.nombre + "] Configurado en: " + this.configuracionActual);
        }
    }

    public void aplicarModoNoche() {
        apagar();
    }
}