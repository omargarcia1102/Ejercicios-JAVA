package fors;

public class ejercicio2 {
    int cantidad;
    String[] productos;
    double[] precios;

    public ejercicio2(int dato_cantidad, String[] dato_productos, double[] dato_precios) {
        this.cantidad = dato_cantidad;
        this.productos = dato_productos;
        this.precios = dato_precios;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String[] getProductos() {
        return productos;
    }

    public void setProductos(String[] productos) {
        this.productos = productos;
    }

    public double[] getPrecios() {
        return precios;
    }

    public void setPrecios(double[] precios) {
        this.precios = precios;
    }

    public String mostrarCompra() {
        String recibo = "Lista del Carrito \n";
        double total = 0;
        
        for (int i = 0; i < this.cantidad; i++) {
            recibo += "- " + this.productos[i] + " : $" + this.precios[i] + "\n";
            total += this.precios[i]; 
        }
        
        recibo += "-------------------------\n";
        recibo += "Total de la compra: $" + total;
        
        return recibo;
    }
}