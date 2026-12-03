public class AlimentoBasico extends ItemFacturable {
    private double tasaReducida; // Ej: 0.05 = 5% (canasta básica / tasa reducida)

    public AlimentoBasico(String nombre, double precioBase, double tasaReducida) {
        super(nombre, precioBase);
        this.tasaReducida = Math.max(0.0, Math.min(0.25, tasaReducida));
    }

    @Override
    public String getCategoria() {
        return "Alimento Básico";
    }

    @Override
    public double calcularImpuesto() {
        return getPrecioBase() * this.tasaReducida;
    }
}