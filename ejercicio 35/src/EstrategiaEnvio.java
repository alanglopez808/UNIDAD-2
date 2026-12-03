public abstract class EstrategiaEnvio {
    private String nombreModalidad;
    protected double tarifaBase;

    public EstrategiaEnvio(String nombreModalidad, double tarifaBase) {
        this.nombreModalidad = (nombreModalidad == null || nombreModalidad.isBlank())
                ? "Envío Logístico"
                : nombreModalidad.trim();
        this.tarifaBase = Math.max(0.0, tarifaBase);
    }

    public String getNombreModalidad() {
        return nombreModalidad;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    protected boolean validarParametros(double pesoKg, double distanciaKm) {
        if (pesoKg <= 0.0) {
            System.out.printf("  [%s] Cálculo rechazado: el peso (%.2f kg) debe ser mayor a 0.%n",
                    this.nombreModalidad, pesoKg);
            return false;
        }
        if (distanciaKm < 0.0) {
            System.out.printf("  [%s] Cálculo rechazado: la distancia (%.2f km) no puede ser menor a 0.%n",
                    this.nombreModalidad, distanciaKm);
            return false;
        }
        return true;
    }

    public abstract double calcularCosto(double pesoKg, double distanciaKm);
}