/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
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
    private int indice;

    public Estacion(String id, String nombre, String zona, String linea, int capacidad) {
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
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getZona() {
        return zona;
    }

    public String getLinea() {
        return linea;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public ListaAdyacencias getConexiones() {
        return conexiones;
    }
    
    
    public int getCantEnlaces(){
        return conexiones.tamano();
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
    }
    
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
