public class ItemFactura {
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    public ItemFactura(String descripcion, int cantidad, double precioUnitario) {
        this.descripcion = (descripcion == null || descripcion.isBlank()) ? "Ítem sin descripción" : descripcion.trim();
        this.cantidad = Math.max(1, cantidad);
        this.precioUnitario = Math.max(0.0, precioUnitario);
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getSubtotal() {
        return this.cantidad * this.precioUnitario;
    }

    @Override
    public String toString() {
        return String.format("%dx %-28s $%.2f (Subtotal: $%.2f)",
                this.cantidad, this.descripcion, this.precioUnitario, getSubtotal());
    }
}