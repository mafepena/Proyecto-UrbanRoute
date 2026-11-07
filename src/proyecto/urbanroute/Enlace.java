/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 *
 * @author Grupo 1-J
 */
public class Enlace {
    private Estacion destino;
    private double tiempo;
    
    /**
     * Crea un enlace
     * 
     * @param destino Estacion a la que se llega
     * @param tiempo el tiempo que se tarda en llegar
     */
    public Enlace (Estacion destino, double tiempo){
        if (destino != null && tiempo > 0){    
        this.destino = destino;
        this.tiempo = tiempo;
        }
    }
    /** * @return la estacion a la que se va a llegar*/
    public Estacion getDestino(){
        return destino;
    }
    /**
     * 
     * @return el tiempo en que se tarda en llegar
     */
    public double getTiempo(){
        return this.tiempo;
    }
    
    /**
     * Para cambiar el tiempo de viaje entre una estacion y otra
     * 
     * @param tiempoNuevo El timepo nuevo que se asignara.
     */
    public void setTiempo(double tiempoNuevo){
        if (tiempo > 0){
            this.tiempo = tiempoNuevo;            
        }
    }
   
}
