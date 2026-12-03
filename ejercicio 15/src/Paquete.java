import java.util.List;

public class Paquete {
    private static final List<String> ESTADOS_VALIDOS = List.of(
            "En Depósito",
            "En Tránsito",
            "Entregado"
    );

    private String codigo;
    private String destino;
    private String estadoActual;

    public Paquete(String codigo, String destino, String estadoInicial) {
        this.codigo = (codigo == null || codigo.isBlank()) ? "PKG-000" : codigo.trim().toUpperCase();
        this.destino = (destino == null || destino.isBlank()) ? "Destino sin especificar" : destino.trim();
        this.estadoActual = normalizarEstado(estadoInicial) != null
                ? normalizarEstado(estadoInicial)
                : "En Depósito";
    }

    private String normalizarEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            return null;
        }
        String limpio = estado.trim();
        for (String valido : ESTADOS_VALIDOS) {
            if (valido.equalsIgnoreCase(limpio)) {
                return valido;
            }
        }
        return null;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestino() {
        return destino;
    }

    public String getEstadoActual() {
        return estadoActual;
    }

    public boolean cambiarEstado(String nuevoEstado) {
        String estadoNormalizado = normalizarEstado(nuevoEstado);
        if (estadoNormalizado == null) {
            return false;
        }
        this.estadoActual = estadoNormalizado;
        return true;
    }

    @Override
    public String toString() {
        return codigo + " -> " + destino + " [" + estadoActual + "]";
    }
}