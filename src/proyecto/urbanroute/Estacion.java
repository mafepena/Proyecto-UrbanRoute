/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
  * Representa una estación de la red de transporte (un nodo del grafo).
 * Una estación tiene como datos (identificador, nombre, línea, zona y capacidad)
 * y la lista de conexiones que salen de ella ({@link ListaAdyacencias}).
 * Tiene un campo auxiliar {@code indice} que los algoritmos de recorrido usan
 * para guardar resultados en arreglos.
 *
 * @author Grupo 1-J
 */
public class Estacion {
    private final String id;
    private String nombre;
    private String zona;
    private String linea;
    private int capacidad;
    private ListaAdyacencias conexiones;
    
    /** Poscicion temporal de la estacion utilizada 
     * por los algoritmos (BFS, DFS, Dijkstra)
     */
    private int indice;
/**
 * Crea una Estacion.
 * 
 * @param id la identificacion de la estacion.
 * @param nombre como se le va a llamar.
 * @param zona la zona en la ciudad.
 * @param linea la linea a la cual pertenece.
 * @param capacidad la capacidad de personas que pueden estar ahi.
 */
    public Estacion(String id, String nombre, String linea, String zona, int capacidad) {
        /**
         * Cada condicional evita que el programa de errores, evalua y revisa que sea valido la informacion dada.
         */
        if (id == null || id.isEmpty() ){
            throw new IllegalArgumentException("El id no puede estar vacio");
        }
        if (capacidad < 0){
            throw new IllegalArgumentException("La capacidad no puede ser negativa");
        }
        if (nombre != null){
            this.nombre = nombre.trim();
        }else{
            this.nombre = "";
        }
        if (zona != null){
            this.zona = zona.trim();
        }else{
            this.zona = "";
        }
        if (linea != null){
            this.linea = linea.trim();
        }else{
            this.linea = "";
        }
        
        this.capacidad = capacidad;
        this.id = id.trim();
        this.indice = -1;
        this.conexiones = new ListaAdyacencias();
    }
/**
 * Obtiene la identificacion de la estacion
 * 
 * @return la identificacion de la estacion
 */
    public String getId() {
        return this.id;
    }
/**
 * @return el nombre de la estacion
 */
    public String getNombre() {
        return this.nombre;
    }
/**
 * @return la zona de la ciudad de la estacion.
 */
    public String getZona() {
        return this.zona;
    }
/**
 * @return la linea a la cual pertenece la estacion
 */
    public String getLinea() {
        return this.linea;
    }
/**
 * @return la cantidad de personas que puede haber en la estacion.
 */
    public int getCapacidad() {
        return this.capacidad;
    }
/**
 * @return los enlaces que va a tener la estacion
 */
    public ListaAdyacencias getConexiones() {
        return this.conexiones;
    }
    
    /**
 * @return la cantidad de conexiones que va a tener la estacion
 */
    public int getCantEnlaces(){
        return this.conexiones.tamano();
    }
    
/**
 * @return posición temporal usada por los algoritmos.
 */
    public int getIndice() {
        return this.indice;
    }
    
/**
 * @param indice ,nueva posición temporal usada por los algoritmos .
 */
    public void setIndice(int indice) {
        this.indice = indice;
    }
    
    /**
     * Para modificar los datos de una estacion.
     * 
     * @param nombre el nuevo nombre de la estacion.
     * @param linea la nueva linea a la que pertenece.
     * @param zona la zona en la que esta ubicada.
     * @param capacidad la cantidad de personas que puede haber en ella.
     */
    public void modificarDatos(String nombre, String linea, String zona, int capacidad){
        if(capacidad < 0){
            throw new IllegalArgumentException("La capacidad no puede ser negativa");
        }
        this.nombre = nombre.trim();
        this.linea = linea.trim();
        this.zona = zona.trim();
        this.capacidad = capacidad;

    }

}
