/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;
/**
 * se importan todas las librerias a utilizar.
 */
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
/**
 *
 * @author Grupo 1-J
 */
public class GestorArchivo {
       /** Texto con los problemas encontrados en la última carga */
    private String reporte = "";

    /** Cantidad de líneas rechazadas en la última carga */
    private int lineasRechazadas = 0;

    /**
     * Carga una red desde un archivo CSV
     *
     * @param ruta ruta del archivo
     * @return la red construida con las líneas.
     * @throws IOException si el archivo no existe o no se puede leer
     */
    public RedTransporte cargar(String ruta) throws IOException {
    String[] lineas = leerLineas(ruta);
    RedTransporte red = new RedTransporte();

    // Primera pasada: estaciones (E;)
    for (int i = 0; i < lineas.length; i++) {
        String linea = lineas[i].trim();
        if (linea.isEmpty() || linea.startsWith("#") || !linea.startsWith("E;")) {
            continue;
        }
        procesarEstacion(red, linea, i + 1);
    }

    // Segunda pasada: conexiones (C;)
    for (int i = 0; i < lineas.length; i++) {
        String linea = lineas[i].trim();
        if (linea.startsWith("C;")) {
            procesarConexion(red, linea, i + 1);
        }
    }

    return red;
 }

    /**
     * Lee todas las líneas del archivo en un arreglo que crece cuando se llena.
     *
     * @param ruta ruta del archivo
     * @return líneas del archivo
     * @throws IOException si falla la lectura
     */
    private String[] leerLineas(String ruta) throws IOException {
        String[] lineas = new String[64];
        int n = 0;
        try (BufferedReader in = new BufferedReader(new InputStreamReader(
                new FileInputStream(ruta), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = in.readLine()) != null) {
                if (n == lineas.length) {
                    String[] mayor = new String[n * 2];
                    for (int i = 0; i < n; i++) {
                        mayor[i] = lineas[i];
                    }
                    lineas = mayor;
                }
                lineas[n++] = linea;
            }
        }
        String[] exacto = new String[n];
        for (int i = 0; i < n; i++) {
            exacto[i] = lineas[i];
        }
        return exacto;
    }
/**
     * Procesa una línea de tipo estación (E;) extraída del archivo CSV y la agrega a la red.
     *
     * @param red   red de transporte donde se registrará la estación
     * @param linea contenido completo de la línea del archivo CSV
     * @param nro   número de la línea actual dentro del archivo (usado para el reporte de errores)
     */

    private void procesarEstacion(RedTransporte red, String linea, int nro) {
      String[] c = linea.split(";");
      String id = c[1].trim();
      String nombre = c[2].trim();
      String lineaMetro = c[3].trim();
      String zona = c[4].trim();
      int capacidad = Integer.parseInt(c[5].trim());

      /** Se asume que los datos son válidos y se crea la estación */
      red.agregarEstacion(new Estacion(id, nombre, lineaMetro, zona, capacidad));
    }
/**
     * Procesa una línea de tipo conexión (C;) extraída del archivo CSV y conecta dos estaciones en la red.
     *
     * @param red   red de transporte donde se agregará el enlace
     * @param linea contenido completo de la línea del archivo CSV[cite: 3]
     * @param nro   número de la línea actual dentro del archivo (usado para el reporte de errores)[cite: 3]
     */
    
  private void procesarConexion(RedTransporte red, String linea, int nro) {
      String[] c = linea.split(";");
      String idA = c[1].trim();
      String idB = c[2].trim();
      double tiempo = Double.parseDouble(c[3].trim().replace(',', '.'));

      /** Se asume que ambas estaciones existen y se conecta la red */
      red.agregarConexion(idA, idB, tiempo);
        }
}
