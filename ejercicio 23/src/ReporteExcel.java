public class ReporteExcel implements GeneradorReporte {
    private String nombreHoja;
    private boolean incluirTotales;

    public ReporteExcel(String nombreHoja, boolean incluirTotales) {
        this.nombreHoja = (nombreHoja == null || nombreHoja.isBlank()) ? "Datos" : nombreHoja.trim();
        this.incluirTotales = incluirTotales;
    }

    @Override
    public String getNombreFormato() {
        return "Excel (.xlsx)";
    }

    @Override
    public void exportar(String contenido) {
        String cuerpo = (contenido == null || contenido.isBlank()) ? "Sin datos" : contenido.trim();
        String[] filas = cuerpo.split("\\s*\\|\\s*");
        System.out.println("  [EXCEL | Hoja: \"" + this.nombreHoja + "\"]");
        for (int i = 0; i < filas.length; i++) {
            System.out.println("  Fila " + (i + 1) + " [A" + (i + 1) + ":C" + (i + 1) + "]: " + filas[i]);
        }
        if (this.incluirTotales) {
            System.out.println("  Fila " + (filas.length + 1) + " [C" + (filas.length + 1) + "]: =SUMA(C1:C" + filas.length + ")");
        }
    }
}