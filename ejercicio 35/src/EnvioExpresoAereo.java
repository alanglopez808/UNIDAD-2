public class EnvioExpresoAereo extends EstrategiaEnvio {
    private double costoPorKgAereo;
    private double recargoDistanciaKm;
    private double recargoCombustible;

    public EnvioExpresoAereo(double tarifaBase, double costoPorKgAereo,
                             double recargoDistanciaKm, double recargoCombustible) {
        super("Envío Expreso Aéreo", tarifaBase);
        this.costoPorKgAereo = Math.max(0.0, costoPorKgAereo);
        this.recargoDistanciaKm = Math.max(0.0, recargoDistanciaKm);
        this.recargoCombustible = Math.max(0.0, recargoCombustible);
    }

    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        if (!validarParametros(pesoKg, distanciaKm)) {
            return -1.0;
        }
        double subtotal = this.tarifaBase + (pesoKg * this.costoPorKgAereo) + (distanciaKm * this.recargoDistanciaKm);
        return subtotal * (1.0 + this.recargoCombustible);
    }
}