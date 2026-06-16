
package Ifelse;


public class ejercicio5 {
    int piso_deseado=0;
    int temperatura=0;

    public ejercicio5(int dato_piso, int dato_temperatura) {
        this.piso_deseado=dato_piso;
        this.temperatura=dato_temperatura;
    }

    public int getPiso_deseado() {
        return piso_deseado;
    }

    public void setPiso_deseado(int piso_deseado) {
        this.piso_deseado = piso_deseado;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
    
    public void simulador_ascensor(){
        if(this.temperatura>=18 && this.temperatura<=25 && piso_deseado<=10 ){
            System.out.println("La temperatura esta aceptable..llendo al piso "+this.piso_deseado);
        }
        else if(this.temperatura>=18 && this.temperatura<=25 && piso_deseado>10){
            System.out.println("La temperatura esta aceptable pero el piso no es valido");    
        }
        else if((this.temperatura<18 || this.temperatura>25) && piso_deseado<=10 ){
            System.out.println("La temperatura no es adecuada y no permite el movimiento del ascensor pero el piso es valido");
        }            
        else{
            System.out.println("La temperatura no es adecuada y el piso tampoco por lo que no permite el movimiento del ascensor");
        }
    }
    
    
}
