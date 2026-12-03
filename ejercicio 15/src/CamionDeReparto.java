import java.util.ArrayList;
import java.util.List;

public class CamionDeReparto {
    private String patente;
    private String zonaRuta;
    private boolean enCirculacion;
    private List<Paquete> paquetesAsignados;

    public CamionDeReparto(String patente, String zonaRuta, boolean enCirculacion) {
        this.patente = (patente == null || patente.isBlank()) ? "AA000AA" : patente.trim().toUpperCase();
        this.zonaRuta = (zonaRuta == null || zonaRuta.isBlank()) ? "Ruta General" : zonaRuta.trim();
        this.enCirculacion = enCirculacion;
        this.paquetesAsignados = new ArrayList<>();
    }

    public String getPatente() {
        return patente;
    }

    public String getZonaRuta() {
        return zonaRuta;
    }

    public boolean isEnCirculacion() {
        return enCirculacion;
    }

    public List<Paquete> getPaquetesAsignados() {
        return paquetesAsignados;
    }

    public void asignarPaquete(Paquete paquete) {
        if (paquete != null) {
            this.paquetesAsignados.add(paquete);
        }
    }

    public boolean actualizarEstadoPaquete(String codigoPaquete, String nuevoEstado) {
        if (codigoPaquete == null || codigoPaquete.isBlank()) {
            return false;
        }
        for (Paquete p : this.paquetesAsignados) {
            if (p.getCodigo().equalsIgnoreCase(codigoPaquete.trim())) {
                boolean actualizado = p.cambiarEstado(nuevoEstado);
                if (actualizado) {
                    System.out.println("  [Camión " + this.patente + "] Paquete " + p.getCodigo()
                            + " (" + p.getDestino() + ") -> nuevo estado: " + p.getEstadoActual() + ".");
                } else {
                    System.out.println("  [Camión " + this.patente + "] Estado inválido \""
                            + nuevoEstado + "\" para paquete " + p.getCodigo() + ".");
                }
                return actualizado;
            }
        }
        return false;
    }

    public int actualizarTodosLosPaquetes(String nuevoEstado) {
        int actualizados = 0;
        for (Paquete p : this.paquetesAsignados) {
            if (actualizarEstadoPaquete(p.getCodigo(), nuevoEstado)) {
                actualizados++;
            }
        }
        return actualizados;
    }

    public void mostrarCarga() {
        System.out.println("Camión " + this.patente + " | Ruta: " + this.zonaRuta
                + " | En circulación: " + (this.enCirculacion ? "Sí" : "No"));
        if (this.paquetesAsignados.isEmpty()) {
            System.out.println("  (Sin paquetes asignados)");
            return;
        }
        for (Paquete p : this.paquetesAsignados) {
            System.out.println("  - " + p);
        }
    }
}