/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 *
 * @author Dell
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
     * @return la cantidad de enlaces que hay.
     */
    public int tamano(){
        return this.enlaces.tamano();
    }
    
    /**
     * se pre-agrega/inserta un nuevo enlace a la lista de enlaces
     * 
     * @param enlaceNuevo Enlace a insertar en la lista de enlaces.
     */
    public void preAgregarEnlace(Enlace enlaceNuevo){
        this.enlaces.preInsertar(enlaceNuevo, null);
    }
    
    /**
     * se post-agrega/inserta un nuevo enlace a la lista de enlaces
     * 
     * @param enlaceNuevo Enlace a insertar en la lista de enlaces.
     */
    public void postAgregarEnlace(Enlace enlaceNuevo){
        this.enlaces.postInsertar(enlaceNuevo, null);
    }

    /**
     * Se elimina un enlace de la lista de enlaces
     * 
     * @param idEstacion el id de la estacion con la cual se va a eliminar el enlace
     * @return true si se elimino con exito. False si no se pudo eliminar.
     */
    public boolean eliminarEnlace(String idEstacion){
        if (idEstacion != null && !idEstacion.isEmpty()){
            Nodo <Enlace> pAux = new Nodo(idEstacion);
            return this.enlaces.eliminarNodo(pAux);

        }else{
            return false;
        }
    }
}
