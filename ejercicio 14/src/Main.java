import java.util.List;

public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(
                "0720033488000019283746",
                List.of("Alan López"),
                150000.0,
                80000.0
        );

        CajeroAutomatico atm = new CajeroAutomatico("ATM-STA-ROSA-01", cuenta);

        // Transacción 1: extracción exitosa dentro de saldo y límite
        atm.extraerDinero(45000.0);

        System.out.println("---");

        // Transacción 2: extracción rechazada por superar el límite permitido
        atm.extraerDinero(95000.0);

        System.out.println("---");

        // Transacción 3: extracción rechazada por saldo insuficiente
        atm.extraerDinero(120000.0);

        System.out.println("---");
        cuenta.mostrarResumen();
    }
}