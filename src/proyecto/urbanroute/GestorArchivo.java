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
        reporte = "";
        lineasRechazadas = 0;
        String[] lineas = leerLineas(ruta);
        RedTransporte red = new RedTransporte();

        // Primera pasada: estaciones. Así una conexión puede aparecer antes que sus estaciones.
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty() || linea.startsWith("#") || !linea.startsWith("E;")) {
                continue;
            }
            procesarEstacion(red, linea, i + 1);
        }
        // Segunda pasada: conexiones y líneas desconocidas.
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty() || linea.startsWith("#") || linea.startsWith("E;")) {
                continue;
            }
            if (linea.startsWith("C;")) {
                procesarConexion(red, linea, i + 1);
            } else {
                rechazar(i + 1, "tipo de línea desconocido (debe empezar con E; o C;)");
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
     String[] c = linea.split(";", -1);
    if (c.length != 6) {
        rechazar(nro, "una estación necesita 6 campos y tiene " + c.length);
        return;
    }
    if (c[1].trim().isEmpty() || c[2].trim().isEmpty()) {
        rechazar(nro, "el id y el nombre no pueden estar vacíos");
        return;
    }
    int capacidad;
    try {
        capacidad = Integer.parseInt(c[5].trim());
    } catch (NumberFormatException ex) {
        rechazar(nro, "la capacidad '" + c[5] + "' no es un número entero");
        return;
        }
    if (capacidad < 0) {
        rechazar(nro, "la capacidad no puede ser negativa");
        return;
        }
    if (!red.agregarEstacion(new Estacion(c[1], c[2], c[3], c[4], capacidad))) {
        rechazar(nro, "el id '" + c[1].trim() + "' está repetido");
        }
    }
/**
     * Procesa una línea de tipo conexión (C;) extraída del archivo CSV y conecta dos estaciones en la red.
     *
     * @param red   red de transporte donde se agregará el enlace
     * @param linea contenido completo de la línea del archivo CSV[cite: 3]
     * @param nro   número de la línea actual dentro del archivo (usado para el reporte de errores)[cite: 3]
     */
    
  private void procesarConexion(RedTransporte red, String linea, int nro) {
      String[] c = linea.split(";", -1);
    if (c.length != 4) {
        rechazar(nro, "una conexión necesita 4 campos y tiene " + c.length);
        return;
    }
    double tiempo;
    try {
        tiempo = Double.parseDouble(c[3].trim().replace(',', '.'));
    } catch (NumberFormatException ex) {
        rechazar(nro, "el tiempo '" + c[3] + "' no es un número");
        return;
    }
    if (tiempo <= 0) {
        rechazar(nro, "el tiempo debe ser mayor que cero");
        return;
    }
    String a = c[1].trim();
    String b = c[2].trim();
    if (red.obtenerEstacion(a) == null || red.obtenerEstacion(b) == null) {
        rechazar(nro, "la conexión usa una estación que no existe (" + a + ", " + b + ")");
        return;
    }
    if (a.equals(b)) {
        rechazar(nro, "una estación no puede conectarse consigo misma");
        return;
    }
    if (!red.agregarConexion(a, b, tiempo)) {
        rechazar(nro, "la conexión " + a + " - " + b + " está repetida");
    }
        }
  
    /** @return texto con los errores de la ultima carga (vacio si no hubo) */
    public String getReporte() {
        return reporte;
    }

    /** @return cantidad de lineas rechazadas en la ultima carga */
    public int getLineasRechazadas() {
        return lineasRechazadas;
    }

    /**
     * Anota una linea rechazada en el reporte.
     *
     * @param nro    numero de linea
     * @param motivo explicacion del error
     */
    private void rechazar(int nro, String motivo) {
        lineasRechazadas++;
        reporte += "Línea " + nro + ": " + motivo + "\n";
    }
}
