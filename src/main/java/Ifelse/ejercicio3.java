/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ifelse;

/**
 *
 * @author Equipo
 */
public class ejercicio3 {
    int temperatura = 0;

    public ejercicio3(int dato_temperatura) {
        this.temperatura=dato_temperatura;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
    
    public void sensor(){
        if(this.temperatura<=25 && this.temperatura>=18){
            System.out.println("La temperatura es adecuada");
        }
        else{
            System.out.println("La temperatura esta fuera del rango deseado");
        }
    }
  
}
