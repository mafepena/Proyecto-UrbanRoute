/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 *Grafo ponderado y no dirigido que representa la red de transporte.
 * Guarda todas las estaciones en una {@link TablaHashEstaciones} (para encontrarlas
 * por su id) y cada estación guarda sus conexiones en una {@link ListaAdyacencias}.
 * Esta clase es la única que modifica a la vez el grafo y la tabla hash, para que
 * ambos siempre estén consistentes.
 *
 * 
 * @author Grupo 1-J
 */
public class RedTransporte {

    /** Tabla hash con todas las estaciones de la red. */
    private final TablaHashEstaciones tabla;

    /** Cantidad de conexiones (cada conexión se cuenta una sola vez) */
    private int cantidadConexiones;

    /** Crea una red de transporte */
    public RedTransporte() {
        this.tabla = new TablaHashEstaciones();
        this.cantidadConexiones = 0;
    }

    /**
     * Agrega una estación a la red.
     *
     * @param estacion estación nueva
     * @return {@code true} si se agregó; {@code false} si ya existía una con ese id
     */
    public boolean agregarEstacion(Estacion estacion) {
        return tabla.insertar(estacion);
    }

    /**
     * Elimina una estación y todas las conexiones que llegan a ella o salen de ella.
     *
     * @param id identificador de la estación
     * @return {@code true} si se eliminó, {@code false} si no se encontro
     */
    public boolean eliminarEstacion(String id) {
        Estacion estacion = tabla.buscarEstacion(id);
        if (estacion == null) {
            return false;
        }
        Enlace[] enlaces = estacion.getConexiones().arregloEnlaces();
        for (int i = 0; i < enlaces.length; i++) {
            enlaces[i].getDestino().getConexiones().eliminarEnlace(id);
            cantidadConexiones--;
        }
        tabla.eliminar(id);
        return true;
    }
/**
     * Crea una conexión entre dos estaciones existentes (en ambos sentidos).
     *
     * @param idA    id de la primera estación
     * @param idB    id de la segunda estación
     * @param tiempo tiempo de viaje en minutos (tiene que ser mayor a cero)
     * @return {@code true} si se creó, {@code false} si falta una estación,
     *         son la misma estación o la conexión ya existía.
     */
    public boolean agregarConexion(String idA, String idB, double tiempo) {
        Estacion a = tabla.buscarEstacion(idA);
        Estacion b = tabla.buscarEstacion(idB);
        if (a == null || b == null || a == b) {
            return false;
        }
        if (a.getConexiones().buscar(idB) != null) {
            return false;
        }
        a.getConexiones().postAgregarEnlace(new Enlace(b, tiempo));
        b.getConexiones().postAgregarEnlace(new Enlace(a, tiempo));
        cantidadConexiones++;
        return true;
    }

    /**
     * Elimina la conexión entre dos estaciones.
     * 
     *
     * @param idA id de la primera estación
     * @param idB id de la segunda estación
     * @return {@code true} si se eliminó, {@code false} si no existía
     */
    public boolean eliminarConexion(String idA, String idB) {
        Estacion a = tabla.buscarEstacion(idA);
        Estacion b = tabla.buscarEstacion(idB);
        if (a == null || b == null) {
            return false;
        }
        boolean quitoA = a.getConexiones().eliminarEnlace(idB);
        boolean quitoB = b.getConexiones().eliminarEnlace(idA);
        if (quitoA && quitoB) {
            cantidadConexiones--;
            return true;
        }
        return false;
    }

    /**
     * Obtiene una estación dada su id
     *
     * @param id identificador de la estación
     * @return la estación, o {@code null} si no existe
     */
    public Estacion obtenerEstacion(String id) {
        return tabla.buscarEstacion(id);
    }

    /**
     * Entrega las estaciones vecinas (conexiones) de una estación.
     *
     * @param id identificador de la estación
     * @return arreglo de enlaces, o {@code null} si la estación no existe
     */
    public Enlace[] obtenerVecinos(String id) {
        Estacion e = tabla.buscarEstacion(id);
        return e == null ? null : e.getConexiones().arregloEnlaces();
    }

    /**
     * Entrega todas las estaciones ordenadas por id para que los resultados sean
     * siempre iguales (la tabla hash no garantiza orden).
     *
     * @return arreglo de estaciones ordenado por id
     */
    public Estacion[] obtenerEstaciones() {
        Estacion[] todas = tabla.obtenerEstac();
        for (int i = 1; i < todas.length; i++) {
            Estacion clave = todas[i];
            int j = i - 1;
            while (j >= 0 && todas[j].getId().compareTo(clave.getId()) > 0) {
                todas[j + 1] = todas[j];
                j--;
            }
            todas[j + 1] = clave;
        }
        return todas;
    }

    /**
     * Informa cuántas estaciones tiene la red.
     *
     * @return cantidad de estaciones
     */
    public int cantidadEstaciones() {
        return tabla.tamano();
    }

    /**
     * Informa cuántas conexiones tiene la red
     *
     * @return cantidad de conexiones
     */
    public int cantidadConexiones() {
        return cantidadConexiones;
    }
}


