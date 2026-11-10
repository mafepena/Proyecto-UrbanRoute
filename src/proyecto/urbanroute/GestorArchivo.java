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
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
/**
 *
 * @author Grupo 1-J
 */
public class GestorArchivo {
    private String reporte = "";
    private int lineasRechazadas = 0;

    /**
     * Carga una red desde un archivo CSV.
     *
     * @param ruta ruta del archivo
     * @return la red construida con las líneas válidas
     * @throws IOException si el archivo no existe o no se puede leer
     */
    public RedTransporte cargar(String ruta) throws IOException {
        reporte = "";
        lineasRechazadas = 0;
        String[] lineas = leerLineas(ruta);
        RedTransporte red = new RedTransporte();

        /** Primera pasada: estaciones. Así una conexión puede aparecer antes que sus estaciones.*/
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty() || linea.startsWith("#") || !linea.startsWith("E;")) {
                continue;
            }
            procesarEstacion(red, linea, i + 1);
        }
        /** Segunda pasada: conexiones y líneas desconocidas.*/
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
     * Guarda la red en un archivo CSV con el mismo formato que {@link #cargar(String)}.
     *
     * @param red  red a guardar
     * @param ruta ruta del archivo de destino
     * @throws IOException si no se puede escribir el archivo
     */
    public void guardar(RedTransporte red, String ruta) throws IOException {
        try (BufferedWriter out = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(ruta), StandardCharsets.UTF_8))) {
            out.write("# Red de transporte UrbanRoute");
            out.newLine();
            out.write("# E;id;nombre;linea;zona;capacidad");
            out.newLine();
            out.write("# C;idA;idB;tiempoMin");
            out.newLine();
            Estacion[] estaciones = red.obtenerEstaciones();
            for (int i = 0; i < estaciones.length; i++) {
                Estacion e = estaciones[i];
                out.write("E;" + e.getId() + ";" + e.getNombre() + ";" + e.getLinea()
                        + ";" + e.getZona() + ";" + e.getCapacidad());
                out.newLine();
            }
            for (int i = 0; i < estaciones.length; i++) {
                Enlace[] enlaces = estaciones[i].getConexiones().arregloEnlaces();
                for (int k = 0; k < enlaces.length; k++) {
                    String idA = estaciones[i].getId();
                    String idB = enlaces[k].getDestino().getId();
                    if (idA.compareTo(idB) < 0) { // cada conexión se escribe una sola vez
                        out.write("C;" + idA + ";" + idB + ";" + enlaces[k].getTiempo());
                        out.newLine();
                    }
                }
            }
        }
    }

    /** @return texto con los errores de la última carga (vacío si no hubo) */
    public String getReporte() {
        return reporte;
    }

    /** @return cantidad de líneas rechazadas en la última carga */
    public int getLineasRechazadas() {
        return lineasRechazadas;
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
     * Valida y agrega una estación.
     *
     * @param red   red donde se agrega
     * @param linea línea del CSV
     * @param nro   número de línea (para el reporte)
     */
    private void procesarEstacion(RedTransporte red, String linea, int nro) {
        String[] campos = linea.split(";", -1);
        if (campos.length != 6) {
            rechazar(nro, "una estación necesita 6 campos y tiene " + campos.length);
            return;
        }
        if (campos[1].trim().isEmpty() || campos[2].trim().isEmpty()) {
            rechazar(nro, "el id y el nombre no pueden estar vacíos");
            return;
        }
        int capacidad;
        try {
            capacidad = Integer.parseInt(campos[5].trim());
        } catch (NumberFormatException ex) {
            rechazar(nro, "la capacidad '" + campos[5] + "' no es un número entero");
            return;
        }
        if (capacidad < 0) {
            rechazar(nro, "la capacidad no puede ser negativa");
            return;
        }
        if (!red.agregarEstacion(new Estacion(campos[1], campos[2], campos[3], campos[4], capacidad))) {
            rechazar(nro, "el id '" + campos[1].trim() + "' está repetido");
        }
    }

    /**
     * Valida y agrega una conexión.
     *
     * @param red   red donde se agrega
     * @param linea línea del CSV
     * @param nro   número de línea (para el reporte)
     */
    private void procesarConexion(RedTransporte red, String linea, int nro) {
        String[] campos = linea.split(";", -1);
        if (campos.length != 4) {
            rechazar(nro, "una conexión necesita 4 campos y tiene " + campos.length);
            return;
        }
        double tiempo;
        try {
            tiempo = Double.parseDouble(campos[3].trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            rechazar(nro, "el tiempo '" + campos[3] + "' no es un número");
            return;
        }
        if (tiempo <= 0) {
            rechazar(nro, "el tiempo debe ser mayor que cero");
            return;
        }
        String a = campos[1].trim();
        String b = campos[2].trim();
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
    
    /**
     * Anota una línea rechazada en el reporte.
     *
     * @param nro    número de línea
     * @param motivo explicación del error
     */
    private void rechazar(int nro, String motivo) {
        lineasRechazadas++;
        reporte += "Línea " + nro + ": " + motivo + "\n";
    }
}