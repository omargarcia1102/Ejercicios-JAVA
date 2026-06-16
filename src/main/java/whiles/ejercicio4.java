package whiles;

public class ejercicio4 {
    private double distancia;
    private double velocidad;

    public ejercicio4(double distancia, double velocidad) {
        this.distancia = distancia;
        this.velocidad = velocidad;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public String calcularTiempo() {
        double tiempo = distancia / velocidad;
        return "Tiempo de viaje: " + tiempo + " horas";
    }
}