package whiles;

public class ejercicio6 {
    private int numeroSecreto;

    public ejercicio6(int numeroSecreto) {
        this.numeroSecreto = numeroSecreto;
    }

    public int getNumeroSecreto() {
        return numeroSecreto;
    }

    public void setNumeroSecreto(int numeroSecreto) {
        this.numeroSecreto = numeroSecreto;
    }

    public String verificarIntento(int intento) {
        if (intento < numeroSecreto) {
            return "El numero es mayor";
        } else if (intento > numeroSecreto) {
            return "El numero es menor";
        } else {
            return "Adivinaste el numero";
        }
    }
}