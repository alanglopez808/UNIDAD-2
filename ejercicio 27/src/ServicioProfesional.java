public class ServicioProfesional extends ItemFacturable {
    private double alicuotaServicio; // Ej: 0.12 = 12%

    public ServicioProfesional(String nombre, double precioBase, double alicuotaServicio) {
        super(nombre, precioBase);
        this.alicuotaServicio = Math.max(0.0, alicuotaServicio);
    }

    @Override
    public String getCategoria() {
        return "Servicio Profesional";
    }

    @Override
    public double calcularImpuesto() {
        return getPrecioBase() * this.alicuotaServicio;
    }
}