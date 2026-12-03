public class ReportePDF implements GeneradorReporte {
    private String tituloDocumento;
    private int totalPaginas;

    public ReportePDF(String tituloDocumento, int totalPaginas) {
        this.tituloDocumento = (tituloDocumento == null || tituloDocumento.isBlank())
                ? "Reporte General"
                : tituloDocumento.trim();
        this.totalPaginas = Math.max(1, totalPaginas);
    }

    @Override
    public String getNombreFormato() {
        return "PDF (.pdf)";
    }

    @Override
    public void exportar(String contenido) {
        String cuerpo = (contenido == null || contenido.isBlank()) ? "Sin datos" : contenido.trim();
        System.out.println("  [PDF | " + this.tituloDocumento + " | " + this.totalPaginas + " pág.]");
        System.out.println("  %PDF-1.7 -- Encabezado fijo y márgenes configurados");
        System.out.println("  >> " + cuerpo);
        System.out.println("  %%EOF -- Documento listo para descarga");
    }
}