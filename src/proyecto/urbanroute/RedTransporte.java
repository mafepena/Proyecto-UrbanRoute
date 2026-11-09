/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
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
        Estacion estacion = tabla.buscar(id);
        if (estacion == null) {
            return false;
        }
        Enlace[] enlaces = estacion.getConexiones().aArreglo();
        for (int i = 0; i < enlaces.length; i++) {
            enlaces[i].getDestino().getConexiones().eliminar(id);
            cantidadConexiones--;
        }
        tabla.eliminar(id);
        return true;
    }
    /**
     * Obtiene una estación dada su id
     *
     * @param id identificador de la estación
     * @return la estación, o {@code null} si no existe
     */
    public Estacion obtenerEstacion(String id) {
        return tabla.buscar(id);
    }

    /**
     * Entrega las estaciones vecinas (conexiones) de una estación.
     *
     * @param id identificador de la estación
     * @return arreglo de enlaces, o {@code null} si la estación no existe
     */
    public Enlace[] obtenerVecinos(String id) {
        Estacion e = tabla.buscar(id);
        return e == null ? null : e.getConexiones().aArreglo();
    }

    /**
     * Entrega todas las estaciones ordenadas por id para que los resultados sean
     * siempre iguales (la tabla hash no garantiza orden).
     *
     * @return arreglo de estaciones ordenado por id
     */
    public Estacion[] obtenerEstaciones() {
        Estacion[] todas = tabla.obtenerTodas();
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


