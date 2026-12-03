public class Main {
    public static void main(String[] args) {
        ControladorDeAcceso controlador = new ControladorDeAcceso("Controlador Edificio Central");
        controlador.registrarZona("SALA_SERVIDORES", 3);
        controlador.registrarZona("ADMINISTRACION", 2);
        controlador.registrarZona("RECEPCION", 1);

        LectorTarjetas lectorServidores = new LectorTarjetas("LEC-SRV-01", "SALA_SERVIDORES", controlador);

        TarjetaRFID tarjetaValida = new TarjetaRFID("RFID-901", 3, true);
        TarjetaRFID tarjetaSinPermiso = new TarjetaRFID("RFID-204", 1, true);
        TarjetaRFID tarjetaInactiva = new TarjetaRFID("RFID-550", 4, false);

        lectorServidores.leerTarjeta(tarjetaValida);
        System.out.println("---");
        lectorServidores.leerTarjeta(tarjetaSinPermiso);
        System.out.println("---");
        lectorServidores.leerTarjeta(tarjetaInactiva);
    }
}