public class Main {
    public static void main(String[] args) {
        MotorGrafico motor;

        // 1. Intento de dibujar sin inicializar contexto
        motor = new RenderizadorOpenGL("GLSL 4.60");
        System.out.println("=== Ciclo con " + motor.getNombreApi() + " ===");
        motor.dibujarMalla("Terreno_Base");
        motor.inicializarContexto();
        motor.dibujarMalla("Terreno_Base");
        motor.dibujarMalla("Personaje_Principal");
        motor.liberarRecursos();

        System.out.println();

        // 2. Cambio a DirectX
        motor = new RenderizadorDirectX("DirectX 12");
        System.out.println("=== Ciclo con " + motor.getNombreApi() + " ===");
        motor.inicializarContexto();
        motor.dibujarMalla("Escenario_Ciudad");
        motor.liberarRecursos();

        System.out.println();

        // 3. Cambio a Vulkan
        motor = new RenderizadorVulkan("Vulkan 1.3");
        System.out.println("=== Ciclo con " + motor.getNombreApi() + " ===");
        motor.inicializarContexto();
        motor.dibujarMalla("Efectos_Particulas");
        motor.dibujarMalla("Iluminacion_Global");
        motor.liberarRecursos();
        motor.liberarRecursos();
    }
}