public class ImpresoraLaser extends Impresor {
    private int nivelTonerPct;

    public ImpresoraLaser(String modelo, int resolucionDpi, int nivelTonerPct) {
        super(modelo, resolucionDpi);
        this.nivelTonerPct = Math.max(0, Math.min(100, nivelTonerPct));
    }

    @Override
    public boolean imprimirDocumento(String documento) {
        String doc = (documento == null || documento.isBlank()) ? "Documento_Sin_Nombre" : documento.trim();
        if (this.nivelTonerPct <= 0) {
            System.out.printf("  [LÁSER %s] Error al imprimir \"%s\": tóner agotado (0%%).%n",
                    getModelo(), doc);
            return false;
        }
        int consumo = 15;
        if (this.nivelTonerPct < consumo) {
            System.out.printf("  [LÁSER %s] Error al imprimir \"%s\": tóner insuficiente (%d%% disponible, se requieren %d%%).%n",
                    getModelo(), doc, this.nivelTonerPct, consumo);
            return false;
        }
        this.nivelTonerPct -= consumo;
        System.out.printf("  [LÁSER %s | %d DPI] Fusor térmico activo -> Impreso \"%s\" (Tóner restante: %d%%).%n",
                getModelo(), getResolucionDpi(), doc, this.nivelTonerPct);
        return true;
    }

    @Override
    public void mostrarEstado() {
        String estadoConsumible = (this.nivelTonerPct == 0) ? "AGOTADO" : "OPERATIVA";
        System.out.printf("Estado [Láser - %s]: %s | Resolución: %d DPI | Tóner: %d%%%n",
                getModelo(), estadoConsumible, getResolucionDpi(), this.nivelTonerPct);
    }
}