
package Ifelse;

public class ejercicio2 {
    int peso = 0;
    int piso = 0;

    public ejercicio2(int dato_peso, int dato_piso) {
       this.peso = dato_peso;
       this.piso = dato_piso;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }
    
    public void ascensor(){
        if (this.peso>500 && this.piso>10){
            System.out.println("El ascensor esta sobrecargado y el piso no existe");
        }
        else if (this.peso>500 && this.piso<=10)
            System.out.println("El ascensor esta sobrecargado");
        
        else if(this.peso<=500 && this.piso>10){
            System.out.println("No existe ese piso, inserte piso valido (1-10)");
        }
        
        else{
            System.out.println("El ascensor se mueve al piso deseado");
        }
    }
    
}
