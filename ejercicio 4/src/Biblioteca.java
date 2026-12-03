public class Biblioteca {
    private int contadorComprobantes;

    public Biblioteca() {
        this.contadorComprobantes = 0;
    }

    public ComprobantePrestamo prestarLibro(Libro libro, Socio socio) {
        if (libro == null || socio == null) {
            System.out.println("[Biblioteca] Solicitud inválida: faltan datos de libro o socio.");
            return null;
        }

        if (!libro.isDisponible()) {
            System.out.println("[Biblioteca] Préstamo rechazado: \"" + libro.getTitulo() + "\" no está disponible.");
            return null;
        }

        libro.setDisponible(false);
        this.contadorComprobantes++;
        ComprobantePrestamo comprobante = new ComprobantePrestamo(this.contadorComprobantes, libro, socio);
        System.out.println("[Biblioteca] Préstamo aprobado para " + socio.getNombre() + ".");
        return comprobante;
    }
}