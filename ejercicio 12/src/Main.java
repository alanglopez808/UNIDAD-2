public class Main {
    public static void main(String[] args) {
        RegistroPropiedad registro = new RegistroPropiedad("Registro de Propiedades - Mendoza");
        GestorInmobiliario gestor = new GestorInmobiliario("Martín Sosa");

        Propietario duenoActual1 = new Propietario("28456123", "Carlos Méndez");
        Propietario duenoActual2 = new Propietario("30987654", "Laura Giménez");
        Propietario comprador = new Propietario("45123890", "Alan López");

        Propiedad casaLibre = new Propiedad("Av. San Martín 420, Santa Rosa", 78000.0, false, duenoActual1);
        Propiedad loteEmbargado = new Propiedad("Ruta Provincial 50 km 12, Santa Rosa", 42000.0, true, duenoActual2);

        // Caso 1: transferencia exitosa (inmueble sin embargo)
        gestor.solicitarTransferencia(registro, casaLibre, comprador);
        System.out.println("Titular actual de \"" + casaLibre.getDireccion() + "\": " + casaLibre.getTitularActual());

        System.out.println("---");

        // Caso 2: transferencia bloqueada por embargo
        gestor.solicitarTransferencia(registro, loteEmbargado, comprador);
        System.out.println("Titular actual de \"" + loteEmbargado.getDireccion() + "\": " + loteEmbargado.getTitularActual());
    }
}