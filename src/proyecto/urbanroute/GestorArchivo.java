/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;
/**
 * se importan todas las librerias a utilizar.
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
/**
 ** Lee y escribe la red de transporte en un archivo CSV (separador {@code ;}).
 * Formato del archivo (una sola tabla con dos tipos de línea):
 * E;id;nombre;linea;zona;capacidad      (una estación)
 * C;idEstacionA;idEstacionB;tiempoMin   (una conexión)
 * Al cargar se validan los datos: las líneas con errores no se cargan, pero no
 * detienen la lectura; se guardan en un reporte que la interfaz puede mostrar.
 *
 * 
 * @author Grupo 1-J
 */
public class GestorArchivo {
    private String archRechazadas = "";
    private int cantRechazadas = 0;

    /**
     * Carga una red desde un archivo CSV.
     *
     * @param ruta ruta del archivo
     * @return la red construida con las líneas válidas
     * @throws IOException si el archivo no existe o no se puede leer
     */
    public RedTransporte cargarArchivo(String ruta) throws IOException {
        archRechazadas = "";
        cantRechazadas = 0;
        String[] lineas = leerLineas(ruta);
        RedTransporte red = new RedTransporte();

        // Crea las estaciones.
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (!linea.isEmpty() && !linea.startsWith("#")) {
                if (linea.contains("ID_Estacion")) {
                    procesarEstacion(red, linea, i + 1);
                } 
            }
        }
        // Crea las conexiones
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (!linea.isEmpty() && !linea.startsWith("#")) {
               if (linea.contains("Estacion_Origen")) {
                    procesarConexion(red, linea, i + 1);
               } 
            }
        }
        return red;
    }

    /**
     * Guarda la red en un archivo CSV con el mismo formato que {@link #cargarArchivo(String)}.
     *
     * @param red  red a guardar
     * @param ruta ruta del archivo de destino
     * @throws IOException si no se puede escribir el archivo
     */
    public void guardarRed(RedTransporte red, String ruta) throws IOException {
        PrintWriter archivo = new PrintWriter(new FileWriter(ruta, StandardCharsets.UTF_8));
        Estacion[] estaciones = red.obtenerEstaciones();

        // Bloque 1: las estaciones
        archivo.println("ID_Estacion,Nombre,Linea,Zona,Capacidad_Pasajeros_Hora");
        for (int i = 0; i < estaciones.length; i++) {
            Estacion e = estaciones[i];
            archivo.println(e.getId() + "," + e.getNombre() + "," + e.getLinea() + ","
                    + e.getZona() + "," + e.getCapacidad());
        }

        archivo.println();   // línea en blanco para separar los dos bloques

        // Bloque 2: las conexiones
        archivo.println("Estacion_Origen,Estacion_Destino,Tiempo_Minutos");
        for (int i = 0; i < estaciones.length; i++) {
            Enlace[] enlaces = estaciones[i].getConexiones().arregloEnlaces();
            for (int k = 0; k < enlaces.length; k++) {
                String idA = estaciones[i].getId();
                String idB = enlaces[k].getDestino().getId();
                if (idA.compareTo(idB) < 0) {
                    archivo.println(idA + "," + idB + "," + enlaces[k].getTiempo());
                }
            }
        }
        archivo.close();
    }
    
    /** @return texto con los errores de la última carga (vacío si no hubo) */
    public String getReporte() {
        return archRechazadas;
    }

    /** @return cantidad de líneas rechazadas en la última carga */
    public int getLineasRechazadas() {
        return cantRechazadas;
    }

    /**
     * Lee todas las líneas del archivo en un arreglo que crece cuando se llena.
     *
     * @param ruta ruta del archivo
     * @return líneas del archivo
     * @throws IOException si falla la lectura
     */
    private String[] leerLineas(String ruta) throws IOException {
    // cuenta la cantidad de líneas que tiene el archivo
    int total = 0;
    BufferedReader archivo = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8));
    String linea = archivo.readLine();
    while (linea != null) {
        total++;
        linea = archivo.readLine();
    }
    archivo.close();

    //crear el arreglo del tamaño justo de la cantidad de lineas que tiene el archivo.
    String[] lineas = new String[total];
    archivo = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8));
    for (int i = 0; i < total; i++) {
        lineas[i] = archivo.readLine();
    }
    archivo.close();

    return lineas;
}

    /**
     * Valida y agrega una estación.
     *
     * @param red   red donde se agrega
     * @param linea línea del CSV
     * @param nroLinea   número de línea (para el reporte)
     */
    private void procesarEstacion(RedTransporte red, String linea, int nroLinea) {
        String[] campos = linea.split(";", -1);
        if (campos.length != 6) {
            guardaRechazadas(nroLinea, "una estación necesita 6 campos y tiene " + campos.length);
            return;
        }
        if (campos[1].trim().isEmpty() || campos[2].trim().isEmpty()) {
            guardaRechazadas(nroLinea, "el id y el nombre no pueden estar vacíos");
            return;
        }
        int capacidad;
        try {
            capacidad = Integer.parseInt(campos[5].trim());
        } catch (NumberFormatException ex) {
            guardaRechazadas(nroLinea, "la capacidad '" + campos[5] + "' no es un número entero");
            return;
        }
        if (capacidad < 0) {
            guardaRechazadas(nroLinea, "la capacidad no puede ser negativa");
            return;
        }
        if (!red.agregarEstacion(new Estacion(campos[1], campos[2], campos[3], campos[4], capacidad))) {
            guardaRechazadas(nroLinea, "el id '" + campos[1].trim() + "' está repetido");
        }
    }

    /**
     * Valida y agrega una conexión.
     *
     * @param red   red donde se agrega
     * @param linea línea del CSV
     * @param nro   número de línea (para el reporte)
     */
    private void procesarConexion(RedTransporte red, String linea, int nroLinea) {
        String[] campos = linea.split(";", -1);
        if (campos.length != 4) {
            guardaRechazadas(nroLinea, "una conexión necesita 4 campos y tiene " + campos.length);
            return;
        }
        double tiempo;
        try {
            tiempo = Double.parseDouble(campos[3].trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            guardaRechazadas(nroLinea, "el tiempo '" + campos[3] + "' no es un número");
            return;
        }
        if (tiempo <= 0) {
            guardaRechazadas(nroLinea, "el tiempo debe ser mayor que cero");
            return;
        }
        String origen = campos[1].trim();
        String destino = campos[2].trim();
        if (red.obtenerEstacion(origen) == null || red.obtenerEstacion(destino) == null) {
            guardaRechazadas(nroLinea, "la conexión usa una estación que no existe (" + origen + ", " + destino + ")");
            return;
        }
        if (origen.equals(destino)) {
            guardaRechazadas(nroLinea, "una estación no puede conectarse con ella misma.");
            return;
        }
        if (!red.agregarConexion(origen, destino, tiempo)) {
            guardaRechazadas(nroLinea, "la conexión " + origen + " - " + destino + " está repetida");
        }
    }
    
    /**
     * Anota una línea rechazada en el reporte.
     *
     * @param nroLinea    número de línea
     * @param motivo explicación del error
     */
    private void guardaRechazadas(int nroLinea, String motivo) {
        cantRechazadas++;
        archRechazadas += "Línea " + nroLinea + ": " + motivo + "\n";
    }
}