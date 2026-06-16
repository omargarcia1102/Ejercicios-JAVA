
package Ifelse;


public class ejercicio4 {
    int umbral_alerta=40;
    int temperatura=0;

    public ejercicio4(int dato_temperatura) {
        this.temperatura=dato_temperatura;      
    }

    public int getUmbral_alerta() {
        return umbral_alerta;
    }

    public void setUmbral_alerta(int umbral_alerta) {
        this.umbral_alerta = umbral_alerta;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
    
    public void simular_sensor(){
         if(this.temperatura>this.umbral_alerta){
             System.out.println("La temperatura ha superado el umbral permitido");
         }
         else{
             System.out.println("La temperatura es normal");
         } 
    
    }
    
    
}
