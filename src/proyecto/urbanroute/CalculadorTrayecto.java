/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 * Calcula la ruta de menor tiempo entre dos estaciones con el algoritmo de Dijkstra.
 * En cada paso se elige la estación no visitada con menor distancia buscando 
 * en un arreglo.
 * Eso tiene una complejidad O(n²) para redes pequeñas o medianas.
 * @author Grupo 1-J
 */
public class CalculadorTrayecto {
    
    private static final double INFINITO = 1000000;

    
    /**
     * Calcula el camino de menor tiempo entre dos estaciones.
     * @param red       red de transporte
     * @param idOrigen  id de la estación de salida
     * @param idDestino id de la estación de llegada
     * @return la ruta mínima o {@code null} si alguna estación no existe
     * o no hay camino entre ambas (están en subredes distintas)
     */
    public RutaMinima calcular(RedTransporte red, String idOrigen, String idDestino) {
        Estacion origen = red.obtenerEstacion(idOrigen);
        Estacion destino = red.obtenerEstacion(idDestino);
        if (origen == null || destino == null) {
            return null;
        }
        Estacion[] estaciones = red.obtenerEstaciones();
        int cantEst = estaciones.length;
        for (int i = 0; i < cantEst; i++) {
            estaciones[i].setIndice(i);
        }

        double[] distancia = new double[cantEst];
        int[] previo = new int[cantEst];
        boolean[] definitiva = new boolean[cantEst];
        for (int i = 0; i < cantEst; i++) {
            distancia[i] = INFINITO;
            previo[i] = -1;
        }
        distancia[origen.getIndice()] = 0;

        for (int paso = 0; paso < cantEst; paso++) {
            int posi = -1;
            for (int i = 0; i < cantEst; i++) {
                if (!definitiva[i] && distancia[i] < INFINITO
                        && (posi == -1 || distancia[i] < distancia[posi])) {
                    posi = i;
                }
            }
            if (posi == -1) {
                break;
            }
            definitiva[posi] = true;
            if (posi == destino.getIndice()) {
                break;
            }
            Enlace[] conexEst = estaciones[posi].getConexiones().arregloEnlaces();
            for (int j = 0; j < conexEst.length; j++) {
                int indConex = conexEst[j].getDestino().getIndice();
                double candidata = distancia[posi] + conexEst[j].getTiempo();
                if (!definitiva[indConex] && candidata < distancia[indConex]) {
                    distancia[indConex] = candidata;
                    previo[indConex] = posi;
                }
            }
        }

        int d = destino.getIndice();
        if (distancia[d] == INFINITO) {
            return null;
        }
        int largo = 0;
        for (int x = d; x != -1; x = previo[x]) {
            largo++;
        }
        Estacion[] camino = new Estacion[largo];
        int pos = largo - 1;
        for (int x = d; x != -1; x = previo[x]) {
            camino[pos--] = estaciones[x];
        }
        return new RutaMinima(camino, distancia[d]);
    }
}

