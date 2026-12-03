public class Main {
    public static void main(String[] args) {
        VehiculoElectrico auto = new VehiculoElectrico("Cronos EV", 50.0, 10.0); // 20% inicial
        SurtidorElectrico surtidor = new SurtidorElectrico("ELECTRO-MZA-02", 60.0);

        surtidor.iniciarCarga(auto, 60);
    }
}