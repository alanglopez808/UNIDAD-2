import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class EscanerLaser implements LectorOptico {
    private String modeloLaser;
    private boolean hazActivo;
    private final Queue<String> colaCodigos;

    public EscanerLaser(String modeloLaser, boolean hazActivo, List<String> codigosIniciales) {
        this.modeloLaser = (modeloLaser == null || modeloLaser.isBlank())
                ? "Honeywell Voyager XP"
                : modeloLaser.trim();
        this.hazActivo = hazActivo;
        this.colaCodigos = new LinkedList<>();
        if (codigosIniciales != null) {
            this.colaCodigos.addAll(codigosIniciales);
        }
    }

    public void cargarCodigo(String codigo) {
        if (codigo != null) {
            this.colaCodigos.add(codigo);
        }
    }

    public void setHazActivo(boolean hazActivo) {
        this.hazActivo = hazActivo;
    }

    @Override
    public String getNombreDispositivo() {
        return "Escáner Láser (" + this.modeloLaser + ")";
    }

    @Override
    public boolean isListo() {
        return this.hazActivo;
    }

    @Override
    public String escanearCodigo() {
        if (!this.hazActivo) {
            System.out.printf("  [%s] Lectura bloqueada: el haz láser está apagado.%n", this.modeloLaser);
            return null;
        }
        if (this.colaCodigos.isEmpty()) {
            System.out.printf("  [%s] Sin código en el campo del láser.%n", this.modeloLaser);
            return null;
        }
        String lectura = this.colaCodigos.poll();
        if (lectura == null || lectura.isBlank()) {
            System.out.printf("  [%s] Lectura fallida: código de barras vacío o ilegible.%n", this.modeloLaser);
            return null;
        }
        String codigoLimpio = lectura.trim();
        if (!codigoLimpio.matches("^[0-9]{8,14}$")) {
            System.out.printf("  [%s] Lectura inválida para código de barras lineal: \"%s\".%n",
                    this.modeloLaser, codigoLimpio);
            return null;
        }
        System.out.printf("  [%s] Bip! Haz rojo leyó EAN/UPC: %s%n", this.modeloLaser, codigoLimpio);
        return codigoLimpio;
    }
}