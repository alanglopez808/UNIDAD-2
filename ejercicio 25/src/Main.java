public class Main {
    public static void main(String[] args) {
        GestorAlertas gestor = new GestorAlertas("NOC Corporativo");

        gestor.agregarCanal(new NotificadorEmail("smtp.corp.io", "ops@corp.io"));
        gestor.agregarCanal(new NotificadorSMS("Twilio-Corp", 120));
        gestor.agregarCanal(new NotificadorPush("FCM-Mobile", true));

        System.out.println("==================================================");
        // Alerta corporativa selectiva por PUSH
        gestor.difundirSelectiva("PUSH", "device-token-8841", "Mantenimiento programado a las 23:00 hs.");

        System.out.println("==================================================");
        // Alerta corporativa masiva por todos los canales registrados
        gestor.difundirMasiva("guardia@corp.io", "Alerta crítica: latencia elevada en servidor principal.");

        System.out.println("==================================================");
        // Prueba de rechazo en SMS por exceder el límite de caracteres
        gestor.difundirSelectiva(
                "SMS",
                "+5492615550199",
                "Aviso urgente del sistema: se detectó un pico de tráfico inusual en el nodo norte y el equipo de infraestructura ya está aplicando el balanceo preventivo correspondiente."
        );
    }
}