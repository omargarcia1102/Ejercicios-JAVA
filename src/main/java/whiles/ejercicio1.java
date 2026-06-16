package whiles;

public class ejercicio1 {
    private double saldo;
    private double monto;

    public ejercicio1(double saldo, double monto) {
        this.saldo = saldo;
        this.monto = monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
    

    public String retirar() {
        if (monto > saldo) {
            return "Error: saldo insuficiente";
        } else {
            saldo -= monto;
            return "Retiro exitoso. Saldo restante: $" + saldo;
        }
    }
}