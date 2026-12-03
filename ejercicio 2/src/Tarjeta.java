public class Tarjeta {
    private String numero;
    private String titular;

    public Tarjeta(String numero, String titular) {
        this.numero = (numero == null || numero.isBlank()) ? "0000-0000-0000-0000" : numero;
        this.titular = (titular == null || titular.isBlank()) ? "Sin titular" : titular;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public String getNumeroEnmascarado() {
        if (this.numero.length() >= 4) {
            return "**** " + this.numero.substring(this.numero.length() - 4);
        }
        return this.numero;
    }
}