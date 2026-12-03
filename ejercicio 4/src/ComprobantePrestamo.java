public class ComprobantePrestamo {
    private int codigoPrestamo;
    private Libro libro;
    private Socio socio;

    public ComprobantePrestamo(int codigoPrestamo, Libro libro, Socio socio) {
        this.codigoPrestamo = codigoPrestamo;
        this.libro = libro;
        this.socio = socio;
    }

    public int getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public void mostrarDetalle() {
        System.out.println("[Comprobante #" + codigoPrestamo + "] Libro: \"" + libro.getTitulo()
                + "\" (" + libro.getAutor() + ") | Socio: " + socio.getNombre()
                + " (#" + socio.getNumeroSocio() + ")");
    }
}