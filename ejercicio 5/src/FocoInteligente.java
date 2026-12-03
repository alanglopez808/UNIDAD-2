public class FocoInteligente extends DispositivoInteligente {
    private int brillo;

    public FocoInteligente(String nombre, boolean conectado) {
        super(nombre, conectado);
        this.brillo = 100;
    }

    @Override
    public void configurar(String parametro) {
        if (!isConectado()) {
            System.out.println("[" + getNombre() + "] No se puede configurar: está desconectado.");
            return;
        }
        if (parametro == null || parametro.isBlank()) {
            return;
        }
        setConfiguracionActual(parametro);
        if (parametro.toLowerCase().contains("bajo") || parametro.contains("10%")) {
            this.brillo = 10;
        } else if (parametro.contains("50%")) {
            this.brillo = 50;
        } else {
            this.brillo = 100;
        }
        System.out.println("[" + getNombre() + "] Modo: " + getConfiguracionActual() + " | Brillo: " + this.brillo + "%");
    }

    @Override
    public void aplicarModoNoche() {
        if (!isConectado()) {
            System.out.println("[" + getNombre() + "] Omitido en modo noche: desconectado.");
            return;
        }
        apagar();
    }
}