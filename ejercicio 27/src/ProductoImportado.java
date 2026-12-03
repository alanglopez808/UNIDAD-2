public class ProductoImportado extends ItemFacturable {
    private double tasaArancel; // Ej: 0.21 = 21%
    private double recargoAduana;

    public ProductoImportado(String nombre, double precioBase, double tasaArancel, double recargoAduana) {
        super(nombre, precioBase);
        this.tasaArancel = Math.max(0.0, tasaArancel);
        this.recargoAduana = Math.max(0.0, recargoAduana);
    }

    @Override
    public String getCategoria() {
        return "Producto Importado";
    }

    @Override
    public double calcularImpuesto() {
        return (getPrecioBase() * this.tasaArancel) + this.recargoAduana;
    }
}