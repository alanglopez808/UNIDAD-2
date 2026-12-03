public class Main {
    public static void main(String[] args) {
        PasarelaDePagos pasarela = new PasarelaDePagos(100000.0);
        Tarjeta tarjeta = new Tarjeta("4509-1122-3344-8890", "Alan López");
        CarritoDeCompras carrito = new CarritoDeCompras(pasarela);

        carrito.agregarProducto("Teclado mecánico", 32000.0);
        carrito.agregarProducto("Mouse inalámbrico", 18000.0);

        System.out.println("Productos en carrito: " + carrito.getProductos());
        System.out.println("Total a pagar: $" + carrito.getMontoTotal());

        carrito.finalizarCompra(tarjeta);
    }
}