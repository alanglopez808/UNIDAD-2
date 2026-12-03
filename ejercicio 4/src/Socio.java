public class Socio {
    private String nombre;
    private int numeroSocio;

    public Socio(String nombre, int numeroSocio) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Socio sin nombre" : nombre;
        this.numeroSocio = Math.max(1, numeroSocio);
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public ComprobantePrestamo solicitarLibro(Biblioteca biblioteca, Libro libro) {
        if (biblioteca == null) {
            System.out.println("[Socio " + nombre + "] No hay una biblioteca asociada.");
            return null;
        }
        System.out.println("[Socio " + nombre + " #" + numeroSocio + "] Solicita \"" + libro.getTitulo() + "\".");
        return biblioteca.prestarLibro(libro, this);
    }
}