public class SensorPerimetral {
    private String idSensor;
    private String tipoSensor;
    private String idZona;
    private CentralMonitoreo central;

    public SensorPerimetral(String idSensor, String tipoSensor, String idZona, CentralMonitoreo central) {
        this.idSensor = (idSensor == null || idSensor.isBlank()) ? "SP-01" : idSensor.trim();
        this.tipoSensor = (tipoSensor == null || tipoSensor.isBlank()) ? "Barrera Infrarroja" : tipoSensor.trim();
        this.idZona = (idZona == null || idZona.isBlank()) ? "PERIMETRO-NORTE" : idZona.trim().toUpperCase();
        this.central = central;
    }

    public void detectarMovimiento() {
        System.out.println("[" + this.idSensor + " | " + this.idZona + "] Movimiento detectado por " + this.tipoSensor + ".");
        if (this.central == null) {
            System.out.println("[" + this.idSensor + "] Advertencia: sin central de monitoreo vinculada.");
            return;
        }
        Alerta alerta = new Alerta(this.idZona, this.tipoSensor);
        this.central.procesarAlerta(alerta);
    }
}