public class ReporteHTML implements GeneradorReporte {
    private String temaVisual;

    public ReporteHTML(String temaVisual) {
        this.temaVisual = (temaVisual == null || temaVisual.isBlank()) ? "claro" : temaVisual.trim().toLowerCase();
    }

    @Override
    public String getNombreFormato() {
        return "HTML (.html)";
    }

    @Override
    public void exportar(String contenido) {
        String cuerpo = (contenido == null || contenido.isBlank()) ? "Sin datos" : contenido.trim();
        System.out.println("  [HTML | Tema: " + this.temaVisual + "]");
        System.out.println("  <!DOCTYPE html><html data-theme=\"" + this.temaVisual + "\"><body>");
        System.out.println("    <section class=\"reporte\">" + cuerpo + "</section>");
        System.out.println("  </body></html>");
    }
}