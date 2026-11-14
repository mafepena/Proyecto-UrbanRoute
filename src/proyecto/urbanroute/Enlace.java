/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Representa una conexión (arista) que sale de una estación hacia otra.
 * 
 * Cada {@code Enlace} guarda la estación a la que se llega y el tiempo de viaje
 * en minutos. Como la red es no dirigida,
 * cada conexión real se guarda dos veces: un enlace en la estación A hacia B y
 * otro en la estación B hacia A.
 * 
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
     * @throws IllegalArgumentException Si el destino es null o el tiempo es negativo
     */
    public Enlace (Estacion destino, double tiempo){
        if (destino != null && tiempo > 0){    
            this.destino = destino;
            this.tiempo = tiempo;
        }else{
            throw new IllegalArgumentException("El destino o el tiempo del enlace son invalidos.");
        }
    }
    
    /** 
     * Obtiene la estacion destino.
     *
     * @return la estacion a la que se va a llegar*/
    public Estacion getDestino(){
        return destino;
    }
    /**
     * Obtiene el tiempo de viaje.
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
     * @throws IllegalArgumentException si el tiempo es negativo
     */
    public void setTiempo(double tiempoNuevo){
        if (tiempoNuevo > 0){
            this.tiempo = tiempoNuevo;            
        }else{
            throw new IllegalArgumentException("El tiempo debe ser positivo.");
        }
    }
   
}
