import java.util.ArrayList;
import java.util.List;

public class SalaCine {
    private String nombreSala;
    private String peliculaActual;
    private List<Butaca> butacas;

    public SalaCine(String nombreSala, String peliculaActual) {
        this.nombreSala = (nombreSala == null || nombreSala.isBlank()) ? "Sala 1" : nombreSala.trim();
        this.peliculaActual = (peliculaActual == null || peliculaActual.isBlank())
                ? "Función General"
                : peliculaActual.trim();
        this.butacas = new ArrayList<>();
    }

    public void agregarButaca(Butaca butaca) {
        if (butaca != null) {
            this.butacas.add(butaca);
        }
    }

    public String getNombreSala() {
        return nombreSala;
    }

    public String getPeliculaActual() {
        return peliculaActual;
    }

    private Butaca buscarButaca(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return null;
        }
        String buscado = codigo.trim().toUpperCase();
        for (Butaca b : this.butacas) {
            if (b.getCodigo().equalsIgnoreCase(buscado)) {
                return b;
            }
        }
        return null;
    }

    public boolean bloquearButacas(List<String> codigosButacas) {
        if (codigosButacas == null || codigosButacas.isEmpty()) {
            System.out.println("[" + this.nombreSala + "] No se recibieron códigos de butacas para bloquear.");
            return false;
        }

        // Primera pasada: verificar existencia y disponibilidad de todas las butacas solicitadas
        for (String codigo : codigosButacas) {
            Butaca butaca = buscarButaca(codigo);
            if (butaca == null) {
                System.out.println("[" + this.nombreSala + "] Reserva rechazada: la butaca \""
                        + codigo + "\" no existe en la sala.");
                return false;
            }
            if (butaca.isOcupada()) {
                System.out.println("[" + this.nombreSala + "] Reserva rechazada: la butaca "
                        + butaca.getCodigo() + " ya se encuentra ocupada.");
                return false;
            }
        }

        // Segunda pasada: ocupar todas las butacas validadas
        for (String codigo : codigosButacas) {
            Butaca butaca = buscarButaca(codigo);
            butaca.ocupar();
        }

        System.out.println("[" + this.nombreSala + "] Butacas bloqueadas con éxito: "
                + String.join(", ", codigosButacas) + ".");
        return true;
    }

    public void mostrarEstadoSala() {
        System.out.println("=== Estado de " + this.nombreSala + " | Película: \"" + this.peliculaActual + "\" ===");
        for (Butaca b : this.butacas) {
            String estado = b.isOcupada() ? "[OCUPADA]" : "[LIBRE]";
            System.out.println("  Butaca " + b.getCodigo() + " -> " + estado);
        }
    }
}