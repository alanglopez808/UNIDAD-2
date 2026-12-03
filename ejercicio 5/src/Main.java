public class Main {
    public static void main(String[] args) {
        HubCentral hub = new HubCentral("Hub Casa");

        FocoInteligente focoDormitorio = new FocoInteligente("Foco Dormitorio", true);
        AireAcondicionado aireDormitorio = new AireAcondicionado("Aire Dormitorio", true);
        FocoInteligente focoPatio = new FocoInteligente("Foco Patio", false);

        focoDormitorio.encender();
        focoDormitorio.configurar("Luz cálida 80%");

        hub.agregarDispositivo(focoDormitorio);
        hub.agregarDispositivo(aireDormitorio);
        hub.agregarDispositivo(focoPatio);

        hub.activarModoNoche();
    }
}