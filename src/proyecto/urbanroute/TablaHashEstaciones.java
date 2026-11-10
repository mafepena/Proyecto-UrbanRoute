/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;
/**
 * Tabla hash que guarda las estaciones usando su identificador como clave.
 * Las colisiones se resuelven con encadenamiento separado, cada posición del
 * arreglo tiene una {@link Lista} de estaciones. Cuando el factor de carga supera
 * 0,75 la tabla duplica su tamaño y vuelve a distribuir las estaciones.
 * Buscar, insertar y eliminar cuestan O(1) en promedio.
 * @author Grupo 1-J
 */
public class TablaHashEstaciones {

    /** Capacidad inicial del arreglo de cubetas. */
    private static final int CAPACIDAD_INICIAL = 16;

    /** Factor de carga a partir del cual se agranda la tabla. */
    private static final double FACTOR_CARGA_MAXIMO = 0.75;

    /** Arreglo de cubetas, cada una es una lista o {@code null} si nunca se usó. */
    private Lista<Estacion>[] cubetas;

    /** Cantidad de estaciones guardadas. */
    private int cantEstaciones;

    /** Crea una tabla vacía con la capacidad inicial. */
    public TablaHashEstaciones() {
        this.cubetas = new Lista[CAPACIDAD_INICIAL];
        this.cantEstaciones = 0;
    }

    /**
     * Calcula la posición de una clave en el arreglo, con un polinomio de base 31.
     * @param clave     identificador de la estación
     * @param capacidad tamaño del arreglo de cubetas
     * @return posición entre 0 y capacidad - 1
     */
    private int funcionHash(String clave, int capacidad) {
        long h = 0;
        for (int i = 0; i < clave.length(); i++) {
            h = (h * 31 + clave.charAt(i)) % capacidad;
        }
        return (int) h;
    } 
    
    /**
     * Busca el nodo de una estación dentro de su cubeta.
     * @param id identificador buscado
     * @return nodo encontrado o {@code null}
     */
    private Nodo<Estacion> buscarNodo(String id) {
        int indice = funcionHash(id, cubetas.length);
        Lista<Estacion> cubeta = cubetas[indice];
        if (cubeta == null) {
            return null;
        }
        
        Nodo<Estacion> pAux = cubeta.primero();
        while (pAux != null){
            Estacion estacion = cubeta.leer(pAux);
            if (estacion.getId().equals(id)){
                return pAux;
            }
            pAux = cubeta.proximo(pAux);
        }
        return null;
    }

    /**
     * Inserta una estación. Si ya existe una con el mismo id no la reemplaza.
     *
     * @param estacion estación a guardar
     * @return {@code true} si se insertó; {@code false} si el id ya existía
     */
    public boolean insertar(Estacion estacion) {
        if (buscarNodo(estacion.getId()) != null) {
            return false;
        }
        //Verifica si es necesario agrandar la tabla(redimensionar)
        if ((double) (cantEstaciones + 1) / cubetas.length > FACTOR_CARGA_MAXIMO) {
            redimensionar();
        }
        aggEstacion(cubetas, estacion);
        cantEstaciones++;
        return true;
    }
    
    /**
     * Pone una estación en su cubeta dentro de un arreglo dado.
     *
     * @param cubDestino arreglo de cubetas
     * @param estacion estación a colocar
     */
    private void aggEstacion(Lista<Estacion>[] cubDestino, Estacion estacion) {
        int posi = funcionHash(estacion.getId(), cubDestino.length);
        if (cubDestino[posi] == null) {
            cubDestino[posi] = new Lista<>();
        }
        cubDestino[posi].preInsertar(estacion, cubDestino[posi].primero());
    }
    
    /**
     * Guarda todas las estaciones en un arreglo sin orden.
     *
     * @return arreglo con las estaciones guardadas
     */
    public Estacion[] obtenerEstac() {
        Estacion[] resultado = new Estacion[cantEstaciones];
        int contador = 0;
        for (int c = 0; c < cubetas.length; c++) {
            Lista<Estacion> cubeta = cubetas[c];
            if (cubeta == null) {
                continue;
            }
            
            Nodo<Estacion> pAux = cubeta.primero();
            while (pAux != null){
                Estacion estacion = cubeta.leer(pAux);
                resultado[contador] = estacion;
                contador ++;
                pAux = cubeta.proximo(pAux);
            }            
        }
        return resultado;
    }
    
    /** Duplica el arreglo de cubetas y vuelve a colocar todas las estaciones. */
    private void redimensionar() {
        Estacion[] todas = obtenerEstac();
        this.cubetas = new Lista[cubetas.length * 2];
        for (int i = 0; i < todas.length; i++) {
            aggEstacion(cubetas, todas[i]);
        }
    }
    
    /**
     * Busca una estación por su id.
     * @param id identificador buscado
     * @return la estación o {@code null} si no existe
     */
    public Estacion buscarEstacion(String id) {
        if (id == null) {
            return null;
        }
        Nodo<Estacion> nodo = buscarNodo(id);
        if(nodo == null){
            return null;
        }
        else{
            return nodo.getInfo();
        }
    }

    /**
     * Elimina una estación por su id.
     *
     * @param id identificador de la estación
     * @return {@code true} si se eliminó, {@code false} si no existía
     */
    public boolean eliminar(String id) {
        if (id == null) {
            return false;
        }
        Nodo<Estacion> nodo = buscarNodo(id);
        if (nodo == null) {
            return false;
        }
        int indice = funcionHash(id, cubetas.length);
        cubetas[indice].eliminarNodo(nodo);
        cantEstaciones--;
        return true;
    }
    
    /**
     * Cantidad de estaciones guardadas.
     *
     * @return número de estaciones
     */
    public int tamano() {
        return this.cantEstaciones;
    }
}
