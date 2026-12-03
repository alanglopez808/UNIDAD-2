import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Alerta {
    private String idZona;
    private String tipoSensor;
    private String marcaTemporal;

    public Alerta(String idZona, String tipoSensor) {
        this.idZona = (idZona == null || idZona.isBlank()) ? "ZONA-00" : idZona.trim().toUpperCase();
        this.tipoSensor = (tipoSensor == null || tipoSensor.isBlank()) ? "Sensor Perimetral" : tipoSensor.trim();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.marcaTemporal = LocalDateTime.now().format(formatter);
    }

    public String getIdZona() {
        return idZona;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public String getMarcaTemporal() {
        return marcaTemporal;
    }

    @Override
    public String toString() {
        return "[" + marcaTemporal + "] Zona: " + idZona + " | Sensor: " + tipoSensor;
    }
}