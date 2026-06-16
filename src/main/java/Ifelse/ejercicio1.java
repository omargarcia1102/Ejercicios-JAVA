
package Ifelse;


public class ejercicio1 {
    
    public int pisoair =0;

    public ejercicio1(int dato_piso) {
      this.pisoair=dato_piso;
    }

    public int getPisoair() {
        return pisoair;
    }

    public void setPisoair(int pisoair) {
        this.pisoair = pisoair;
    }
    
    public void verificar_piso(){
        if(this.pisoair>10){
            System.out.println("No existe ese piso, inserte piso valido (1-10)");
        }
        else{
            System.out.println("Llendo al piso "+this.pisoair);
        }
    }

   
    
}
