public class SistemaGestion {
    private String nombreSistema;
    private GeneradorReporte generadorReporte;

    public SistemaGestion(String nombreSistema, GeneradorReporte generadorReporte) {
        this.nombreSistema = (nombreSistema == null || nombreSistema.isBlank())
                ? "Sistema de Gestión"
                : nombreSistema.trim();
        this.generadorReporte = generadorReporte;
    }

    public void setGeneradorReporte(GeneradorReporte nuevoGenerador) {
        this.generadorReporte = nuevoGenerador;
        String formato = (nuevoGenerador != null) ? nuevoGenerador.getNombreFormato() : "Ninguno";
        System.out.println("[" + this.nombreSistema + "] Formato de exportación cambiado a -> " + formato);
    }

    public void procesarYExportar(String datosCrudos) {
        System.out.println("[" + this.nombreSistema + "] Procesando información del negocio...");
        if (this.generadorReporte == null) {
            System.out.println("  Error: no hay un GeneradorReporte configurado.");
            return;
        }
        String informacionFormateada = (datosCrudos == null || datosCrudos.isBlank())
                ? "Estado: Sin registros"
                : datosCrudos.trim();
        System.out.println("[" + this.nombreSistema + "] Delegando a " + this.generadorReporte.getNombreFormato() + ":");
        this.generadorReporte.exportar(informacionFormateada);
    }
}