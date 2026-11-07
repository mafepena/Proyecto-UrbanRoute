/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Pila de estaciones (LIFO, el ultimo en entrar es el primero en salir).
 * Se usa en el recorrido en profundidad (DFS) de {@link DetectorSubRedes}.
 * Utiliza una {@link Lista}: el tope de la pila es el primer nodo de la lista, 
 * donde apilar preInsertar antes del primero y desapilar eliminar el primero cuestan O(1).
 * @author Grupo 1-J
 */
public class Pila {

    /** Lista que su primer elemento es la cima de la pila. */
    private final Lista<Estacion> elementos = new Lista<>();

    /**
     * Pone una estacion de primera en la pila.
     *
     * @param estacion estacion a apilar
     */
    public void apilar(Estacion estacion) {
        elementos.preInsertar(estacion, elementos.primero());
    }

    /**
     * Elimina y devuelve la primera estación.
     *
     * @return la última estación apilada
     * @throws IllegalStateException si la pila está vacía
     */
    public Estacion desapilar() {
        if (elementos.esVacio()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        Nodo<Estacion> cima = elementos.primero();
        elementos.eliminarNodo(cima);
        return cima.getInfo();
    }

    /**
     * Indica si la pila no tiene elementos.
     *
     * @return {@code true} si está vacía
     */
    public boolean estaVacia() {
        return elementos.esVacio();
    }

    /**
     * Cantidad de estaciones en la pila.
     *
     * @return número de elementos
     */
    public int tamano() {
        return elementos.tamano();
    }
}
