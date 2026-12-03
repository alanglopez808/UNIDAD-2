import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numeroMesa;
    private List<Plato> platos;

    public Pedido(int numeroMesa) {
        this.numeroMesa = Math.max(1, numeroMesa);
        this.platos = new ArrayList<>();
    }

    public void agregarPlato(Plato plato) {
        if (plato != null) {
            this.platos.add(plato);
        }
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Plato p : this.platos) {
            total += p.getPrecio();
        }
        return total;
    }

    public int calcularTiempoEstimadoTotal() {
        int tiempoTotal = 0;
        for (Plato p : this.platos) {
            tiempoTotal += p.getTiempoPreparacionMin();
        }
        return tiempoTotal;
    }
}