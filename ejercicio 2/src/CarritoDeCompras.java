import java.util.ArrayList;
import java.util.List;

public class CarritoDeCompras {
    private List<String> productos;
    private double montoTotal;
    private PasarelaDePagos pasarela;

    public CarritoDeCompras(PasarelaDePagos pasarela) {
        this.productos = new ArrayList<>();
        this.montoTotal = 0.0;
        this.pasarela = pasarela;
    }

    public void agregarProducto(String nombreProducto, double precio) {
        if (nombreProducto != null && !nombreProducto.isBlank() && precio > 0) {
            this.productos.add(nombreProducto + " ($" + precio + ")");
            this.montoTotal += precio;
        }
    }

    public boolean finalizarCompra(Tarjeta tarjeta) {
        if (this.pasarela == null) {
            System.out.println("[Carrito] No hay una pasarela de pagos configurada.");
            return false;
        }
        if (this.montoTotal <= 0) {
            System.out.println("[Carrito] El carrito está vacío o sin monto a cobrar.");
            return false;
        }

        boolean aprobada = this.pasarela.procesarPago(this.montoTotal, tarjeta);
        if (aprobada) {
            System.out.println("[Carrito] Compra aprobada por $" + this.montoTotal
                    + " con tarjeta " + tarjeta.getNumeroEnmascarado()
                    + " (" + tarjeta.getTitular() + ").");
        } else {
            System.out.println("[Carrito] Compra rechazada por $" + this.montoTotal + ".");
        }
        return aprobada;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public List<String> getProductos() {
        return productos;
    }
}