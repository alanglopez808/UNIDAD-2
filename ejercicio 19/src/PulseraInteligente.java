public class PulseraInteligente {
    private String modelo;
    private int metaDiariaPasos;
    private PerfilUsuario perfil;

    public PulseraInteligente(String modelo, int metaDiariaPasos, PerfilUsuario perfil) {
        this.modelo = (modelo == null || modelo.isBlank()) ? "SmartBand" : modelo.trim();
        this.metaDiariaPasos = Math.max(1, metaDiariaPasos);
        this.perfil = perfil;
    }

    public void registrarPasos(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("[" + this.modelo + "] Cantidad de pasos inválida (" + cantidad + ").");
            return;
        }
        if (this.perfil == null) {
            System.out.println("[" + this.modelo + "] Sin perfil de usuario vinculado.");
            return;
        }

        this.perfil.sumarPasos(cantidad);
        int totalActual = this.perfil.getPasosAcumulados();

        System.out.println("[" + this.modelo + "] Registrados +" + cantidad + " pasos -> Total: "
                + totalActual + " / " + this.metaDiariaPasos + " (Meta diaria).");

        if (totalActual >= this.metaDiariaPasos) {
            System.out.println("[" + this.modelo + "] ¡Meta diaria superada! Notificando a "
                    + this.perfil.getNombre() + "...");
            this.perfil.otorgarInsignia("Meta Diaria Cumplida (" + this.metaDiariaPasos + " pasos)");
        }
        if (totalActual >= this.metaDiariaPasos * 2) {
            this.perfil.otorgarInsignia("Doble Esfuerzo Diario");
        }
    }
}