public interface MotorGrafico {
    String getNombreApi();
    boolean isContextoActivo();
    boolean inicializarContexto();
    boolean dibujarMalla(String nombreMalla);
    void liberarRecursos();
}