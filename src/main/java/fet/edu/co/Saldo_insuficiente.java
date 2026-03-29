package fet.edu.co;

public class Saldo_insuficiente extends Exception {
    public Saldo_insuficiente(String mensaje) {
        super(mensaje);
    }
}