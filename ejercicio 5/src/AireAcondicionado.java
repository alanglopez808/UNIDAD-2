public class AireAcondicionado extends DispositivoInteligente {
    private String temperatura;

    public AireAcondicionado(String nombre, boolean conectado) {
        super(nombre, conectado);
        this.temperatura = "24°C";
    }

    @Override
    public void configurar(String parametro) {
        if (!isConectado()) {
            System.out.println("[" + getNombre() + "] No se puede configurar: está desconectado.");
            return;
        }
        if (parametro != null && !parametro.isBlank()) {
            this.temperatura = parametro;
            setConfiguracionActual(parametro);
            if (!isEncendido()) {
                setEncendido(true);
            }
            System.out.println("[" + getNombre() + "] Encendido en modo nocturno a " + this.temperatura);
        }
    }

    @Override
    public void aplicarModoNoche() {
        if (!isConectado()) {
            System.out.println("[" + getNombre() + "] Omitido en modo noche: desconectado.");
            return;
        }
        configurar("22°C - Silencioso");
    }
}