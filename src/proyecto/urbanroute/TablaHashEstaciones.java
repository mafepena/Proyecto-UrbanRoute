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
        cubetas = crearArreglo(CAPACIDAD_INICIAL);
        cantEstaciones = 0;
    }

    /**
     * Crea un arreglo de cubetas vacías.
     * @param tamano cantidad de cubetas
     * @return arreglo nuevo con todas las posiciones en {@code null}
     */
    private Lista<Estacion>[] crearArreglo(int tamano) {
        return (Lista<Estacion>[]) new Lista[tamano];
    }  
}
