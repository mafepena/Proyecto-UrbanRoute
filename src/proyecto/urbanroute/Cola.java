/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Cola de estaciones (FIFO, el primero en entrar es el primero en salir).
 * Se usa en el recorrido en anchura (BFS) de {@link DetectorSubRedes}.
 * Utiliza una {@link Lista} y guarda su propia referencia al último nodo
 * ({@code pLast}), donde encolar y desencolar cuestan O(1) aunque la lista solo
 * conozca su primer nodo.
 *
 * @author Grupo 1-J
 */
public class Cola {

    /** Lista que guarda los elementos en orden de llegada. */
    private final Lista<Estacion> elementos = new Lista<>();

    /** Último nodo de la cola (donde se encola). */
    private Nodo<Estacion> pLast = null;

    /**
     * Agrega una estación al final de la cola.
     *
     * @param estacion estación a encolar
     */
    public void encolar(Estacion estacion) {
        pLast = elementos.postInsertar(estacion, pLast);
    }

    /**
     * Elimina y devuelve la estación que está al frente.
     *
     * @return la estación que llevaba más tiempo esperando
     * @throws IllegalStateException si la cola está vacía
     */
    public Estacion desencolar() {
        if (elementos.esVacio()) {
            throw new IllegalStateException("La cola está vacía.");
        }
        Nodo<Estacion> primero = elementos.primero();
        elementos.eliminarNodo(primero);
        if (elementos.esVacio()) {
            pLast = null;
        }
        return primero.getInfo();
    }

    /**
     * Indica si la cola no tiene elementos.
     *
     * @return {@code true} si está vacía
     */
    public boolean estaVacia() {
        return elementos.esVacio();
    }

    /**
     * Cantidad de estaciones en la cola.
     *
     * @return número de elementos
     */
    public int tamano() {
        return elementos.tamano();
    }
}