public class ImpresoraTinta extends Impresor {
    private int tintaNegraPct;
    private int tintaColorPct;

    public ImpresoraTinta(String modelo, int resolucionDpi, int tintaNegraPct, int tintaColorPct) {
        super(modelo, resolucionDpi);
        this.tintaNegraPct = Math.max(0, Math.min(100, tintaNegraPct));
        this.tintaColorPct = Math.max(0, Math.min(100, tintaColorPct));
    }

    @Override
    public boolean imprimirDocumento(String documento) {
        String doc = (documento == null || documento.isBlank()) ? "Documento_Sin_Nombre" : documento.trim();
        if (this.tintaNegraPct <= 0 || this.tintaColorPct <= 0) {
            System.out.printf("  [TINTA %s] Error al imprimir \"%s\": cartucho agotado (Negro: %d%% | Color: %d%%).%n",
                    getModelo(), doc, this.tintaNegraPct, this.tintaColorPct);
            return false;
        }
        int consumoNegro = 10;
        int consumoColor = 12;
        if (this.tintaNegraPct < consumoNegro || this.tintaColorPct < consumoColor) {
            System.out.printf("  [TINTA %s] Error al imprimir \"%s\": tinta insuficiente (Negro: %d%%, Color: %d%%).%n",
                    getModelo(), doc, this.tintaNegraPct, this.tintaColorPct);
            return false;
        }
        this.tintaNegraPct -= consumoNegro;
        this.tintaColorPct -= consumoColor;
        System.out.printf("  [TINTA %s | %d DPI] Inyectores activos -> Impreso \"%s\" (Negro: %d%% | Color: %d%%).%n",
                getModelo(), getResolucionDpi(), doc, this.tintaNegraPct, this.tintaColorPct);
        return true;
    }

    @Override
    public void mostrarEstado() {
        String estadoConsumible = (this.tintaNegraPct == 0 || this.tintaColorPct == 0) ? "SIN TINTA" : "OPERATIVA";
        System.out.printf("Estado [Tinta - %s]: %s | Resolución: %d DPI | Negro: %d%% | Color: %d%%%n",
                getModelo(), estadoConsumible, getResolucionDpi(), this.tintaNegraPct, this.tintaColorPct);
    }
}