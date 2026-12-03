public class ControlRemoto {
    private ReproductorAudio reproductor;

    public ControlRemoto(ReproductorAudio reproductor) {
        this.reproductor = reproductor;
    }

    public void presionarPlay() {
        if (this.reproductor == null) {
            System.out.println("[ControlRemoto] Sin reproductor vinculado.");
            return;
        }
        this.reproductor.play();
    }

    public void presionarPause() {
        if (this.reproductor == null) {
            System.out.println("[ControlRemoto] Sin reproductor vinculado.");
            return;
        }
        this.reproductor.pause();
    }

    public void ajustarVolumen(int nuevoVolumen) {
        if (this.reproductor == null) {
            System.out.println("[ControlRemoto] Sin reproductor vinculado.");
            return;
        }
        this.reproductor.cambiarVolumen(nuevoVolumen);
    }
}