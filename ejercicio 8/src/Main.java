public class Main {
    public static void main(String[] args) {
        Personaje guerrero = new Personaje("Kael", 90, 25);
        Personaje hechicero = new Personaje("Vesper", 65, 20);

        System.out.println("=== Inicio de batalla: " + guerrero.getNombre() + " (" + guerrero.getPuntosVida() + " HP) vs "
                + hechicero.getNombre() + " (" + hechicero.getPuntosVida() + " HP) ===");

        // Turnos de combate
        guerrero.atacar(hechicero);
        hechicero.atacar(guerrero);

        guerrero.atacar(hechicero);
        hechicero.atacar(guerrero);

        guerrero.atacar(hechicero);
        hechicero.atacar(guerrero);

        // Intento adicional una vez derrotado
        guerrero.atacar(hechicero);
        hechicero.atacar(guerrero);
    }
}