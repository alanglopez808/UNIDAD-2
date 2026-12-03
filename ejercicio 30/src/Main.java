import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ContenidoDigital> catalogo = List.of(
                new Pelicula("El Viaje de la Luz", 125, "4K UHD", true),
                new EpisodioSerie("Crónicas del Código", 2, 4, "La Llamada del Sistema", 42, true),
                new TransmisionEnVivo("Final Torneo Regional", 90, "StreamSports HD", true, 12450),
                new TransmisionEnVivo("Charla Técnica de Cierre", 60, "DevChannel", false, 0)
        );

        System.out.println("=== Reproductor Universal de Streaming ===");
        int reproducidos = 0;
        for (ContenidoDigital contenido : catalogo) {
            System.out.println("--------------------------------------------------");
            if (contenido.reproducir()) {
                reproducidos++;
            }
        }

        System.out.println("==================================================");
        System.out.printf("Resumen de sesión: %d/%d contenido(s) reproducido(s).%n",
                reproducidos, catalogo.size());
    }
}