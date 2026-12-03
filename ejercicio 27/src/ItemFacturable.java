public abstract class ItemFacturable {
    private String nombre;
    private double precioBase;

    public ItemFacturable(String nombre, double precioBase) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Ítem sin nombre" : nombre.trim();
        this.precioBase = Math.max(0.0, precioBase);
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public abstract String getCategoria();

    public abstract double calcularImpuesto();

    public double getPrecioFinal() {
        return this.precioBase + calcularImpuesto();
    }

    public void mostrarDesglose() {
        double impuesto = calcularImpuesto();
        System.out.printf("  [%s] %s%n", getCategoria(), this.nombre);
        System.out.printf("    Precio base: $%.2f | Impuesto: $%.2f | Precio final: $%.2f%n",
                this.precioBase, impuesto, getPrecioFinal());
    }
}