/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;
/**
 * 
 * @author Grupo 1-J
 * @param <T> 
 */
public class Lista <T>{
    /** Primer nodo de la lista. */
    private Nodo<T> pFirst;
    
    /** Cantidad de nodos. */
    private int iN;
/**
 * Crea una lista. */
    public Lista() {
        this.pFirst = null;
        this.iN = 0;
    }
    /**
     * cantidad de elemento en la lista
     * 
     * @return numero de nodos
     */
    public int tamano(){
        return iN;
    }
    
    /**
     * Revisa si la lista tiene elementos
     * 
     * @return (@code true) si esta vacia.
     */
    public boolean esVacio(){
        if (this.pFirst == null){
            return true;
        }else {
            return false;
        }
    }
    
    /**
    *El primer nodo de la lista.
    * 
    * @return el primer nodo, o null si la lista esta vacia
    */
    public Nodo<T> primero(){
        return pFirst;
    }
    
    /**
    *  Último nodo de la lista. Como la lista solo guarda el primero, se llega al
    * último recorriendo desde {@code pFirst}: cuesta O(n).
    * 
    * @return el ultimo nodo de la lista.
    */
    public Nodo<T> ultimo(){
        Nodo<T> pAux = primero();
        if (esVacio()){
            return null;
        }
        while (pAux.getSiguiente() != null ){
            pAux = pAux.getSiguiente();
        }
        return pAux;
    }
    
    /**
     * Nodo que sigue a uno dado.
     * 
     * @param p nodo de referencia
     * @return el siguiente del nodo en la lista
     */
    public Nodo<T> proximo(Nodo p){
        return p.getSiguiente(); 
    }
    
    /**
     * postInsertar: inserta un dato justo después de un nodo.
     * Si la lista está vacía, el dato queda como primer nodo y {@code pValor} se ignora.
     * 
     * @param informacion dato del nodo a guardar
     * @param pNodo nodo despues del cual se va a insertar (debe estar en la lista)
     * @return el nodo nuevo que se inserto en la lista
     */
    public Nodo<T> postInsertar(T informacion, Nodo<T> pNodo){
        Nodo<T> pNuevo = new Nodo<>(informacion);
        if (!esVacio()){
            if (pNodo != null){
                pNuevo.setSiguiente(pNodo.getSiguiente());
                pNodo.setSiguiente(pNuevo);
            iN ++;
            }
        }else{
            this.pFirst = pNuevo;
            pNuevo.setSiguiente(null);
            iN ++;
        }
        return pNuevo;
    }
    
    /**
     * preInsertar: inserta un dato justo antes de un nodo.
     * Si la lista está vacía, el dato queda como primer nodo y {@code pValor} se ignora.
     * Para insertar al inicio de la lista basta pasar {@code primero()}.
     * 
     * @param informacion dato del nodo a guardar
     * @param pNodo nodo antes del cual se va a insertar (debe estar en la lista)
     * @return el nodo nuevo que se inserto en la lista
     */
    public Nodo<T> preInsertar(T informacion, Nodo<T> pNodo){
        Nodo<T> pNuevo = new Nodo<>(informacion);
        if (!esVacio()){
            if (pNodo != null){
                if  (this.primero() != pNodo){
                    Nodo<T> pAux = this.primero();
                    while (proximo(pAux) != pNodo && proximo(pAux) != null){
                        pAux = proximo(pAux);
                    }
                    if (pAux.getSiguiente() != null){
                        pNuevo.setSiguiente(pNodo);
                        pAux.setSiguiente(pNuevo);
                    }else{
                        throw new IllegalArgumentException("El nodo de referencia no esta en la lista");
                    }
                }else {
                    pNuevo.setSiguiente(pNodo);
                    pFirst = pNuevo;
                }
                iN ++;
            }else{
                throw new IllegalArgumentException("El nodo de referencia no puede ser nulo");
            }
        }else {
            pFirst = pNuevo;
            iN++;
            
        }
        return pNuevo;
    }
    
    /**
     * Elimina un nodo de la lista.
     * 
     * @param pNodo nodo que se quiere eliminar
     * @return true si lo elimino y falso si no lo elimino
     */
    public boolean eliminarNodo(Nodo<T> pNodo){
        if (pNodo == null || esVacio()){
            return false;
        }
        if (pNodo == pFirst){
            pFirst = pNodo.getSiguiente();
            pNodo.setSiguiente(null);
            iN --;
            return true;
        }else{
            Nodo<T> pAux = primero();
            while (pAux.getSiguiente() != pNodo && pAux.getSiguiente() != null){
                pAux = pAux.getSiguiente();
            }
            if (pAux.getSiguiente() != null){
                pAux.setSiguiente(pNodo.getSiguiente());
                pNodo.setSiguiente(null);
                iN --;
                return true; 
            }else{
                return false;
            }
        }
    }
    /**
     * Lee el dato de un nodo.
     *
     * @param nodo nodo a leer
     * @return dato guardado en el nodo
     */
    public T leer(Nodo<T> nodo) {
        return nodo.getInfo();
    }
}
