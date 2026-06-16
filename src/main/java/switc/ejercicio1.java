package switc;

public class ejercicio1 {
    String tipo = "";
    int cantidad = 0;

    public ejercicio1(String dato_tipo, int dato_cantidad) {
        this.tipo = dato_tipo;
        this.cantidad = dato_cantidad;
    }

    public void calcular_total() {
        if (this.cantidad <= 0) {
            System.out.println("La cantidad de unidades debe ser un numero positivo");
        } else {
            int precioBase = 0;
            double descuento = 0;

            switch (this.tipo) {
                case "A":
                    precioBase = 10000;
                    descuento = 0.10; 
                    break;
                case "V":
                    precioBase = 20000;
                    descuento = 0.05; 
                    break;
                case "E":
                    precioBase = 50000;
                    descuento = 0.0;  
                    break;
            }

            double costoSinDescuento = precioBase * this.cantidad;
            double costoFinal = costoSinDescuento - (costoSinDescuento * descuento);

            System.out.println("Costo sin descuento: " + costoSinDescuento);
            System.out.println("Costo total con descuento: " + costoFinal);
        }
    }
}