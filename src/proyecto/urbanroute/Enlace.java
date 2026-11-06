/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 *
 * @author Dell
 */
public class Enlace {
    private Estacion destino;
    private double tiempo;
    
    public Enlace (Estacion destino, double tiempo){
        if (destino != null && tiempo > 0){    
        this.destino = destino;
        this.tiempo = tiempo;
        }
    }
    public Estacion getDestino(){
        return destino;
    }
    public double getTiempo(){
        return this.tiempo;
    }
    public void setTiempo(double tiempoNuevo){
        if (tiempo > 0){
            this.tiempo = tiempoNuevo;            
        }
    }
   
}
