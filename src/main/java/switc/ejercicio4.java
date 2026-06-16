package switc;

public class ejercicio4 {
    String resultado = "";

    public ejercicio4(String dato_resultado) {
        this.resultado = dato_resultado;
    }

    public void calcular_puntos() {
        switch (this.resultado) {
            case "ganado":
                System.out.println("Se otorgan 3 puntos al equipo");
                break;
            case "empatado":
                System.out.println("Se otorga 1 punto a cada equipo");
                break;
            case "perdido":
                System.out.println("Se otorgan 0 puntos");
                break;
            default:
                System.out.println("Resultado no valido escoge: ganado, perdido o empatado");
                break;
        }
    }
}