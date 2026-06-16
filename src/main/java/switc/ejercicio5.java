package switc;

public class ejercicio5 {
    int plato = 0;
    String pago = "";

    public ejercicio5(int dato_plato, String dato_pago) {
        this.plato = dato_plato;
        this.pago = dato_pago;
    }

    public void calcular_pedido() {
        int costoPlato = 0;

        switch (this.plato) {
            case 1:
                costoPlato = 12000; 
                break;
            case 2:
                costoPlato = 18000; 
                break;
            case 3:
                costoPlato = 15000; 
                break;
        }

        double descuento = 0;

        switch (this.pago) {
            case "efectivo":
                descuento = 0.10;
                break;
            case "tarjeta":
                descuento = 0.05; 
                break;
            case "cheque":
                descuento = 0.0;  
                break;
        }

        double totalDescuento = costoPlato * descuento;
        double costoFinal = costoPlato - totalDescuento;

        System.out.println("Costo base: " + costoPlato);
        System.out.println("Descuento aplicado: " + totalDescuento);
        System.out.println("Total a pagar: " + costoFinal);
    }
}