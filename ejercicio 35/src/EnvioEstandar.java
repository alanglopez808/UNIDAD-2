public class EnvioEstandar extends EstrategiaEnvio {
    private double costoPorKg;
    private double costoPorKm;

    public EnvioEstandar(double tarifaBase, double costoPorKg, double costoPorKm) {
        super("Envío Postal Estándar", tarifaBase);
        this.costoPorKg = Math.max(0.0, costoPorKg);
        this.costoPorKm = Math.max(0.0, costoPorKm);
    }

    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        if (!validarParametros(pesoKg, distanciaKm)) {
            return -1.0;
        }
        return this.tarifaBase + (pesoKg * this.costoPorKg) + (distanciaKm * this.costoPorKm);
    }
}