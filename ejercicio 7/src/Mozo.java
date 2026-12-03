public class Mozo {
    private String nombre;

    public Mozo(String nombre) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Mozo" : nombre.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public boolean enviarPedidoACocina(Pedido pedido, Cocina cocina) {
        if (cocina == null) {
            System.out.println("[Mozo " + this.nombre + "] Error: no hay una cocina asignada.");
            return false;
        }
        if (pedido == null || pedido.getPlatos().isEmpty()) {
            System.out.println("[Mozo " + this.nombre + "] No se puede enviar un pedido vacío.");
            return false;
        }
        System.out.println("[Mozo " + this.nombre + "] Enviando comanda de Mesa #"
                + pedido.getNumeroMesa() + " a cocina...");
        return cocina.recibirComanda(pedido);
    }
}