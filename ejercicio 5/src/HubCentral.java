import java.util.ArrayList;
import java.util.List;

public class HubCentral {
    private String nombreHub;
    private List<DispositivoInteligente> dispositivos;

    public HubCentral(String nombreHub) {
        this.nombreHub = (nombreHub == null || nombreHub.isBlank()) ? "HubCentral" : nombreHub;
        this.dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(DispositivoInteligente dispositivo) {
        if (dispositivo != null) {
            this.dispositivos.add(dispositivo);
        }
    }

    public void activarModoNoche() {
        System.out.println("=== [" + this.nombreHub + "] Activando MODO NOCHE ===");
        int alcanzados = 0;
        int desconectados = 0;

        for (DispositivoInteligente d : this.dispositivos) {
            if (!d.isConectado()) {
                desconectados++;
                System.out.println("[HubCentral] Aviso: \"" + d.getNombre() + "\" está desconectado. No se envía comando.");
                continue;
            }
            d.aplicarModoNoche();
            alcanzados++;
        }

        System.out.println("=== Reporte Modo Noche -> Comandos enviados: " + alcanzados
                + " | Desconectados omitidos: " + desconectados + " ===");
    }
}