package switc;

public class ejercicio2 {
    double peso = 0;
    double altura = 0;

    public ejercicio2(double dato_peso, double dato_altura) {
        this.peso = dato_peso;
        this.altura = dato_altura;
    }

    public void calcular_imc() {
        double imc = this.peso / (this.altura * this.altura);
        System.out.println("Su IMC es de: " + imc);

        if (imc < 18.5) {
            System.out.println("Categoria: Bajo peso");
        } else if (imc <= 24.9) {
            System.out.println("Categoria: Peso normal");
        } else if (imc <= 29.9) {
            System.out.println("Categoria: Sobrepeso");
        } else {
            System.out.println("Categoria: Obesidad");
        }
    }
}