import java.util.List;

public class Main {
    public static void main(String[] args) {
        SalaCine sala = new SalaCine("Sala 3 (2D)", "El castillo ambulante");

        String[] filas = {"A", "B", "C"};
        for (String fila : filas) {
            for (int num = 1; num <= 4; num++) {
                sala.agregarButaca(new Butaca(fila, num, false));
            }
        }

        PlataformaReserva app = new PlataformaReserva("CineMendoza Mobile", 6500.0);

        // Reserva múltiple válida
        app.reservarEntradas("Alan López", sala, List.of("B2", "B3", "B4"));
        System.out.println("---");

        // Intento de reserva múltiple con una butaca ya ocupada ("B3")
        app.reservarEntradas("Lucía Gómez", sala, List.of("B3", "C1"));
        System.out.println("---");

        sala.mostrarEstadoSala();
    }
}