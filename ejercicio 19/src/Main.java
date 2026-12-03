public class Main {
    public static void main(String[] args) {
        PerfilUsuario usuario = new PerfilUsuario("Alan López");
        PulseraInteligente pulsera = new PulseraInteligente("FitBand Pro", 8000, usuario);

        pulsera.registrarPasos(3500);
        System.out.println("---");
        pulsera.registrarPasos(5200); // Supera la meta de 8000
        System.out.println("---");
        pulsera.registrarPasos(8000); // Alcanza el doble de la meta
        System.out.println("---");
        usuario.mostrarResumen();
    }
}