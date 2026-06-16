package whiles;

public class ejercicio5 {
    private int numero;

    public ejercicio5(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String cuentaRegresiva() {
        String resultado = "";
        int n = numero;
        while (n >= 0) {
            resultado += n + " ";
            n--;
        }
        return resultado + "Tiempo cumplido";
    }
}