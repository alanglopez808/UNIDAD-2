public class Main {
    public static void main(String[] args) {
        Cocina cocina = new Cocina();
        Mozo mozo = new Mozo("Tomás");

        Pedido pedidoMesa4 = new Pedido(4);
        pedidoMesa4.agregarPlato(new Plato("Milanesa con papas fritas", 9500.0, 20));
        pedidoMesa4.agregarPlato(new Plato("Tallarines con salsa bolognesa", 8200.0, 15));
        pedidoMesa4.agregarPlato(new Plato("Ensalada mixta", 4500.0, 5));

        mozo.enviarPedidoACocina(pedidoMesa4, cocina);
        System.out.println("---");
        cocina.mostrarEstadoCocina();
    }
}