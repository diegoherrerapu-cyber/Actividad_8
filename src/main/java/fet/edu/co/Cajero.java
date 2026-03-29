package fet.edu.co;

public class Cajero extends Thread {
    private Cuentabancaria cuenta;
    private double cantidad;

    public Cajero(Cuentabancaria cuenta, double cantidad) {
        this.cuenta = cuenta;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        try {
            if (cuenta.getSaldo() < cantidad) {
                throw new Saldo_insuficiente("Saldo insuficiente para realizar la transacción.");
            }
            cuenta.sacar(cantidad);
        } catch (Saldo_insuficiente e) {
            System.out.println(e.getMessage());
        }
    }
}
