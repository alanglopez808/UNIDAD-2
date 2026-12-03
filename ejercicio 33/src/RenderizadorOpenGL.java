public class RenderizadorOpenGL implements MotorGrafico {
    private String versionGlsl;
    private boolean contextoActivo;
    private int mallasDibujadas;

    public RenderizadorOpenGL(String versionGlsl) {
        this.versionGlsl = (versionGlsl == null || versionGlsl.isBlank()) ? "GLSL 4.60" : versionGlsl.trim();
        this.contextoActivo = false;
        this.mallasDibujadas = 0;
    }

    @Override
    public String getNombreApi() {
        return "OpenGL (" + this.versionGlsl + ")";
    }

    @Override
    public boolean isContextoActivo() {
        return this.contextoActivo;
    }

    @Override
    public boolean inicializarContexto() {
        if (this.contextoActivo) {
            System.out.printf("  [OpenGL] Contexto ya inicializado (%s).%n", this.versionGlsl);
            return true;
        }
        this.contextoActivo = true;
        this.mallasDibujadas = 0;
        System.out.printf("  [OpenGL] Contexto de ventana creado y shaders %s compilados.%n", this.versionGlsl);
        return true;
    }

    @Override
    public boolean dibujarMalla(String nombreMalla) {
        if (!this.contextoActivo) {
            System.out.printf("  [OpenGL] Error al dibujar \"%s\": el contexto gráfico no está inicializado.%n",
                    nombreMalla);
            return false;
        }
        if (nombreMalla == null || nombreMalla.isBlank()) {
            System.out.println("  [OpenGL] Aviso: nombre de malla vacío, se omite el draw call.");
            return false;
        }
        this.mallasDibujadas++;
        System.out.printf("  [OpenGL] glDrawElements -> Renderizando malla \"%s\" (draw call #%d).%n",
                nombreMalla.trim(), this.mallasDibujadas);
        return true;
    }

    @Override
    public void liberarRecursos() {
        if (!this.contextoActivo) {
            System.out.println("  [OpenGL] No hay buffers o VAO activos para liberar.");
            return;
        }
        System.out.printf("  [OpenGL] Destruyendo %d draw call(s) en cola y liberando VBO/VAO/contexto.%n",
                this.mallasDibujadas);
        this.contextoActivo = false;
        this.mallasDibujadas = 0;
    }
}