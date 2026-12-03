public class RenderizadorDirectX implements MotorGrafico {
    private String nivelCaracteristicas;
    private boolean contextoActivo;
    private int mallasDibujadas;

    public RenderizadorDirectX(String nivelCaracteristicas) {
        this.nivelCaracteristicas = (nivelCaracteristicas == null || nivelCaracteristicas.isBlank())
                ? "DirectX 12 Ultimate"
                : nivelCaracteristicas.trim();
        this.contextoActivo = false;
        this.mallasDibujadas = 0;
    }

    @Override
    public String getNombreApi() {
        return this.nivelCaracteristicas;
    }

    @Override
    public boolean isContextoActivo() {
        return this.contextoActivo;
    }

    @Override
    public boolean inicializarContexto() {
        if (this.contextoActivo) {
            System.out.printf("  [DirectX] Device y swap chain ya listos (%s).%n", this.nivelCaracteristicas);
            return true;
        }
        this.contextoActivo = true;
        this.mallasDibujadas = 0;
        System.out.printf("  [DirectX] Device creado y swap chain inicializada en %s.%n", this.nivelCaracteristicas);
        return true;
    }

    @Override
    public boolean dibujarMalla(String nombreMalla) {
        if (!this.contextoActivo) {
            System.out.printf("  [DirectX] Error al dibujar \"%s\": falta inicializar el contexto/device.%n",
                    nombreMalla);
            return false;
        }
        if (nombreMalla == null || nombreMalla.isBlank()) {
            System.out.println("  [DirectX] Aviso: malla sin nombre, no se envía al command list.");
            return false;
        }
        this.mallasDibujadas++;
        System.out.printf("  [DirectX] DrawIndexedInstanced -> Dibujando malla \"%s\" (frame mesh #%d).%n",
                nombreMalla.trim(), this.mallasDibujadas);
        return true;
    }

    @Override
    public void liberarRecursos() {
        if (!this.contextoActivo) {
            System.out.println("  [DirectX] Contexto ya liberado previamente.");
            return;
        }
        System.out.printf("  [DirectX] Cerrando command list y liberando %d recurso(s) de malla.%n",
                this.mallasDibujadas);
        this.contextoActivo = false;
        this.mallasDibujadas = 0;
    }
}