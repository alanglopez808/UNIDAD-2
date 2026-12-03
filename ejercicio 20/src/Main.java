public class Main {
    public static void main(String[] args) {
        TorreControl torreMendoza = new TorreControl("Torre El Plumerillo");

        Avion vuelo1 = new Avion("AR1402", "Aerolíneas Argentinas", "En Vuelo");
        Avion vuelo2 = new Avion("WJ3045", "JetSMART", "En Vuelo");
        Avion vuelo3 = new Avion("H25110", "Sky Airline", "En Vuelo");

        // Primer avión: pista libre -> aprueba y pasa a "Aterrizando"
        vuelo1.solicitarAterrizaje(torreMendoza);
        System.out.println("---");

        // Segundo avión consecutivo: pista ocupada -> deniega
        vuelo2.solicitarAterrizaje(torreMendoza);
        System.out.println("---");

        // Se libera la pista y el tercer avión solicita de nuevo -> aprueba
        torreMendoza.liberarPista();
        System.out.println("---");
        vuelo3.solicitarAterrizaje(torreMendoza);
        System.out.println("---");
        torreMendoza.liberarPista();
    }
}