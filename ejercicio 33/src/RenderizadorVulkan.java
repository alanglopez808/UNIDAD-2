public class RenderizadorVulkan implements MotorGrafico {
    private String apiVersion;
    private boolean contextoActivo;
    private int mallasDibujadas;

    public RenderizadorVulkan(String apiVersion) {
        this.apiVersion = (apiVersion == null || apiVersion.isBlank()) ? "Vulkan 1.3" : apiVersion.trim();
        this.contextoActivo = false;
        this.mallasDibujadas = 0;
    }

    @Override
    public String getNombreApi() {
        return this.apiVersion;
    }

    @Override
    public boolean isContextoActivo() {
        return this.contextoActivo;
    }

    @Override
    public boolean inicializarContexto() {
        if (this.contextoActivo) {
            System.out.printf("  [Vulkan] Instancia y cola gráfica ya activas (%s).%n", this.apiVersion);
            return true;
        }
        this.contextoActivo = true;
        this.mallasDibujadas = 0;
        System.out.printf("  [Vulkan] Instancia %s y command buffer listos.%n", this.apiVersion);
        return true;
    }

    @Override
    public boolean dibujarMalla(String nombreMalla) {
        if (!this.contextoActivo) {
            System.out.printf("  [Vulkan] Error al dibujar \"%s\": el contexto Vulkan no está inicializado.%n",
                    nombreMalla);
            return false;
        }
        if (nombreMalla == null || nombreMalla.isBlank()) {
            System.out.println("  [Vulkan] Aviso: nombre de malla vacío.");
            return false;
        }
        this.mallasDibujadas++;
        System.out.printf("  [Vulkan] vkCmdDrawIndexed -> Enviando malla \"%s\" al command buffer (#%d).%n",
                nombreMalla.trim(), this.mallasDibujadas);
        return true;
    }

    @Override
    public void liberarRecursos() {
        if (!this.contextoActivo) {
            System.out.println("  [Vulkan] No hay command buffers o memoria de dispositivo para liberar.");
            return;
        }
        System.out.printf("  [Vulkan] Esperando idle de GPU y liberando memoria (%d malla(s) procesada(s)).%n",
                this.mallasDibujadas);
        this.contextoActivo = false;
        this.mallasDibujadas = 0;
    }
}