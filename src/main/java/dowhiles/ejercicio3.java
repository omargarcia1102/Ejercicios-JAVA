package dowhiles;

public class ejercicio3 {
    private double temperatura;

    public ejercicio3(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

   

    public String verificar() {
        if (temperatura >= 18 && temperatura <= 25) {
            return "Temperatura adecuada: " + temperatura + "°C";
        } else {
            return "Temperatura no adecuada, ingrese nuevamente";
        }
    }
}