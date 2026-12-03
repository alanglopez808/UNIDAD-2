import java.util.ArrayList;
import java.util.List;

public class Factura {
    private String numero;
    private String cliente;
    private List<ItemFactura> items;

    public Factura(String numero, String cliente) {
        this.numero = (numero == null || numero.isBlank()) ? "B-0001-00000000" : numero.trim().toUpperCase();
        this.cliente = (cliente == null || cliente.isBlank()) ? "Consumidor Final" : cliente.trim();
        this.items = new ArrayList<>();
    }

    public String getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public List<ItemFactura> getItems() {
        return items;
    }

    public void agregarItem(ItemFactura item) {
        if (item != null) {
            this.items.add(item);
        }
    }

    public double calcularTotal() {
        double total = 0.0;
        for (ItemFactura item : this.items) {
            total += item.getSubtotal();
        }
        return total;
    }
}