/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Encuentra las subredes (componentes conexos) de la red de transporte.
 * Una subred es un grupo de estaciones que se pueden alcanzar entre sí, las estaciones
 * de subredes distintas no tienen ningún camino que las una. Se usa BFS
 * (recorrido en anchura) con una {@link Cola} para detectar las subredes, y
 * DFS (recorrido en profundidad) con una {@link Pila} para recorrer la red desde
 * una estación. Ambos cuestan O(V + E).
 * @author Grupo 1-J
 */
public class DetectorSubRedes {

    /**
     * Detecta todas las subredes de la red usando BFS.
     * @param red red de transporte a analizar
     * @return arreglo de subredes, cada subred es un arreglo de estaciones.
     * Si la red está vacía devuelve un arreglo de longitud 0
     */
    public Estacion[][] detectarSubRed(RedTransporte red) {
        Estacion[] estaciones = red.obtenerEstaciones();
        int cantEst = estaciones.length;
        for (int i = 0; i < cantEst; i++) {
            estaciones[i].setIndice(i);
        }
        boolean[] estVisitada = new boolean[cantEst];
        Estacion[][] subredes = new Estacion[cantEst][];
        int cantidad = 0;

        for (int j = 0; j < cantEst; j++) {
            if (estVisitada[j]) {
                continue;
            }
            Cola cola = new Cola();
            Estacion[] recorrido = new Estacion[cantEst];
            int cantVisitadas = 0;
            cola.encolar(estaciones[j]);
            estVisitada[j] = true;
            while (!cola.estaVacia()) {
                Estacion actual = cola.desencolar();
                recorrido[cantVisitadas++] = actual;
                Enlace[] conexEst = actual.getConexiones().arregloEnlaces();
                for (int k = 0; k < conexEst.length; k++) {
                    Estacion estacion = conexEst[k].getDestino();
                    if (!estVisitada[estacion.getIndice()]) {
                        estVisitada[estacion.getIndice()] = true;
                        cola.encolar(estacion);
                    }
                }
            }
            Estacion[] subRed = new Estacion[cantVisitadas];
            for (int i = 0; i < cantVisitadas; i++) {
                subRed[i] = recorrido[i];
            }
            subredes[cantidad++] = subRed;
        }

        Estacion[][] resultado = new Estacion[cantidad][];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = subredes[i];
        }
        return resultado;
    }
    
    /**
     * Recorre en profundidad (DFS) la red empezando por una estación.
     * Solo pasa por las estaciones de la misma subred que la de origen.
     * @param red      red de transporte
     * @param idOrigen id de la estación donde empieza el recorrido
     * @return estaciones en el orden en que fueron visitadas o {@code null}
     * si la estación de origen no existe
     */
    public Estacion[] recorrerProfundidad(RedTransporte red, String idOrigen) {
        Estacion origen = red.obtenerEstacion(idOrigen);
        if (origen == null) {
            return null;
        }
        Estacion[] estaciones = red.obtenerEstaciones();
        int cantEst = estaciones.length;
        for (int i = 0; i < cantEst; i++) {
            estaciones[i].setIndice(i);
        }
        boolean[] estVisitada = new boolean[cantEst];
        Pila pila = new Pila();
        Estacion[] estOrden = new Estacion[cantEst];
        int cantidad = 0;

        pila.apilar(origen);
        while (!pila.estaVacia()) {
            Estacion actual = pila.desapilar();
            if (estVisitada[actual.getIndice()]) {
                continue;
            }
            estVisitada[actual.getIndice()] = true;
            estOrden[cantidad++] = actual;
            Enlace[] conexEst = actual.getConexiones().arregloEnlaces();
            // Se apilan al reves para que la primera estacion conectada sea la primera en visitarse.
            for (int j = conexEst.length - 1; j >= 0; j--) {
                Estacion estacion = conexEst[j].getDestino();
                if (!estVisitada[estacion.getIndice()]) {
                    pila.apilar(estacion);
                }
            }
        }
        Estacion[] resultado = new Estacion[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = estOrden[i];
        }
        return resultado;
    }
}
