/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 *
 * Lista de adyacencias de una estación: guarda los {@link Enlace} que salen de ella.
 * Usa internamente una {@link Lista} de enlaces. Insertar cuesta O(1); buscar y
 * eliminar cuestan O(k), donde k es el grado de la estación.
 * 
 * @author Grupo 1-J
 */
public class ListaAdyacencias {
    /**
     * Se declara la variable enlaces, que sera una lista de Enlaces.
     */
    private final Lista<Enlace> enlaces;
    
    /**
     * Crea una Lista de Adyacencia.
     */
    public ListaAdyacencias(){
        this.enlaces = new Lista<>();
    }
    
    /**
     * El tamano de la lista
     * 
     * @return la cantidad de enlaces que hay.
     */
    public int tamano(){
        return this.enlaces.tamano();
    }
    
    /**
     * se pre-agrega/inserta un nuevo enlace a la lista de enlaces
     * 
     * @param enlaceNuevo Enlace a insertar en la lista de enlaces.
     * @throws IllegalArgumentException si el enlace es nulo
     */
    public void preAgregarEnlace(Enlace enlaceNuevo){
        if (enlaceNuevo != null){
            this.enlaces.preInsertar(enlaceNuevo, enlaces.primero());
        }else{
            throw new IllegalArgumentException("No se puede agregar un enlace nulo.");
        }
    }
    
    /**
     * se post-agrega/inserta un nuevo enlace a la lista de enlaces
     * 
     * @param enlaceNuevo Enlace a insertar en la lista de enlaces.
     * @throws IllegalArgumentException si el enlace es nulo
     */
    public void postAgregarEnlace(Enlace enlaceNuevo){
        if (enlaceNuevo != null){
          this.enlaces.postInsertar(enlaceNuevo, enlaces.ultimo());  
        }else{
          throw new IllegalArgumentException("No se puede agregar un enlace nulo.");
        }
        
    }

    /**
     * Se elimina un enlace de la lista de enlaces
     * 
     * @param idEstacion el id de la estacion con la cual se va a eliminar el enlace
     * @return true si se elimino con exito. False si no se pudo eliminar.
     */
    public boolean eliminarEnlace(String idEstacion){
        if (idEstacion != null && !idEstacion.isEmpty()){
            Nodo <Enlace> pAux = buscarNodo(idEstacion);
            if (pAux == null){
                return false;
            }
            return this.enlaces.eliminarNodo(pAux);
        }
        return false;
    }
    /**
     * Copia los enlaces a un arreglo para recorrerlos con un {@code for}.
     * 
     * @return arreglo con los enlaces, en el orden en que se agregaron.
     */
    public Enlace[] arregloEnlaces() {
        Enlace[] resultado = new Enlace[enlaces.tamano()];
        int contador = 0;

        Nodo<Enlace> pAux = enlaces.primero();
        while (pAux != null) {
            Enlace enlace = enlaces.leer(pAux);
            resultado[contador] = enlace;
            contador++;
            pAux = enlaces.proximo(pAux);
        }

            return resultado;
            
    }
 /**
     * Busca el nodo cuyo enlace lleva a una estación dada.
     *
     * @param idDestino id de la estación destino
     * @return el nodo encontrado, o {@code null} si no existe
     */
    private Nodo<Enlace> buscarNodo(String idDestino) {
        Nodo<Enlace> pAux = enlaces.primero();
        while (pAux != null) {
            Enlace enlace = enlaces.leer(pAux);
            if (enlace.getDestino().getId().equals(idDestino)) {
                return pAux;
            }
            pAux = enlaces.proximo(pAux);
        }
        return null;
    }

    
    /**
     * Busca el enlace que lleva a una estación dada.
     *
     * @param idDestino id de la estación destino
     * @return el enlace, o {@code null} si no existe
     */
    public Enlace buscar(String idDestino) {
        Nodo<Enlace> nodo = buscarNodo(idDestino);
        if (nodo == null){
            return null;
        }else{
            return enlaces.leer(nodo);
        }
    }
}
