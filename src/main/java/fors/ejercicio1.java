package fors;

public class ejercicio1 {
    int cantidad;
    String[] placas;
    String[] horas;

  
    public ejercicio1(int dato_cantidad, String[] dato_placas, String[] dato_horas) {
        this.cantidad = dato_cantidad;
        this.placas = dato_placas;
        this.horas = dato_horas;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String[] getPlacas() {
        return placas;
    }

    public void setPlacas(String[] placas) {
        this.placas = placas;
    }

    public String[] getHoras() {
        return horas;
    }

    public void setHoras(String[] horas) {
        this.horas = horas;
    }

  
    public String mostrarResumen() {
        String acumulador = "Resumen de Vehiculos Registrados \n";
        
        for (int i = 0; i < this.cantidad; i++) {
            acumulador += "Vehiculo " + (i + 1) + " | Placa: " + this.placas[i] + " | Hora de ingreso: " + this.horas[i] + "\n";
        }
        
        return acumulador;
    }
}