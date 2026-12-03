import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CamaraQR implements LectorOptico {
    private String resolucionCamara;
    private boolean iluminacionActiva;
    private final Queue<String> colaPayloadQr;

    public CamaraQR(String resolucionCamara, boolean iluminacionActiva, List<String> payloadsIniciales) {
        this.resolucionCamara = (resolucionCamara == null || resolucionCamara.isBlank())
                ? "1080p Imager"
                : resolucionCamara.trim();
        this.iluminacionActiva = iluminacionActiva;
        this.colaPayloadQr = new LinkedList<>();
        if (payloadsIniciales != null) {
            this.colaPayloadQr.addAll(payloadsIniciales);
        }
    }

    public void cargarQr(String payload) {
        if (payload != null) {
            this.colaPayloadQr.add(payload);
        }
    }

    @Override
    public String getNombreDispositivo() {
        return "Cámara QR (" + this.resolucionCamara + ")";
    }

    @Override
    public boolean isListo() {
        return true;
    }

    @Override
    public String escanearCodigo() {
        if (this.colaPayloadQr.isEmpty()) {
            System.out.printf("  [%s] No se detectó ningún código QR en el encuadre.%n", this.resolucionCamara);
            return null;
        }
        String captura = this.colaPayloadQr.poll();
        if (captura == null || captura.isBlank()) {
            System.out.printf("  [%s] Error de decodificación: QR vacío o desenfocado.%n", this.resolucionCamara);
            return null;
        }
        String limpio = captura.trim();
        System.out.printf("  [%s] Captura óptica (luz %s) decodificó QR: %s%n",
                this.resolucionCamara, this.iluminacionActiva ? "LED ON" : "AMBIENTE", limpio);
        return limpio;
    }
}