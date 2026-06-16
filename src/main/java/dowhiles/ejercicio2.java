package dowhiles;

public class ejercicio2 {
    private String opcion;
    private double precio;

    public ejercicio2(String opcion) {
        this.opcion = opcion;
        if (opcion.equals("1")) {
            this.precio = 10000;
        } else if (opcion.equals("2")) {
            this.precio = 7000;
        } else if (opcion.equals("3")) {
            this.precio = 5000;
        } else {
            this.precio = 0;
        }
    }

    public String getOpcion() {
        return opcion;
    }

    public void setOpcion(String opcion) {
        this.opcion = opcion;
    }

    public double getPrecio() { return precio; }

    public String mostrarPedido() {
        if (precio == 0) return "Opcion invalida";
        return "Pedido agregado - $" + precio;
    }
}