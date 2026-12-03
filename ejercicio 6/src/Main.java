public class Main {
    public static void main(String[] args) {
        RedSocial red = new RedSocial("ConectaApp");

        Usuario remitente = new Usuario("lalan_dev");
        Usuario receptor = new Usuario("camila_mza");

        red.enviarSolicitud(remitente, receptor);
        System.out.println("---");
        receptor.mostrarBandeja();
    }
}