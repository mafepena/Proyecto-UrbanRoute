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
    private final Lista<Enlace> enlaces;
    
    /**
     * Crea una Lista de Adyacencias.
     
     */
    public ListaAdyacencias(){
        this.enlaces = new Lista<>();
    }
    
    
    public int tamano(){
        return enlaces.tamano();
    }
    
    
    public void preAgregarEnlace(Enlace enlaceNuevo){
        this.enlaces.preInsertar(enlaceNuevo, null);
    }
    
    
    public void postAgregarEnlace(Enlace enlaceNuevo){
        this.enlaces.postInsertar(enlaceNuevo, null);
    }

    
    public boolean eliminarEnlace(String idEstacion){
        if (idEstacion != null && !idEstacion.isEmpty()){
            Nodo <Enlace> pAux = new Nodo(idEstacion);
            return this.enlaces.eliminarNodo(pAux);

        }else{
            return false;
        }
    }
}
