/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JPanel;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;
import org.graphstream.ui.swing_viewer.SwingViewer;
import org.graphstream.ui.swing_viewer.ViewPanel;
import org.graphstream.ui.view.Viewer;

/**
 * Panel que dibuja la red de transporte cada estación
 * es un nodo y cada conexión una arista con su tiempo. Permite resaltar subredes
 * cada una de un color, la ruta mínima y los hubs.
 * @author Grupo 1-J
 */
public class VisualizaRedTransporte extends JPanel {

    /** Hoja de estilo (CSS de GraphStream). Cada "node.xxx" es una clase de nodo. */
    private static final String ESTILO =
        "graph { padding: 50px; fill-color: white; }"
        + "node { size: 26px; fill-color: #5D6D7E; stroke-mode: plain; stroke-color: white;"
        + "       text-size: 14px; text-alignment: under; text-offset: 0px, 4px; }"
        + "node.subred0 { fill-color: #2E86C1; }"
        + "node.subred1 { fill-color: #28B463; }"
        + "node.subred2 { fill-color: #8E44AD; }"
        + "node.subred3 { fill-color: #E67E22; }"
        + "node.subred4 { fill-color: #16A085; }"
        + "node.subred5 { fill-color: #C0392B; }"
        + "node.subred6 { fill-color: #7F8C8D; }"
        + "node.subred7 { fill-color: #D4AC0D; }"
        + "node.hub { size: 34px; stroke-mode: plain; stroke-color: #F1C40F; stroke-width: 5px; }"
        + "edge { size: 2px; fill-color: #BDC3C7; text-size: 13px; text-color: #555555; }"
        + "edge.ruta { size: 5px; fill-color: #E74C3C; }";

    /** Cantidad de colores distintos definidos en la hoja de estilo. */
    private static final int COLORES_SUBRED = 8;

    /** Grafo que contiene el dibujo. */
    private SingleGraph grafo;

    /** Ventana que se encarga de dibujar y acomodar los nodos. */
    private SwingViewer ventana;


    /** Crea el panel vacío. */
    public VisualizaRedTransporte() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(700, 520));
        crearGrafo();
    }

    /** Crea el grafo vacío, el visor y agrega la vista dentro de este panel. */
    private void crearGrafo() {
        System.setProperty("org.graphstream.ui", "swing");
        grafo = new SingleGraph("UrbanRoute");
        grafo.setAttribute("ui.stylesheet", ESTILO);
        grafo.setAttribute("ui.quality");
        grafo.setAttribute("ui.antialias");
        ventana = new SwingViewer(grafo, Viewer.ThreadingModel.GRAPH_IN_ANOTHER_THREAD);
        ventana.enableAutoLayout();
        ViewPanel vista = (ViewPanel) ventana.addDefaultView(false);
        add(vista, BorderLayout.CENTER);
    }

    /**
     * Muestra una red, crea un nodo por estación y una arista por conexión.
     * @param red red a dibujar
     */
    public void mostrarRed(RedTransporte red) {
        grafo.clear();
        grafo.setAttribute("ui.stylesheet", ESTILO);

        Estacion[] estaciones = red.obtenerEstaciones();

        // Nodos
        for (int i = 0; i < estaciones.length; i++) {
            Node nodo = grafo.addNode(estaciones[i].getId());
            nodo.setAttribute("ui.label", estaciones[i].getNombre());
        }

        // Aristas
        for (int i = 0; i < estaciones.length; i++) {
            String idA = estaciones[i].getId();
            Enlace[] conexiones = estaciones[i].getConexiones().arregloEnlaces();
            for (int j = 0; j < conexiones.length; j++) {
                String idB = conexiones[j].getDestino().getId();
                if (idA.compareTo(idB) < 0) {
                    Edge arista = grafo.addEdge(nombreArista(idA, idB), idA, idB);
                    arista.setAttribute("ui.label", etiquetaTiempo(conexiones[j].getTiempo()));
                }
            }
        }
    }

    /**
     * Muestra cada subred de un color distinto.
     * @param subredes subredes calculadas por {@link DetectorSubRedes}
     */
    public void resaltarSubredes(Estacion[][] subredes) {
        for (int i = 0; i < subredes.length; i++) {
            String estilo = "subred" + (i % COLORES_SUBRED);
            for (int j = 0; j < subredes[i].length; j++) {
                Node nodo = grafo.getNode(subredes[i][j].getId());
                if (nodo != null) {
                    cambiarColorSubred(nodo, estilo);
                }
            }
        }
    }

    /**
     * Muestra la ruta en color.
     * @param ruta ruta a resaltar {@code null} para quitarla
     */
    public void resaltarRuta(RutaMinima ruta) {
        // Se arma la lista con los nombres de las aristas de la ruta
        int tramos = 0;
        Estacion[] estacion = null;
        if (ruta != null) {
            estacion = ruta.getEstaciones();
            tramos = estacion.length - 1;
        }
        String[] enRuta = new String[Math.max(tramos, 0)];
        for (int i = 0; i < enRuta.length; i++) {
            enRuta[i] = nombreArista(estacion[i].getId(), estacion[i + 1].getId());
        }
        for (int i = 0; i < grafo.getEdgeCount(); i++) {
            Edge arista = grafo.getEdge(i);
            boolean esDeLaRuta = false;
            int j = 0;
            while (j < enRuta.length && !esDeLaRuta) {
                if (enRuta[j].equals(arista.getId())) {
                    esDeLaRuta = true;
                }
                j++;
            }
            if (esDeLaRuta) {
                arista.setAttribute("ui.class", "ruta");
            } else {
                arista.removeAttribute("ui.class");
            }
        }
    }
    /**
     * Muestra los hubs en color.
     * @param hubs estaciones neurálgicas {@code null} para quitarlas
     */
    public void resaltarHubs(Estacion[] hubs) {
        quitaColorHubs();
        if (hubs == null) {
            return;
        }
        for (int i = 0; i < hubs.length; i++) {
            Node nodo = grafo.getNode(hubs[i].getId());
            if (nodo != null) {
                String estilo = estiloNodo(nodo);
                if (estilo.equals("")) {
                    nodo.setAttribute("ui.class", "hub");
                } else {
                    nodo.setAttribute("ui.class", estilo + ", hub");
                }
            }
        }
    }

    /** Quita todos los resaltados y deja la red como estaba al inicio. */
    public void quitarResaltado() {
        for (Node nodo : grafo) {
            nodo.removeAttribute("ui.class");
        }
        quitaColorRuta();
    }

    /**
     * Cambia el color de subred de un nodo y deja la de hub, si la tiene.
     * @param nodo nodo a pintar
     * @param estilo clase de color, por ejemplo @code "subred2"
     */
    private void cambiarColorSubred(Node nodo, String estilo) {
        if (esHub(nodo)) {
            nodo.setAttribute("ui.class", estilo + ", hub");
        } else {
            nodo.setAttribute("ui.class", estilo);
        }
    }

    /** Quita el color de ruta de todas las aristas. */
    private void quitaColorRuta() {
        for (int i=0; i < grafo.getEdgeCount(); i++){
            Edge arista = grafo.getEdge(i);
            arista.removeAttribute("ui.class");
        }
    }

    /** Quita el color de hub de todos los nodos */
    private void quitaColorHubs() {
        for (int i = 0; i < grafo.getNodeCount(); i++) {
            Node nodo = grafo.getNode(i);
            String estilo = estiloNodo(nodo);
            if (esHub(nodo)) {
                estilo = estilo.replace("hub", "").replace(",", "").trim();
                if (estilo.equals("")) {
                    nodo.removeAttribute("ui.class");
                } else {
                    nodo.setAttribute("ui.class", estilo);
                }
            }
        }
    }

    /**
     * Devuelve las clases de estilo de un nodo.
     * 
     * @param nodo nodo a consultar
     * @return texto con las clases o {@code ""} si no tiene
     */
    private String estiloNodo(Node nodo) {
        Object clase = nodo.getAttribute("ui.class");
        if (clase == null) {
            return "";
        }
        return clase.toString();
    }

    /**
     * Indica si un nodo está marcado como hub.
     * 
     * @param nodo nodo a consultar
     * @return {@code true} si su clase incluye hub
     */
    private boolean esHub(Node nodo) {
        return estiloNodo(nodo).contains("hub");
    }

    /**
     * Arma el identificador de una arista. Siempre va primero el id menor, así A-B y
     * B-A dan el mismo nombre.
     * 
     * @param idA id de una estación
     * @param idB id de la otra estación
     * @return identificador de la arista
     */
    private String nombreArista(String idA, String idB) {
        if (idA.compareTo(idB) < 0) {
            return idA + "-" + idB;
        }
        return idB + "-" + idA;
    }

    /**
     * Convierte un tiempo a texto sin ".0" cuando es entero (4.0 se muestra como 4).
     * 
     * @param tiempo tiempo en minutos
     * @return texto para la etiqueta de la arista
     */
    private String etiquetaTiempo(double tiempo) {
        if (tiempo == (int) tiempo) {
            return String.valueOf((int) tiempo);
        }
        return String.valueOf(tiempo);
    }

    /**
     * Detiene el dibujo y libera los recursos del grafo. Se llama al cerrar la ventana.
     */
    public void cerrar() {
        ventana.close();
    }
}
