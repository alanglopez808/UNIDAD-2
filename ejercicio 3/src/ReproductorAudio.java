public class ReproductorAudio {
    private int volumenActual;
    private String estado; // "REPRODUCIENDO", "PAUSADO", "DETENIDO"

    public ReproductorAudio(int volumenInicial) {
        this.volumenActual = limitarVolumen(volumenInicial);
        this.estado = "DETENIDO";
    }

    private int limitarVolumen(int volumen) {
        if (volumen < 0) {
            return 0;
        }
        if (volumen > 100) {
            return 100;
        }
        return volumen;
    }

    public void play() {
        if ("REPRODUCIENDO".equals(this.estado)) {
            System.out.println("[Reproductor] Ya se encuentra reproduciendo (Volumen: " + this.volumenActual + "%).");
            return;
        }
        this.estado = "REPRODUCIENDO";
        System.out.println("[Reproductor] Estado -> REPRODUCIENDO | Volumen: " + this.volumenActual + "%");
    }

    public void pause() {
        if ("DETENIDO".equals(this.estado)) {
            System.out.println("[Reproductor] No se puede pausar un reproductor DETENIDO.");
            return;
        }
        if ("PAUSADO".equals(this.estado)) {
            System.out.println("[Reproductor] Ya está en PAUSA (Volumen: " + this.volumenActual + "%).");
            return;
        }
        this.estado = "PAUSADO";
        System.out.println("[Reproductor] Estado -> PAUSADO | Volumen: " + this.volumenActual + "%");
    }

    public void cambiarVolumen(int nuevoVolumen) {
        this.volumenActual = limitarVolumen(nuevoVolumen);
        System.out.println("[Reproductor] Volumen ajustado a " + this.volumenActual + "% | Estado: " + this.estado);
    }

    public int getVolumenActual() {
        return volumenActual;
    }

    public String getEstado() {
        return estado;
    }
}