import java.util.LinkedList;
import java.util.Queue;

public class Cocina {
    private Queue<Pedido> colaPendientes;

    public Cocina() {
        this.colaPendientes = new LinkedList<>();
    }

    public boolean recibirComanda(Pedido pedido) {
        if (pedido == null || pedido.getPlatos().isEmpty()) {
            System.out.println("[Cocina] Comanda inválida: el pedido está vacío o es nulo.");
            return false;
        }
        this.colaPendientes.offer(pedido);
        System.out.println("[Cocina] Comanda recibida para Mesa #" + pedido.getNumeroMesa()
                + " (" + pedido.getPlatos().size() + " platos | ~"
                + pedido.calcularTiempoEstimadoTotal() + " min).");
        return true;
    }

    public void mostrarEstadoCocina() {
        System.out.println("=== Estado de Cocina | Pedidos pendientes en cola: " + this.colaPendientes.size() + " ===");
        if (this.colaPendientes.isEmpty()) {
            System.out.println("(Sin comandas pendientes)");
            return;
        }
        int posicion = 1;
        for (Pedido p : this.colaPendientes) {
            System.out.println(posicion + ". Mesa #" + p.getNumeroMesa()
                    + " -> Platos: " + p.getPlatos()
                    + " | Total: $" + p.calcularTotal()
                    + " | Tiempo estimado: ~" + p.calcularTiempoEstimadoTotal() + " min");
            posicion++;
        }
    }
}