import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
    private String cbu;
    private List<String> titulares;
    private double saldo;
    private double limiteExtraccion;

    public CuentaBancaria(String cbu, List<String> titulares, double saldoInicial, double limiteExtraccion) {
        this.cbu = (cbu == null || cbu.isBlank()) ? "0000000000000000000000" : cbu.trim();
        this.titulares = new ArrayList<>();
        if (titulares != null) {
            for (String t : titulares) {
                if (t != null && !t.isBlank()) {
                    this.titulares.add(t.trim());
                }
            }
        }
        if (this.titulares.isEmpty()) {
            this.titulares.add("Titular sin especificar");
        }
        this.saldo = Math.max(0.0, saldoInicial);
        this.limiteExtraccion = Math.max(0.0, limiteExtraccion);
    }

    public String getCbu() {
        return cbu;
    }

    public List<String> getTitulares() {
        return titulares;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteExtraccion() {
        return limiteExtraccion;
    }

    public boolean acreditar(double monto) {
        if (monto <= 0) {
            System.out.println("[Cuenta " + this.cbu + "] Depósito rechazado: el monto debe ser mayor a 0.");
            return false;
        }
        this.saldo += monto;
        System.out.println("[Cuenta " + this.cbu + "] Acreditados $" + monto + " -> Nuevo saldo: $" + this.saldo);
        return true;
    }

    public boolean debitar(double monto) {
        if (monto <= 0) {
            System.out.println("[Cuenta " + this.cbu + "] Extracción rechazada: el monto debe ser mayor a 0.");
            return false;
        }
        if (monto > this.limiteExtraccion) {
            System.out.println("[Cuenta " + this.cbu + "] Extracción rechazada: $" + monto
                    + " supera el límite permitido de $" + this.limiteExtraccion + ".");
            return false;
        }
        if (monto > this.saldo) {
            System.out.println("[Cuenta " + this.cbu + "] Extracción rechazada: saldo insuficiente (Disponible: $"
                    + this.saldo + ").");
            return false;
        }
        this.saldo -= monto;
        System.out.println("[Cuenta " + this.cbu + "] Debitados $" + monto + " -> Nuevo saldo: $" + this.saldo);
        return true;
    }

    public void mostrarResumen() {
        System.out.println("=== Resumen de Cuenta | CBU: " + this.cbu + " ===");
        System.out.println("Titulares: " + String.join(", ", this.titulares));
        System.out.println("Saldo disponible: $" + this.saldo);
        System.out.println("Límite por extracción: $" + this.limiteExtraccion);
    }
}