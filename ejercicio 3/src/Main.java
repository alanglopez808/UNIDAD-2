public class Main {
    public static void main(String[] args) {
        ReproductorAudio reproductor = new ReproductorAudio(35);
        ControlRemoto control = new ControlRemoto(reproductor);

        control.presionarPlay();
        control.ajustarVolumen(75);
        control.presionarPause();
    }
}