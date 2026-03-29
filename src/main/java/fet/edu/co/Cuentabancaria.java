package fet.edu.co;

public class Cuentabancaria {
    private  double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public synchronized void depositar(double cantidad){
    saldo+=cantidad;
    System.out.println("Saldo depositado: "+saldo);}

    public synchronized void sacar(double cantidad){
        saldo-=cantidad;
        System.out.println("Saldo sacado: "+saldo);
    }

}
