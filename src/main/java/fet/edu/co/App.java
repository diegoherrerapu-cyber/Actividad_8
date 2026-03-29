package fet.edu.co;

public class App {
    public static void main(String[] args) {
        Cuentabancaria cuenta = new Cuentabancaria();
        cuenta.setSaldo(1000);

        Cajero cajero1 = new Cajero(cuenta, 500);
        Cajero cajero2 = new Cajero(cuenta, 700);

        cajero1.start();
        cajero2.start();
    }
}
