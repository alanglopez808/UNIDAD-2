public class Main {
    public static void main(String[] args) {
        EstacionMeteorologica estacion = new EstacionMeteorologica("Estación Campo Santa Rosa");

        Sensor sensorTemp = new Sensor("T-01", "temperatura", "°C", 14.0, 32.0);
        Sensor sensorHum = new Sensor("H-01", "humedad", "%", 35.0, 85.0);
        Sensor sensorPres = new Sensor("P-01", "presion", "hPa", 995.0, 1025.0);

        estacion.agregarSensor(sensorTemp);
        estacion.agregarSensor(sensorHum);
        estacion.agregarSensor(sensorPres);

        estacion.generarReporteClimatico();
    }
}