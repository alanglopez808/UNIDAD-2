public class Main {
    public static void main(String[] args) {
        CentralMonitoreo central = new CentralMonitoreo("Central Urbanización Los Alamos");

        SensorPerimetral sensorNorte = new SensorPerimetral("SEN-N1", "Barrera Infrarroja", "PERIMETRO-NORTE", central);
        SensorPerimetral sensorSur = new SensorPerimetral("SEN-S1", "Cámara de Movimiento", "ACCESO-SUR", central);

        sensorNorte.detectarMovimiento();
        System.out.println("---");
        sensorSur.detectarMovimiento();
        System.out.println("---");
        central.mostrarReporteAlertas();
    }
}