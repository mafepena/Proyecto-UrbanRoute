/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Nodo de una lista enlazada. Guarda un dato y la referencia al nodo que le sigue.
 * Es la pieza básica con la que se construyen {@link Lista}, {@link Cola},
 * {@link Pila} y las cadenas de colisiones de {@link TablaHashEstaciones}.
 * 
 *@param <T> tipo de los datos guardados
 *@author Grupo 1-J
 */
public class Nodo <T>{
    /**Nodo siguiente (o {@code null} si es el último). */
    private Nodo<T> pNext;
    /**Dato guardado en el nodo. */
    private T info;
    /**
    * Crea un Nodo
    * 
    * @param informacion informacion del Nodo a insertar.
    */
    public Nodo(T informacion){
        this.info = informacion;
        this.pNext = null;
    }
   
    /**
     * Muestra la informacion del nodo
     * 
     * @return dato guardado
     */
    public T getInfo(){
        return info;
    }
     
    /**
     * Cambiar el valor/dato/informacion de un nodo
     * 
     * @param dato la informacion nueva que entrara en el nodo.
     */
    public void setInfo(T dato){
        this.info = dato;
    }
    /**@return nodo siguiente, o {@code null} si no hay */
    public Nodo<T> getSiguiente(){
        return pNext;
    }
    
    /**
     * Cambia el pNext (a lo que apunta) el Nodo.
     * 
     * @param siguiente nodo nuevo al que apuntara este nodo
     */
    public void setSiguiente(Nodo<T> siguiente) {
        this.pNext = siguiente;
    }
}
