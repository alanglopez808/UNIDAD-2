import java.util.HashMap;
import java.util.Map;

public class PuntoVenta {
    private String identificadorCaja;
    private LectorOptico lector;
    private final Map<String, String> catalogo;
    private int articulosProcesados;

    public PuntoVenta(String identificadorCaja, LectorOptico lector) {
        this.identificadorCaja = (identificadorCaja == null || identificadorCaja.isBlank())
                ? "CAJA-01"
                : identificadorCaja.trim();
        this.lector = lector;
        this.catalogo = new HashMap<>();
        this.articulosProcesados = 0;
        cargarCatalogoBase();
    }

    private void cargarCatalogoBase() {
        catalogo.put("7790001001014", "Yerba Mate Suave 1kg - $3800");
        catalogo.put("7790002002028", "Gaseosa Cola 2.25L - $2950");
        catalogo.put("QR-COMBO-01", "Promo Merienda + Bizcochuelo - $4500");
        catalogo.put("QR-ENVIO-99", "Retiro / Envío Programado - $1800");
    }

    public void cambiarLector(LectorOptico nuevoLector) {
        this.lector = nuevoLector;
        String nombre = (this.lector != null) ? this.lector.getNombreDispositivo() : "Sin lector";
        System.out.printf("[%s] Lector óptico conectado -> %s%n", this.identificadorCaja, nombre);
    }

    public boolean procesarSiguienteArticulo() {
        System.out.printf("[%s] Esperando lectura de artículo...%n", this.identificadorCaja);
        if (this.lector == null) {
            System.out.printf("  [%s] Error: no hay ningún LectorOptico asignado a la caja.%n", this.identificadorCaja);
            return false;
        }

        String codigo = this.lector.escanearCodigo();
        if (codigo == null || codigo.isBlank()) {
            System.out.printf("  [%s] Artículo no registrado: lectura nula o inválida.%n", this.identificadorCaja);
            return false;
        }

        this.articulosProcesados++;
        String descripcion = this.catalogo.getOrDefault(codigo, "Artículo genérico (" + codigo + ")");
        System.out.printf("  [%s] Detectado [%s] -> %s (Total ítems en ticket: %d)%n",
                this.identificadorCaja, codigo, descripcion, this.articulosProcesados);
        return true;
    }
}