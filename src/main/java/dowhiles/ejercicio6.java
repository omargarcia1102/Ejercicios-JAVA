package dowhiles;

public class ejercicio6 {
    private String producto;
    private double precio;

    public ejercicio6(String producto, double precio) {
        this.producto = producto;
        this.precio = precio;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


    public String mostrarVenta() {
        return "Producto: " + producto + " | Precio: $" + precio;
    }
}