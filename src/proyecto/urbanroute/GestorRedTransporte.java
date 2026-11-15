/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

import java.io.IOException;

/**
 * Gestiona la interfaz y la lógica de la red.
 * Guarda la red actual, la ruta del archivo de trabajo y si hay cambios sin guardar.
 * @author Grupo 1-J
 */
public class GestorRedTransporte {

    private RedTransporte red;

    /** Ruta del archivo desde el que se cargó o en el que se guardó por última vez. */
    private String rutaArchivo;

    /** {@code true} si se modificó la red después de cargarla o guardarla. */
    private boolean cambiosSinGuardar;

    private final GestorArchivo gestorArchivo = new GestorArchivo();
    private final DetectorSubRedes detector = new DetectorSubRedes();
    private final CalculadorTrayecto calculador = new CalculadorTrayecto();
    private final IdentificadorHubs identificador = new IdentificadorHubs();

    /** Crea un gestor con una red vacía. */
    public GestorRedTransporte() {
        this.red = new RedTransporte();
        this.cambiosSinGuardar = false;
    }

    /**
     * Carga la red desde un archivo CSV y la deja como red actual.
     * @param ruta ruta del archivo
     * @throws IOException si no se puede leer el archivo
     */
    public void cargarArchivo(String ruta) throws IOException {
        red = gestorArchivo.cargarArchivo(ruta);
        rutaArchivo = ruta;
        cambiosSinGuardar = false;
    }
    
    /**
     * Carga la red desde uno o varios archivos CSV (por ejemplo, el diccionario de
     * estaciones y el grafo de conexiones por separado).
     * @param rutas rutas de los archivos
     * @throws IOException si no se puede leer algún archivo
     */
    public void cargarArchivos(String[] rutas) throws IOException {
        red = gestorArchivo.cargarArchivos(rutas);
        if (rutas.length == 1) {
            rutaArchivo = rutas[0];
        } else {
            rutaArchivo = null;
        }
        cambiosSinGuardar = false;
    }    

    /**
     * Guarda la red actual en un archivo CSV.
     * @param ruta ruta del archivo de destino
     * @throws IOException si no se puede escribir el archivo
     */
    public void guardarArchivo(String ruta) throws IOException {
        gestorArchivo.guardarRed(red, ruta);
        rutaArchivo = ruta;
        cambiosSinGuardar = false;
    }

    /** @return reporte de errores de la última carga (vacío si no hubo) */
    public String getReporteCarga() {
        return gestorArchivo.getReporte();
    }

    /** @return ruta del archivo de trabajo o {@code null} si no hay */
    public String getRutaArchivo() {
        return rutaArchivo;
    }

    /** @return {@code true} si hay cambios que no se han guardado */
    public boolean hayCambiosSinGuardar() {
        return cambiosSinGuardar;
    }

    /** @return la red actual */
    public RedTransporte getRed() {
        return red;
    }

    /** @return subredes de la red actual */
    public Estacion[][] obtenerSubredes() {
        return detector.detectarSubRed(red);
    }

    /**
     * Calcula la ruta de menor tiempo.
     * @param idOrigen  id de la estación de salida
     * @param idDestino id de la estación de llegada
     * @return la ruta o {@code null} si no existe
     */
    public RutaMinima calcularRuta(String idOrigen, String idDestino) {
        return calculador.calcular(red, idOrigen, idDestino);
    }

    /**
     * Obtiene las estaciones neurálgicas.
     * @param cantidad cuántos hubs mostrar como mínimo
     * @return estaciones con más conexiones
     */
    public Estacion[] obtenerHubs(int cantidad) {
        return identificador.identificar(red, cantidad);
    }

    /**
     * Agrega una estación nueva.
     * @param estacion estación a agregar
     * @return {@code true} si se agregó
     */
    public boolean agregarEstacion(Estacion estacion) {
        boolean agregada = red.agregarEstacion(estacion);
        if (agregada){
            cambiosSinGuardar = true;            
        }
        return agregada;
    }

    /**
     * Elimina una estación con todas sus conexiones.
     * @param id id de la estación
     * @return {@code true} si se eliminó
     */
    public boolean eliminarEstacion(String id) {
        boolean eliminada = red.eliminarEstacion(id);
        if (eliminada){
            cambiosSinGuardar = true;            
        }
        return eliminada;
    }

    /**
     * Agrega una conexión entre dos estaciones.
     * @param idA id de la primera estación
     * @param idB id de la segunda estación
     * @param tiempo tiempo en minutos
     * @return {@code true} si se agregó
     */
    public boolean agregarConexion(String idA, String idB, double tiempo) {
        boolean aggConex = red.agregarConexion(idA, idB, tiempo);
        if (aggConex){
            cambiosSinGuardar = true;            
        }
        return aggConex;
    }

    /**
     * Elimina la conexión entre dos estaciones.
     * @param idA id de la primera estación
     * @param idB id de la segunda estación
     * @return {@code true} si se eliminó
     */
    public boolean eliminarConexion(String idA, String idB) {
        boolean elimConex = red.eliminarConexion(idA, idB);
        if (elimConex){
            cambiosSinGuardar = true;            
        }
        return elimConex;
    }
}

