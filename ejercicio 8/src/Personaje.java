public class Personaje {
    private String nombre;
    private int puntosVida;
    private int poderAtaque;

    public Personaje(String nombre, int puntosVida, int poderAtaque) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Personaje" : nombre.trim();
        this.puntosVida = Math.max(0, puntosVida);
        this.poderAtaque = Math.max(0, poderAtaque);
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosVida() {
        return puntosVida;
    }

    public int getPoderAtaque() {
        return poderAtaque;
    }

    public boolean estaDerrotado() {
        return this.puntosVida <= 0;
    }

    public void recibirDanio(int cantidad) {
        if (estaDerrotado()) {
            System.out.println("[" + this.nombre + "] Ya está derrotado (0 HP) y no puede recibir más ataques.");
            return;
        }
        if (cantidad <= 0) {
            System.out.println("[" + this.nombre + "] No recibió daño.");
            return;
        }
        this.puntosVida = Math.max(0, this.puntosVida - cantidad);
        System.out.println("[" + this.nombre + "] Recibe " + cantidad + " de daño -> HP restante: " + this.puntosVida);
        if (estaDerrotado()) {
            System.out.println("[" + this.nombre + "] Ha sido derrotado.");
        }
    }

    public void atacar(Personaje oponente) {
        if (estaDerrotado()) {
            System.out.println("[" + this.nombre + "] Está derrotado (0 HP) y no puede atacar.");
            return;
        }
        if (oponente == null) {
            System.out.println("[" + this.nombre + "] No hay un oponente válido para atacar.");
            return;
        }
        if (oponente.estaDerrotado()) {
            System.out.println("[" + this.nombre + "] No ataca: " + oponente.getNombre() + " ya está derrotado.");
            return;
        }

        int danioCalculado = this.poderAtaque;
        System.out.println("[" + this.nombre + "] Ataca a " + oponente.getNombre() + " con potencia " + danioCalculado + ".");
        oponente.recibirDanio(danioCalculado);
    }
}