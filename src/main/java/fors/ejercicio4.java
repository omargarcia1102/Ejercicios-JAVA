package fors;

public class ejercicio4 {
    int cantidad;
    int[] numeros;

    public ejercicio4(int dato_cantidad, int[] dato_numeros) {
        this.cantidad = dato_cantidad;
        this.numeros = dato_numeros;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int[] getNumeros() {
        return numeros;
    }

    public void setNumeros(int[] numeros) {
        this.numeros = numeros;
    }

    public String sumarNumeros() {
        int suma = 0;
        int validos = 0;
        
        for (int i = 0; i < this.cantidad; i++) {
            if (this.numeros[i] >= 0) {
                suma += this.numeros[i];
                validos++;
            } else {
                System.out.println("Omitiendo el numero " + this.numeros[i] + " por ser negativo.");
            }
        }
        
        return "Se sumaron " + validos + " numeros. \nLa suma total es: " + suma;
    }
}