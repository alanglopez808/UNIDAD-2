public class Main {
    public static void main(String[] args) {
        CentroLogistico centro = new CentroLogistico("Centro Logístico Este - Mendoza");

        CamionDeReparto camion1 = new CamionDeReparto("AD412LP", "Santa Rosa - Centro", true);
        camion1.asignarPaquete(new Paquete("PKG-101", "Av. San Martín 150", "En Depósito"));
        camion1.asignarPaquete(new Paquete("PKG-102", "Calle Belgrano 88", "En Depósito"));

        CamionDeReparto camion2 = new CamionDeReparto("AE905RT", "La Paz / Ruta 7", true);
        camion2.asignarPaquete(new Paquete("PKG-201", "Acceso Este km 910", "En Depósito"));

        CamionDeReparto camionTaller = new CamionDeReparto("AC118ZZ", "Reserva / Mantenimiento", false);
        camionTaller.asignarPaquete(new Paquete("PKG-301", "Junín Centro", "En Depósito"));

        centro.registrarCamion(camion1);
        centro.registrarCamion(camion2);
        centro.registrarCamion(camionTaller);

        // Difusión masiva: pasan a "En Tránsito" los camiones en circulación
        centro.difundirOrdenRuta("En Tránsito");
        System.out.println("---");
        centro.mostrarEstadoGeneral();
    }
}