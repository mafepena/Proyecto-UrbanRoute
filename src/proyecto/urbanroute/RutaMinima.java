/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Consulta de una ruta, muestra la secuencia de estaciones del camino más
 * corto y el tiempo total del viaje.
 *
 * @author Grupo 1-J
 */
public class RutaMinima {

    /** Estaciones de la ruta desde el origen hasta el destino. */
    private final Estacion[] estaciones;

    /** Suma de los tiempos de todos los tramos en minutos. */
    private final double tiempoTotal;

    /**
     * Crea el resultado de una ruta.
     *
     * @param estaciones estaciones del camino en orden (origen primero)
     * @param tiempoTotal tiempo total en minutos
     */
    public RutaMinima(Estacion[] estaciones, double tiempoTotal) {
        this.estaciones = estaciones;
        this.tiempoTotal = tiempoTotal;
    }

    /** @return estaciones de la ruta en orden */
    public Estacion[] getEstaciones() {
        return estaciones;
    }

    /** @return tiempo total en minutos */
    public double getTiempoTotal() {
        return this.tiempoTotal;
    }

    /** @return cantidad de tramos (estaciones menos uno) */
    public int cantidadTramos() {
        return this.estaciones.length - 1;
    }
}

