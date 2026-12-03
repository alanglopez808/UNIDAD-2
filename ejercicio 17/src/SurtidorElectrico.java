public class SurtidorElectrico {
    private String idSurtidor;
    private double potenciaKw;

    public SurtidorElectrico(String idSurtidor, double potenciaKw) {
        this.idSurtidor = (idSurtidor == null || idSurtidor.isBlank()) ? "SURT-01" : idSurtidor.trim().toUpperCase();
        this.potenciaKw = Math.max(1.0, potenciaKw);
    }

    public void iniciarCarga(VehiculoElectrico vehiculo, int minutos) {
        if (vehiculo == null) {
            System.out.println("[Surtidor " + this.idSurtidor + "] Error: no hay un vehículo conectado.");
            return;
        }
        if (minutos <= 0) {
            System.out.println("[Surtidor " + this.idSurtidor + "] Duración inválida: los minutos deben ser mayores a 0.");
            return;
        }

        System.out.printf("[Surtidor %s] Conectado a %s (%.1f%% de %.1f kWh) | Potencia: %.1f kW%n",
                this.idSurtidor,
                vehiculo.getModelo(),
                vehiculo.getPorcentajeCarga(),
                vehiculo.getCapacidadBateria(),
                this.potenciaKw);

        if (vehiculo.estaLleno()) {
            System.out.println("[Surtidor " + this.idSurtidor + "] La batería ya está al 100.0%. Carga no requerida.");
            return;
        }

        // Paso de simulación de 10 minutos para mostrar progreso claro en consola
        int bloqueMinutos = 10;
        int minutosRestantes = minutos;
        int ciclo = 1;

        while (minutosRestantes > 0) {
            int tramo = Math.min(bloqueMinutos, minutosRestantes);
            double kwhAEnviar = this.potenciaKw * (tramo / 60.0);
            double kwhRecibidos = vehiculo.recibirCarga(kwhAEnviar);

            System.out.printf("[Ciclo %d | +%d min] Enviados %.2f kWh -> %s en %.1f%% (%.2f / %.1f kWh)%n",
                    ciclo,
                    tramo,
                    kwhRecibidos,
                    vehiculo.getModelo(),
                    vehiculo.getPorcentajeCarga(),
                    vehiculo.getNivelActual(),
                    vehiculo.getCapacidadBateria());

            if (vehiculo.estaLleno()) {
                System.out.println("[Surtidor " + this.idSurtidor
                        + "] Batería al 100.0%: carga detenida automáticamente.");
                break;
            }

            minutosRestantes -= tramo;
            ciclo++;
        }

        System.out.printf("[Surtidor %s] Sesión finalizada para %s -> Nivel final: %.1f%% (%.2f kWh).%n",
                this.idSurtidor,
                vehiculo.getModelo(),
                vehiculo.getPorcentajeCarga(),
                vehiculo.getNivelActual());
    }
}