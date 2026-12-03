import java.util.List;

public class Main {
    private record TrabajoLectura(LectorDocumento lector, String rutaArchivo) {}

    public static void main(String[] args) {
        List<TrabajoLectura> trabajos = List.of(
                new TrabajoLectura(new LectorPDF(), "documentos/balance_2026.pdf"),
                new TrabajoLectura(new LectorWord(true), "documentos/acta_reunion.docx"),
                new TrabajoLectura(new LectorTextoPlano("UTF-8"), "documentos/notas_diarias.txt"),
                new TrabajoLectura(new LectorPDF(), "documentos/foto_escaneada.png")
        );

        System.out.println("=== Gestor de Lectura de Documentos ===");
        for (TrabajoLectura trabajo : trabajos) {
            LectorDocumento lector = trabajo.lector();
            System.out.println("--------------------------------------------------");
            System.out.printf("Procesando \"%s\" con %s (soporta %s)%n",
                    trabajo.rutaArchivo(), lector.getClass().getSimpleName(), lector.getFormatosSoportados());

            if (lector.abrirArchivo(trabajo.rutaArchivo())) {
                System.out.println("  Texto extraído -> " + lector.extraerTexto());
            } else {
                System.out.println("  Resultado -> " + lector.extraerTexto());
            }
        }
    }
}