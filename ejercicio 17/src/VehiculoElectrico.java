public class VehiculoElectrico {
    private String modelo;
    private double capacidadBateria; // en kWh
    private double nivelActual;     // en kWh

    public VehiculoElectrico(String modelo, double capacidadBateria, double nivelInicialKwh) {
        this.modelo = (modelo == null || modelo.isBlank()) ? "Vehículo Eléctrico" : modelo.trim();
        this.capacidadBateria = Math.max(1.0, capacidadBateria);
        this.nivelActual = Math.max(0.0, Math.min(nivelInicialKwh, this.capacidadBateria));
    }

    public String getModelo() {
        return modelo;
    }

    public double getCapacidadBateria() {
        return capacidadBateria;
    }

    public double getNivelActual() {
        return nivelActual;
    }

    public double getPorcentajeCarga() {
        return (this.nivelActual / this.capacidadBateria) * 100.0;
    }

    public boolean estaLleno() {
        return this.nivelActual >= this.capacidadBateria - 0.0001;
    }

    public double recibirCarga(double kwhEntregados) {
        if (kwhEntregados <= 0 || estaLleno()) {
            return 0.0;
        }
        double espacioDisponible = this.capacidadBateria - this.nivelActual;
        double cargaEfectiva = Math.min(kwhEntregados, espacioDisponible);
        this.nivelActual += cargaEfectiva;
        return cargaEfectiva;
    }
}