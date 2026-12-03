public class EnvioMaritimo extends EstrategiaEnvio {
    private double costoPorKgPesado;
    private double costoPorKmMaritimo;
    private double tarifaPuerto;

    public EnvioMaritimo(double tarifaBase, double costoPorKgPesado,
                         double costoPorKmMaritimo, double tarifaPuerto) {
        super("Transporte Marítimo de Carga Pesada", tarifaBase);
        this.costoPorKgPesado = Math.max(0.0, costoPorKgPesado);
        this.costoPorKmMaritimo = Math.max(0.0, costoPorKmMaritimo);
        this.tarifaPuerto = Math.max(0.0, tarifaPuerto);
    }

    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        if (!validarParametros(pesoKg, distanciaKm)) {
            return -1.0;
        }
        double factorVolumen = (pesoKg >= 50.0) ? 0.85 : 1.0;
        return this.tarifaBase + this.tarifaPuerto + ((pesoKg * this.costoPorKgPesado * factorVolumen)
                + (distanciaKm * this.costoPorKmMaritimo));
    }
}