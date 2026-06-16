package whiles;

public class ejercicio2 {
    private String producto;
    private double precio;
    private int cantidad;

    public ejercicio2(String producto, double precio, int cantidad) {
        this.producto = producto;
        this.precio = precio;
        this.cantidad = cantidad;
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

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    
    public double calcularTotal() {
        return precio * cantidad;
    }

    public String mostrarProducto() {
        return producto + " x" + cantidad + " = $" + calcularTotal();
    }
}