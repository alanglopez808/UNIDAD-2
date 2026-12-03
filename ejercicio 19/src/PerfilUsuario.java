import java.util.ArrayList;
import java.util.List;

public class PerfilUsuario {
    private String nombre;
    private int pasosAcumulados;
    private List<String> insigniasObtenidas;

    public PerfilUsuario(String nombre) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Usuario" : nombre.trim();
        this.pasosAcumulados = 0;
        this.insigniasObtenidas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public int getPasosAcumulados() {
        return pasosAcumulados;
    }

    public List<String> getInsigniasObtenidas() {
        return insigniasObtenidas;
    }

    public void sumarPasos(int cantidad) {
        if (cantidad > 0) {
            this.pasosAcumulados += cantidad;
        }
    }

    public boolean otorgarInsignia(String nombreInsignia) {
        if (nombreInsignia == null || nombreInsignia.isBlank()) {
            return false;
        }
        String limpia = nombreInsignia.trim();
        for (String ins : this.insigniasObtenidas) {
            if (ins.equalsIgnoreCase(limpia)) {
                return false;
            }
        }
        this.insigniasObtenidas.add(limpia);
        System.out.println("  [Perfil de " + this.nombre + "] ¡Nueva insignia obtenida!: \"" + limpia + "\"");
        return true;
    }

    public void mostrarResumen() {
        System.out.println("=== Resumen de Actividad - " + this.nombre + " ===");
        System.out.println("Pasos acumulados hoy: " + this.pasosAcumulados);
        if (this.insigniasObtenidas.isEmpty()) {
            System.out.println("Insignias: (Ninguna aún)");
        } else {
            System.out.println("Insignias obtenidas (" + this.insigniasObtenidas.size() + "):");
            for (String ins : this.insigniasObtenidas) {
                System.out.println("  - " + ins);
            }
        }
    }
}