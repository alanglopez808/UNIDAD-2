public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Socio socio1 = new Socio("Alan López", 101);
        Socio socio2 = new Socio("Lucía Gómez", 102);

        Libro libro1 = new Libro("El misterio de Crantock", "Sergio Aguirre", true);
        Libro libro2 = new Libro("La teoría de la relatividad", "Albert Einstein", false);

        // Caso 1: préstamo exitoso
        ComprobantePrestamo comp1 = socio1.solicitarLibro(biblioteca, libro1);
        if (comp1 != null) {
            comp1.mostrarDetalle();
        }

        System.out.println("---");

        // Caso 2: préstamo fallido (libro no disponible)
        ComprobantePrestamo comp2 = socio2.solicitarLibro(biblioteca, libro2);
        if (comp2 == null) {
            System.out.println("[Main] No se generó comprobante para el segundo intento.");
        }
    }
}